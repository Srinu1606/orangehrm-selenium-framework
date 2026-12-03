package com.srinivas.tests;

import com.srinivas.api.OrangeHrmApiClient;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

public class EmployeeApiTest {

    private String sessionCookie;

    @BeforeClass(alwaysRun = true)
    public void authenticate() {
        sessionCookie = OrangeHrmApiClient.loginAndGetSessionCookie();
    }

    @Test(groups = {"api", "smoke"})
    public void unauthorizedEmployeesRequestReturns401() {
        OrangeHrmApiClient.unauthenticatedSpec()
                .when()
                .get("/web/index.php/api/v2/pim/employees")
                .then()
                .statusCode(401);
    }

    @Test(groups = {"api", "smoke"})
    public void getEmployeesListReturnsPaginatedData() {
        Response response = OrangeHrmApiClient.authenticatedSpec(sessionCookie)
                .queryParam("limit", 5)
                .when()
                .get("/web/index.php/api/v2/pim/employees")
                .then()
                .statusCode(200)
                .extract()
                .response();

        List<Object> employees = response.jsonPath().getList("data");
        int total = response.jsonPath().getInt("meta.total");

        Assert.assertNotNull(employees, "Employee data list should not be null");
        Assert.assertFalse(employees.isEmpty(), "Employee data list should not be empty");
        Assert.assertTrue(total > 0, "Expected total employee count > 0");
    }

    @Test(groups = {"api", "regression"})
    public void createAndDeleteEmployeeViaApi() {
        int suffix = ThreadLocalRandom.current().nextInt(10000, 99999);
        Map<String, Object> createPayload = new HashMap<>();
        createPayload.put("firstName", "ApiTest");
        createPayload.put("middleName", "");
        createPayload.put("lastName", "User" + suffix);
        createPayload.put("employeeId", "API" + suffix);

        Response createResponse = OrangeHrmApiClient.authenticatedSpec(sessionCookie)
                .body(createPayload)
                .when()
                .post("/web/index.php/api/v2/pim/employees")
                .then()
                .statusCode(200)
                .extract()
                .response();

        int empNumber = createResponse.jsonPath().getInt("data.empNumber");
        Assert.assertTrue(empNumber > 0, "Created empNumber should be positive");
        Assert.assertEquals(createResponse.jsonPath().getString("data.firstName"), "ApiTest");
        Assert.assertEquals(createResponse.jsonPath().getString("data.employeeId"), "API" + suffix);

        Map<String, Object> deletePayload = Map.of("ids", List.of(empNumber));
        Response deleteResponse = OrangeHrmApiClient.authenticatedSpec(sessionCookie)
                .body(deletePayload)
                .when()
                .delete("/web/index.php/api/v2/pim/employees")
                .then()
                .statusCode(200)
                .extract()
                .response();

        List<String> deletedIds = deleteResponse.jsonPath().getList("data");
        Assert.assertTrue(deletedIds.contains(String.valueOf(empNumber)),
                "Deleted IDs should contain created empNumber");
    }

    @Test(groups = {"api", "regression"})
    public void createEmployeeWithEmptyFirstNameReturns422() {
        Map<String, Object> invalidPayload = new HashMap<>();
        invalidPayload.put("firstName", "");
        invalidPayload.put("middleName", "");
        invalidPayload.put("lastName", "ValidationTest");

        Response response = OrangeHrmApiClient.authenticatedSpec(sessionCookie)
                .body(invalidPayload)
                .when()
                .post("/web/index.php/api/v2/pim/employees")
                .then()
                .statusCode(422)
                .extract()
                .response();

        Assert.assertEquals(response.jsonPath().getString("error.message"), "Invalid Parameter");
        List<String> invalidParams = response.jsonPath().getList("error.data.invalidParamKeys");
        Assert.assertTrue(invalidParams.contains("firstName"), "Expected firstName in invalidParamKeys");
    }
}

package com.srinivas.api;

import com.srinivas.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Lightweight REST client for authenticating and calling OrangeHRM v2 APIs. */
public final class OrangeHrmApiClient {

    private static final Pattern TOKEN_PATTERN = Pattern.compile(":token=\"&quot;([^\"&]+)&quot;\"");

    private OrangeHrmApiClient() {
    }

    public static String loginAndGetSessionCookie() {
        String baseUrl = ConfigReader.get("base.url");
        Response loginPage = RestAssured.given()
                .baseUri(baseUrl)
                .get("/web/index.php/auth/login")
                .then()
                .statusCode(200)
                .extract()
                .response();

        String initialCookie = loginPage.getCookie("orangehrm");
        Matcher matcher = TOKEN_PATTERN.matcher(loginPage.asString());
        if (!matcher.find()) {
            throw new IllegalStateException("CSRF _token not found on OrangeHRM login page");
        }
        String csrfToken = matcher.group(1);

        Response authResponse = RestAssured.given()
                .baseUri(baseUrl)
                .redirects().follow(false)
                .cookie("orangehrm", initialCookie)
                .contentType(ContentType.URLENC)
                .formParam("_token", csrfToken)
                .formParam("username", ConfigReader.get("admin.username"))
                .formParam("password", ConfigReader.get("admin.password"))
                .post("/web/index.php/auth/validate")
                .then()
                .statusCode(302)
                .extract()
                .response();

        String authenticatedCookie = authResponse.getCookie("orangehrm");
        return authenticatedCookie != null ? authenticatedCookie : initialCookie;
    }

    public static RequestSpecification authenticatedSpec(String sessionCookie) {
        return RestAssured.given()
                .baseUri(ConfigReader.get("base.url"))
                .cookie("orangehrm", sessionCookie)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }

    public static RequestSpecification unauthenticatedSpec() {
        return RestAssured.given()
                .baseUri(ConfigReader.get("base.url"))
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON);
    }
}

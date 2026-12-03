package com.srinivas.tests;

import com.srinivas.pages.AddEmployeePage;
import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.PimPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmployeeTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();
    AddEmployeePage addEmployeePage = new AddEmployeePage();
    PimPage pimPage = new PimPage();

    String lastAddedName;

    @Test(groups = "smoke")
    public void addEmployee() {
        loginAsAdmin();
        lastAddedName = "Test" + System.currentTimeMillis() % 10000;

        dashboardPage.openPim();
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterName(lastAddedName, "Automation");
        addEmployeePage.save();

        Assert.assertEquals(addEmployeePage.getPersonalDetailsHeader(), "Personal Details");
    }

    @Test(groups = "regression", dependsOnMethods = "addEmployee")
    public void searchEmployee() {
        loginAsAdmin();

        dashboardPage.openPim();
        pimPage.searchEmployee(lastAddedName);

        Assert.assertTrue(pimPage.getFirstRowText().contains(lastAddedName),
                "New employee not found in search results");
    }
}
package com.srinivas.tests;

import com.srinivas.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();

    @Test(groups = "regression")
    public void invalidLogin() {
        loginPage.login("Admin", "wrong123");
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(groups = "smoke")
    public void validLogin() {
        loginAsAdmin();
        Assert.assertEquals(dashboardPage.getHeader(), "Dashboard");
    }
}
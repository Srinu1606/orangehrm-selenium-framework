package com.srinivas.tests;

import com.srinivas.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();

    @DataProvider(name = "invalidCredentials")
    public Object[][] invalidCredentials() {
        return new Object[][]{
                {"Admin", "wrong123"},
                {"invalidUser", "admin123"},
                {"unknownUser", "badPass99"}
        };
    }

    @Test(dataProvider = "invalidCredentials", groups = "regression")
    public void invalidLogin(String username, String password) {
        loginPage.login(username, password);
        Assert.assertEquals(loginPage.getErrorMessage(), "Invalid credentials");
    }

    @Test(groups = "smoke")
    public void validLogin() {
        loginAsAdmin();
        Assert.assertEquals(dashboardPage.getHeader(), "Dashboard");
    }

    @Test(groups = "smoke")
    public void logoutTest() {
        loginAsAdmin();
        Assert.assertEquals(dashboardPage.getHeader(), "Dashboard");
        dashboardPage.logout();
        Assert.assertTrue(loginPage.isLoginPageDisplayed(), "Login page should be displayed after logout");
    }
}
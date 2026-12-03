package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.LoginPage;

public class LoginTest extends PageHelper {

    LoginPage loginPage = new LoginPage();
    DashboardPage dashboardPage = new DashboardPage();

    public void invalidLogin() {
        loginPage.login("Admin", "wrong123");
        checkEqual("Invalid login shows error", loginPage.getErrorMessage(), "Invalid credentials");
    }

    public void validLogin() {
        driver.get(url);
        loginPage.login("Admin", "admin123");
        checkEqual("Valid login opens Dashboard", dashboardPage.getHeader(), "Dashboard");
    }
}
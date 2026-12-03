package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.LoginPage;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class TestSetup extends PageHelper {

    LoginPage loginPage = new LoginPage();

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        openBrowser();
    }

    @AfterMethod(alwaysRun = true)
    public void stopBrowser() {
        if (driver != null) {
            closeBrowser();
        }
    }

    public void loginAsAdmin() {
        loginPage.login("Admin", "admin123");
    }
}
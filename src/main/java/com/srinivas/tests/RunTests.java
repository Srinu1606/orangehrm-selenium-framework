package com.srinivas.tests;

public class RunTests {

    public static void main(String[] args) {
        LoginTest test = new LoginTest();

        test.openBrowser();
        test.invalidLogin();
        test.validLogin();
        test.closeBrowser();
    }
}
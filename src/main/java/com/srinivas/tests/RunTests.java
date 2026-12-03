package com.srinivas.tests;

public class RunTests {

    public static void main(String[] args) {
        LoginTest loginTest = new LoginTest();
        EmployeeTest employeeTest = new EmployeeTest();

        loginTest.openBrowser();
        loginTest.invalidLogin();
        loginTest.validLogin();        // ends logged in on the Dashboard
        employeeTest.addEmployee();    // continues from there
        loginTest.closeBrowser();
    }
}
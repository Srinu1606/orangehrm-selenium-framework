package com.srinivas.tests;

public class RunTests {

    public static void main(String[] args) {
        LoginTest loginTest = new LoginTest();
        EmployeeTest employeeTest = new EmployeeTest();

        loginTest.openBrowser();
        loginTest.invalidLogin();
        loginTest.validLogin();
        employeeTest.addEmployee();
        employeeTest.searchEmployee();
        loginTest.closeBrowser();
    }
}
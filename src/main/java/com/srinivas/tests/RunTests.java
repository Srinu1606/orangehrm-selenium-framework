package com.srinivas.tests;

public class RunTests {

    public static void main(String[] args) {
        LoginTest loginTest = new LoginTest();
        EmployeeTest employeeTest = new EmployeeTest();
        LeaveTest leaveTest = new LeaveTest();

        loginTest.openBrowser();
        loginTest.invalidLogin();
        loginTest.validLogin();
        employeeTest.addEmployee();
        employeeTest.searchEmployee();
        leaveTest.applyLeave();
        loginTest.closeBrowser();
    }
}
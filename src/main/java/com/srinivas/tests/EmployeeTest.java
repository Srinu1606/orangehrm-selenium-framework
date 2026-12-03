package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.AddEmployeePage;
import com.srinivas.pages.DashboardPage;

public class EmployeeTest extends PageHelper {

    DashboardPage dashboardPage = new DashboardPage();
    AddEmployeePage addEmployeePage = new AddEmployeePage();

    public void addEmployee() {
        String firstName = "Test" + System.currentTimeMillis() % 10000;

        dashboardPage.openPim();
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterName(firstName, "Automation");
        addEmployeePage.save();

        checkEqual("Add employee opens Personal Details",
                addEmployeePage.getPersonalDetailsHeader(), "Personal Details");
    }
}
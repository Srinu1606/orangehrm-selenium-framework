package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.AddEmployeePage;
import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.PimPage;

public class EmployeeTest extends PageHelper {

    DashboardPage dashboardPage = new DashboardPage();
    AddEmployeePage addEmployeePage = new AddEmployeePage();
    PimPage pimPage = new PimPage();

    String lastAddedName;

    public void addEmployee() {
        lastAddedName = "Test" + System.currentTimeMillis() % 10000;

        dashboardPage.openPim();
        addEmployeePage.openAddEmployee();
        addEmployeePage.enterName(lastAddedName, "Automation");
        addEmployeePage.save();

        checkEqual("Add employee opens Personal Details",
                addEmployeePage.getPersonalDetailsHeader(), "Personal Details");
    }

    public void searchEmployee() {
        dashboardPage.openPim();
        pimPage.searchEmployee(lastAddedName);

        checkContains("Search finds the new employee",
                pimPage.getFirstRowText(), lastAddedName);
    }
}
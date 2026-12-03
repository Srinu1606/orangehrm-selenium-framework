package com.srinivas.tests;

import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.LeavePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LeaveTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();
    LeavePage leavePage = new LeavePage();

    String leaveType = "CAN - Bereavement";   // confirm this name in the dropdown

    @Test(groups = "regression")
    public void applyLeave() {
        loginAsAdmin();
        String date = nextWorkingDay().format(DateTimeFormatter.ofPattern("yyyy-dd-MM"));

        dashboardPage.openMenu("Leave");
        leavePage.openApplyTab();
        leavePage.selectLeaveType(leaveType);
        leavePage.enterDate("From Date", date);
        leavePage.enterDate("To Date", date);
        leavePage.enterComment("Automation test leave");
        leavePage.clickApply();

        Assert.assertTrue(leavePage.getToastMessage().contains("Success"),
                "Leave was not applied successfully");
    }

    private LocalDate nextWorkingDay() {
        LocalDate day = LocalDate.now().plusDays(30 + System.currentTimeMillis() % 200);
        while (day.getDayOfWeek() == DayOfWeek.SATURDAY || day.getDayOfWeek() == DayOfWeek.SUNDAY) {
            day = day.plusDays(1);
        }
        return day;
    }
}
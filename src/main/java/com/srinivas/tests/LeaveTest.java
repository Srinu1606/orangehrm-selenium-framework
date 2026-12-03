package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.LeavePage;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class LeaveTest extends PageHelper {

    DashboardPage dashboardPage = new DashboardPage();
    LeavePage leavePage = new LeavePage();

    String leaveType = "CAN - Personal";   // confirm this name in the dropdown

    public void applyLeave() {
        String date = nextWorkingDay().format(DateTimeFormatter.ofPattern("yyyy-dd-MM"));

        dashboardPage.openMenu("Leave");
        leavePage.openApplyTab();
        leavePage.selectLeaveType(leaveType);
        leavePage.enterDate("From Date", date);
        leavePage.enterDate("To Date", date);
        leavePage.enterComment("Automation test leave");
        leavePage.clickApply();

        checkContains("Apply leave shows success message",
                leavePage.getToastMessage(), "Success");
    }

    // a random weekday in the future, so repeated runs do not overlap
    private LocalDate nextWorkingDay() {
        LocalDate day = LocalDate.now().plusDays(30 + System.currentTimeMillis() % 200);
        while (day.getDayOfWeek() == DayOfWeek.SATURDAY || day.getDayOfWeek() == DayOfWeek.SUNDAY) {
            day = day.plusDays(1);
        }
        return day;
    }
}
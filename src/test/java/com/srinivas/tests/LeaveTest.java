package com.srinivas.tests;

import com.srinivas.pages.DashboardPage;
import com.srinivas.pages.LeavePage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

public class LeaveTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();
    LeavePage leavePage = new LeavePage();

    String leaveType = "CAN - Bereavement";

    @Test(groups = "regression")
    public void applyLeave() {
        loginAsAdmin();

        dashboardPage.openMenu("Leave");
        leavePage.openApplyTab();

        if (!leavePage.hasLeaveBalance()) {
            String currentUser = leavePage.getLoggedInUserName();
            leaveType = leavePage.addEntitlementForUser(currentUser, leaveType, "10");
            leavePage.openApplyTab();
        }

        String datePattern = leavePage.getDateFormatPattern("From Date");
        String date = nextWorkingDayInCurrentYear().format(DateTimeFormatter.ofPattern(datePattern));

        leavePage.selectLeaveType(leaveType);
        leavePage.enterDate("From Date", date);
        leavePage.enterDate("To Date", date);
        leavePage.enterComment("Automation test leave");
        leavePage.clickApply();

        Assert.assertTrue(leavePage.getToastMessage().contains("Success"),
                "Leave was not applied successfully");
    }

    private LocalDate nextWorkingDayInCurrentYear() {
        LocalDate start = LocalDate.now().plusDays(1);
        LocalDate yearEnd = LocalDate.of(start.getYear(), 12, 31);
        List<LocalDate> workingDays = new ArrayList<>();
        for (LocalDate d = start; !d.isAfter(yearEnd); d = d.plusDays(1)) {
            if (d.getDayOfWeek() != DayOfWeek.SATURDAY && d.getDayOfWeek() != DayOfWeek.SUNDAY) {
                workingDays.add(d);
            }
        }
        if (workingDays.isEmpty()) {
            LocalDate fallback = start;
            while (fallback.getDayOfWeek() == DayOfWeek.SATURDAY || fallback.getDayOfWeek() == DayOfWeek.SUNDAY) {
                fallback = fallback.plusDays(1);
            }
            return fallback;
        }
        return workingDays.get(ThreadLocalRandom.current().nextInt(workingDays.size()));
    }
}
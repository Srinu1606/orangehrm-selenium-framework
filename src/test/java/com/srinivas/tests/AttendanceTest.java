package com.srinivas.tests;

import com.srinivas.pages.AttendancePage;
import com.srinivas.pages.DashboardPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AttendanceTest extends TestSetup {

    DashboardPage dashboardPage = new DashboardPage();
    AttendancePage attendancePage = new AttendancePage();

    @Test(groups = "regression")
    public void punchInAndOut() {
        loginAsAdmin();
        dashboardPage.openMenu("Time");
        attendancePage.openPunchInOut();

        attendancePage.punchIn("Automation punch in");
        Assert.assertEquals(attendancePage.getPunchOutTitle(), "Punch Out");

        attendancePage.punchOut("Automation punch out");
        Assert.assertEquals(attendancePage.getPunchInTitle(), "Punch In");
    }

    @Test(groups = "regression")
    public void viewMyRecords() {
        loginAsAdmin();
        dashboardPage.openMenu("Time");
        attendancePage.openMyRecords();
        attendancePage.clickView();

        Assert.assertTrue(attendancePage.getRecordsTitle().contains("Attendance Records"));
    }
}
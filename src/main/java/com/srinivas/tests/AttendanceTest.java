package com.srinivas.tests;

import com.srinivas.base.PageHelper;
import com.srinivas.pages.AttendancePage;
import com.srinivas.pages.DashboardPage;

public class AttendanceTest extends PageHelper {

    DashboardPage dashboardPage = new DashboardPage();
    AttendancePage attendancePage = new AttendancePage();

    public void punchInAndOut() {
        dashboardPage.openMenu("Time");
        attendancePage.openPunchInOut();

        attendancePage.punchIn("Automation punch in");
        checkEqual("After punch in the page shows Punch Out",
                attendancePage.getPunchOutTitle(), "Punch Out");

        attendancePage.punchOut("Automation punch out");
        checkEqual("After punch out the page shows Punch In",
                attendancePage.getPunchInTitle(), "Punch In");
    }

    public void viewMyRecords() {
        dashboardPage.openMenu("Time");
        attendancePage.openMyRecords();
        attendancePage.clickView();

        checkContains("My Records page opens",
                attendancePage.getRecordsTitle(), "Attendance Records");
    }
}
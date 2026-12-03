package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class AttendancePage extends PageHelper {

    By attendanceTab = By.xpath("//span[normalize-space()='Attendance']");
    By punchInOutLink = By.xpath("//a[text()='Punch In/Out']");
    By myRecordsLink = By.xpath("//a[text()='My Records']");

    By punchInTitle = By.xpath("//*[text()='Punch In']");
    By punchOutTitle = By.xpath("//*[text()='Punch Out']");
    By recordsTitle = By.xpath("//*[contains(text(),'Attendance Records')]");

    By noteBox = By.xpath("//textarea");
    By inButton = By.xpath("//button[normalize-space()='In']");
    By outButton = By.xpath("//button[normalize-space()='Out']");
    By viewButton = By.xpath("//button[normalize-space()='View']");

    public void openPunchInOut() {
        clickOn(attendanceTab);
        clickOn(punchInOutLink);
    }

    public void openMyRecords() {
        clickOn(attendanceTab);
        clickOn(myRecordsLink);
    }

    public void punchIn(String note) {
        typeText(noteBox, note);
        clickOn(inButton);
    }

    public void punchOut(String note) {
        typeText(noteBox, note);
        clickOn(outButton);
    }

    public String getPunchInTitle() {
        return getText(punchInTitle);
    }

    public String getPunchOutTitle() {
        return getText(punchOutTitle);
    }

    public void clickView() {
        clickOn(viewButton);
    }

    public String getRecordsTitle() {
        return getText(recordsTitle);
    }
}
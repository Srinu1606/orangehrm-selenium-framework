package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LeavePage extends PageHelper {

    By applyTab = By.xpath("//a[text()='Apply']");
    By pageTitle = By.xpath("//h6[text()='Apply Leave']");
    By leaveTypeDropdown = By.xpath("//div[contains(@class,'oxd-select-text-input')]");
    By commentBox = By.xpath("//textarea");
    By applyButton = By.xpath("//button[@type='submit']");
    By toastMessage = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");

    public void openApplyTab() {
        clickOn(applyTab);
        waitForElement(pageTitle);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".oxd-form-loader")));
    }

    public void selectLeaveType(String leaveType) {
        clickOn(leaveTypeDropdown);
        clickOn(By.xpath("//div[@role='option' and contains(.,'" + leaveType + "')]"));
    }

    public void enterDate(String label, String date) {
        By dateBox = By.xpath("//label[text()='" + label + "']/following::input");
        clearAndType(dateBox, date);
        clickOn(pageTitle);   // closes the calendar pop-up
    }

    public void enterComment(String comment) {
        typeText(commentBox, comment);
    }

    public void clickApply() {
        clickOn(applyButton);
    }

    public String getToastMessage() {
        return getText(toastMessage);
    }
}
package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class LeavePage extends PageHelper {

    By applyTab = By.xpath("//a[text()='Apply']");
    By entitlementsTab = By.xpath("//span[normalize-space()='Entitlements']");
    By addEntitlementsItem = By.xpath("//a[normalize-space()='Add Entitlements']");
    By pageTitle = By.xpath("//h6[text()='Apply Leave']");
    By leaveTypeDropdown = By.xpath("//div[contains(@class,'oxd-select-text-input')]");
    By noBalanceText = By.xpath("//*[contains(text(),'No Leave Types with Leave Balance')]");
    By userDropdownName = By.cssSelector("p.oxd-userdropdown-name");
    By employeeHintInput = By.xpath("//input[@placeholder='Type for hints...']");
    By entitlementInput = By.xpath("//label[text()='Entitlement']/following::input[1]");
    By confirmButton = By.xpath("//button[normalize-space()='Confirm']");
    By commentBox = By.xpath("//textarea");
    By applyButton = By.xpath("//button[@type='submit']");
    By toastMessage = By.xpath("//p[contains(@class,'oxd-text--toast-message')]");

    public void openApplyTab() {
        clickOn(applyTab);
        waitForElement(pageTitle);
        waitForLoader();
    }

    public boolean hasLeaveBalance() {
        getWait().until(ExpectedConditions.or(
                ExpectedConditions.visibilityOfElementLocated(leaveTypeDropdown),
                ExpectedConditions.visibilityOfElementLocated(noBalanceText)
        ));
        return !getDriver().findElements(leaveTypeDropdown).isEmpty();
    }

    public String getLoggedInUserName() {
        return getText(userDropdownName).trim();
    }

    /** Adds a leave entitlement for the given employee and returns the selected leave type. */
    public String addEntitlementForUser(String employeeName, String preferredLeaveType, String days) {
        clickOn(entitlementsTab);
        clickOn(addEntitlementsItem);
        waitForLoader();

        String firstWord = employeeName.split("\\s+")[0];
        typeText(employeeHintInput, firstWord);
        selectEmployeeSuggestion(employeeName);

        By leaveTypeSelect = By.xpath("(//div[contains(@class,'oxd-select-text-input')])[1]");
        clickOn(leaveTypeSelect);
        String selectedType = selectDropdownOption(preferredLeaveType);

        By leavePeriodSelect = By.xpath("(//div[contains(@class,'oxd-select-text-input')])[2]");
        if (getText(leavePeriodSelect).contains("-- Select --")) {
            clickOn(leavePeriodSelect);
            selectDropdownOption(null);
        }

        typeText(entitlementInput, days);
        clickOn(applyButton);

        try {
            new WebDriverWait(getDriver(), Duration.ofSeconds(3))
                    .until(ExpectedConditions.elementToBeClickable(confirmButton))
                    .click();
        } catch (TimeoutException ignored) {
            // Confirmation modal only appears when updating an existing entitlement.
        }

        waitForElement(toastMessage);
        waitForLoader();
        return selectedType;
    }

    private void selectEmployeeSuggestion(String fullName) {
        String normalizedTarget = fullName.replaceAll("\\s+", " ").trim().toLowerCase();
        By optionsLocator = By.xpath("//div[@role='listbox']//div[@role='option']");
        getWait().until(d -> d.findElements(optionsLocator).stream()
                .anyMatch(el -> !el.getText().contains("Searching") && !el.getText().trim().isEmpty()));

        List<WebElement> options = getDriver().findElements(optionsLocator);
        WebElement match = options.stream()
                .filter(el -> el.getText().replaceAll("\\s+", " ").trim().toLowerCase().contains(normalizedTarget))
                .findFirst()
                .orElse(options.get(0));
        match.click();
    }

    private String selectDropdownOption(String preferredText) {
        By optionsLocator = By.xpath("//div[@role='option']");
        getWait().until(d -> d.findElements(optionsLocator).size() > 1);
        List<WebElement> options = getDriver().findElements(optionsLocator);

        WebElement chosen = null;
        if (preferredText != null) {
            chosen = options.stream()
                    .filter(el -> el.getText().contains(preferredText))
                    .findFirst()
                    .orElse(null);
        }
        if (chosen == null) {
            chosen = options.stream()
                    .filter(el -> !el.getText().contains("-- Select --"))
                    .findFirst()
                    .orElse(options.get(1));
        }
        String text = chosen.getText().trim();
        chosen.click();
        return text;
    }

    public void selectLeaveType(String leaveType) {
        clickOn(leaveTypeDropdown);
        selectDropdownOption(leaveType);
    }

    public String getDateFormatPattern(String label) {
        By dateBox = By.xpath("//label[text()='" + label + "']/following::input[1]");
        String placeholder = waitForElement(dateBox).getAttribute("placeholder");
        if (placeholder != null && placeholder.equalsIgnoreCase("yyyy-mm-dd")) {
            return "yyyy-MM-dd";
        }
        if (placeholder != null && placeholder.equalsIgnoreCase("dd-mm-yyyy")) {
            return "dd-MM-yyyy";
        }
        return "yyyy-dd-MM";
    }

    public void enterDate(String label, String date) {
        By dateBox = By.xpath("//label[text()='" + label + "']/following::input[1]");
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
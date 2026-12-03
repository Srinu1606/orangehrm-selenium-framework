package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class AddEmployeePage extends PageHelper {

    By addEmployeeTab = By.xpath("//a[text()='Add Employee']");
    By firstNameBox = By.xpath("//input[@name='firstName']");
    By lastNameBox = By.xpath("//input[@name='lastName']");
    By saveButton = By.xpath("//button[@type='submit']");
    By personalDetailsHeader = By.xpath("//h6[text()='Personal Details']");

    public void openAddEmployee() {
        clickOn(addEmployeeTab);
    }

    public void enterName(String first, String last) {
        typeText(firstNameBox, first);
        typeText(lastNameBox, last);
    }

    public void save() {
        clickOn(saveButton);
    }

    public String getPersonalDetailsHeader() {
        return getText(personalDetailsHeader);
    }
}
package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class PimPage extends PageHelper {

    By employeeNameBox = By.xpath("//input[@placeholder='Type for hints...']");
    By searchButton = By.xpath("//button[@type='submit']");
    By firstResultRow = By.xpath("//div[@class='oxd-table-card']");

    public void searchEmployee(String name) {
        typeText(employeeNameBox, name);

        By suggestion = By.xpath("//div[@role='option' and contains(.,'" + name + "')]");
        clickOn(suggestion);

        clickOn(searchButton);
    }

    public String getFirstRowText() {
        return getText(firstResultRow);
    }
}
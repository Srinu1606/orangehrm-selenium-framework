package com.srinivas.pages;

import com.srinivas.base.PageHelper;
import org.openqa.selenium.By;

public class LoginPage extends PageHelper {

    By usernameBox = By.xpath("//input[@name='username']");
    By passwordBox = By.xpath("//input[@name='password']");
    By loginButton = By.xpath("//button[@type='submit']");
    By errorMessage = By.xpath("//p[contains(@class,'oxd-alert-content-text')]");

    public void login(String user, String pass) {
        typeText(usernameBox, user);
        typeText(passwordBox, pass);
        clickOn(loginButton);
    }

    public String getErrorMessage() {
        return getText(errorMessage);
    }

    public boolean isLoginPageDisplayed() {
        return isElementDisplayed(loginButton);
    }
}

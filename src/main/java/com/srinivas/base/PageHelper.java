package com.srinivas.base;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageHelper {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static String url = "https://opensource-demo.orangehrmlive.com";

    public void openBrowser() {
        driver = new EdgeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get(url);
    }

    public WebElement waitForElement(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void typeText(By locator, String text) {
        waitForElement(locator).sendKeys(text);
    }

    public void clearAndType(By locator, String text) {
        WebElement element = waitForElement(locator);
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        element.sendKeys(text);
    }

    public void clickOn(By locator) {
        waitForElement(locator).click();
    }

    public void clickByText(String tag, String text) {
        clickOn(By.xpath("//" + tag + "[normalize-space()='" + text + "']"));
    }

    public String getText(By locator) {
        return waitForElement(locator).getText();
    }

    public void checkEqual(String testName, String actual, String expected) {
        if (actual.equals(expected)) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName + " | expected: " + expected + " | actual: " + actual);
        }
    }

    public void checkContains(String testName, String actualText, String expectedPart) {
        if (actualText.contains(expectedPart)) {
            System.out.println("PASS: " + testName);
        } else {
            System.out.println("FAIL: " + testName + " | expected to contain: " + expectedPart + " | actual: " + actualText);
        }
    }

    public void closeBrowser() {
        driver.quit();
    }
}
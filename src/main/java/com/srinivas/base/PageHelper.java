package com.srinivas.base;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PageHelper {

    public static WebDriver driver;
    public static WebDriverWait wait;
    public static String url = "https://opensource-demo.orangehrmlive.com";

    public void openBrowser() {
        EdgeOptions options = new EdgeOptions();
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"))
                || System.getenv("JENKINS_URL") != null;
        if (headless) {
            options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080");
        }
        driver = new EdgeDriver(options);
        if (!headless) {
            driver.manage().window().maximize();
        }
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
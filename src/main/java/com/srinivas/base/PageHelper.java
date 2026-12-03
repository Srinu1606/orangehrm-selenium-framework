package com.srinivas.base;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Supplier;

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

    private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");

    /** Retries a DOM action when an SPA re-render or loading overlay intercepts it. */
    private <T> T retryOnTransient(Supplier<T> action) {
        for (int attempt = 0; attempt < 5; attempt++) {
            try {
                return action.get();
            } catch (StaleElementReferenceException | ElementClickInterceptedException e) {
                if (attempt == 4) {
                    throw e;
                }
            }
        }
        return null;
    }

    public void waitForLoader() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(FORM_LOADER));
    }

    public WebElement waitForElement(By locator) {
        waitForLoader();
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void typeText(By locator, String text) {
        retryOnTransient(() -> {
            waitForElement(locator).sendKeys(text);
            return null;
        });
    }

    public void clearAndType(By locator, String text) {
        retryOnTransient(() -> {
            WebElement element = waitForElement(locator);
            element.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
            element.sendKeys(text);
            return null;
        });
    }

    public void clickOn(By locator) {
        retryOnTransient(() -> {
            waitForElement(locator).click();
            return null;
        });
    }

    public void clickByText(String tag, String text) {
        clickOn(By.xpath("//" + tag + "[normalize-space()='" + text + "']"));
    }

    public String getText(By locator) {
        return retryOnTransient(() -> waitForElement(locator).getText());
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
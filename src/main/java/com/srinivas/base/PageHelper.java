package com.srinivas.base;

import com.srinivas.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.function.Supplier;

public class PageHelper {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();
    private static final ThreadLocal<WebDriverWait> WAIT = new ThreadLocal<>();
    private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");

    public static WebDriver getDriver() {
        return DRIVER.get();
    }

    protected static WebDriverWait getWait() {
        return WAIT.get();
    }

    public void openBrowser() {
        boolean headless = ConfigReader.isHeadless();
        String browser = ConfigReader.get("browser");
        int timeoutSeconds = ConfigReader.getInt("timeout.seconds", 15);
        String baseUrl = ConfigReader.get("base.url");

        WebDriver webDriver = DriverFactory.createDriver(browser, headless);
        DRIVER.set(webDriver);
        WAIT.set(new WebDriverWait(webDriver, Duration.ofSeconds(timeoutSeconds)));

        if (!headless) {
            webDriver.manage().window().maximize();
        }
        webDriver.get(baseUrl);
    }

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
        getWait().until(ExpectedConditions.invisibilityOfElementLocated(FORM_LOADER));
    }

    public WebElement waitForElement(By locator) {
        waitForLoader();
        return getWait().until(ExpectedConditions.elementToBeClickable(locator));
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

    public boolean isElementDisplayed(By locator) {
        return waitForElement(locator).isDisplayed();
    }

    public void closeBrowser() {
        WebDriver webDriver = DRIVER.get();
        if (webDriver != null) {
            webDriver.quit();
        }
        DRIVER.remove();
        WAIT.remove();
    }
}
package com.srinivas.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

/** Creates WebDriver instances for supported browsers with optional headless flags. */
public final class DriverFactory {

    private static final String[] HEADLESS_ARGS = {
            "--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1920,1080"
    };

    private DriverFactory() {
    }

    public static WebDriver createDriver(String browser, boolean headless) {
        String target = browser == null ? "edge" : browser.trim().toLowerCase();
        switch (target) {
            case "chrome":
                ChromeOptions chromeOptions = new ChromeOptions();
                if (headless) {
                    chromeOptions.addArguments(HEADLESS_ARGS);
                }
                return new ChromeDriver(chromeOptions);
            case "edge":
                EdgeOptions edgeOptions = new EdgeOptions();
                if (headless) {
                    edgeOptions.addArguments(HEADLESS_ARGS);
                }
                return new EdgeDriver(edgeOptions);
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser + ". Use 'edge' or 'chrome'.");
        }
    }
}

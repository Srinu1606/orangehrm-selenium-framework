package com.srinivas.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.srinivas.base.PageHelper;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.util.Arrays;

public class ReportListener implements ITestListener {

    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();

    @Override
    public void onTestStart(ITestResult result) {
        String name = result.getMethod().getMethodName();
        Object[] params = result.getParameters();
        if (params != null && params.length > 0) {
            name = name + " " + Arrays.toString(params);
        }
        TEST.set(Report.get().createTest(name));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        TEST.get().pass("Test passed");
        TEST.remove();
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest extentTest = TEST.get();
        extentTest.fail(result.getThrowable());

        WebDriver driver = PageHelper.getDriver();
        if (driver != null) {
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            extentTest.addScreenCaptureFromBase64String(screenshot, "Failure screenshot");
        }
        TEST.remove();
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest skipped = TEST.get();
        if (skipped == null) {
            skipped = Report.get().createTest(result.getMethod().getMethodName());
        }
        if (result.getThrowable() != null) {
            skipped.skip(result.getThrowable());
        } else {
            skipped.skip("Test skipped");
        }
        TEST.remove();
    }

    @Override
    public void onFinish(ITestContext context) {
        Report.get().flush();
    }
}
package com.srinivas.listeners;

import com.aventstack.extentreports.ExtentTest;
import com.srinivas.base.PageHelper;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ReportListener implements ITestListener {

    private static ExtentTest test;

    @Override
    public void onTestStart(ITestResult result) {
        test = Report.get().createTest(result.getMethod().getMethodName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        test.pass("Test passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        test.fail(result.getThrowable());

        if (PageHelper.driver != null) {
            String screenshot = ((TakesScreenshot) PageHelper.driver).getScreenshotAs(OutputType.BASE64);
            test.addScreenCaptureFromBase64String(screenshot, "Failure screenshot");
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest skipped = Report.get().createTest(result.getMethod().getMethodName());
        if (result.getThrowable() != null) {
            skipped.skip(result.getThrowable());
        } else {
            skipped.skip("Test skipped");
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        Report.get().flush();
    }
}
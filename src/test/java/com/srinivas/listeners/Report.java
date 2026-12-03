package com.srinivas.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.srinivas.config.ConfigReader;

public class Report {

    private static ExtentReports extent;

    public static synchronized ExtentReports get() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setDocumentTitle("OrangeHRM Automation");
            spark.config().setReportName("OrangeHRM Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Srinivas");
            extent.setSystemInfo("Application", "OrangeHRM Demo");
            extent.setSystemInfo("Browser", ConfigReader.get("browser"));
            extent.setSystemInfo("Headless", String.valueOf(ConfigReader.isHeadless()));
        }
        return extent;
    }
}
package com.srinivas.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Report {

    private static ExtentReports extent;

    public static ExtentReports get() {
        if (extent == null) {
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/ExtentReport.html");
            spark.config().setDocumentTitle("OrangeHRM Automation");
            spark.config().setReportName("OrangeHRM Test Report");

            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Tester", "Srinivas");
            extent.setSystemInfo("Application", "OrangeHRM Demo");
        }
        return extent;
    }
}
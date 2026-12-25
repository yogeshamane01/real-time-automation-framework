
package com.qa.automation.utilities;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportManager {

    private static ExtentReports extent;
    private static ExtentSparkReporter sparkReporter;
    private static ExtentTest test;

    public static void initReport() {

        sparkReporter = new ExtentSparkReporter("Reports/AutomationReport.html");

        extent = new ExtentReports();

        extent.attachReporter(sparkReporter);

        extent.setSystemInfo("Project Name", "Real-Time Automation Framework");
        extent.setSystemInfo("Tester", "Yogesh");
        extent.setSystemInfo("Browser", "Chrome");
    }

    public static void createTest(String testName) {

        test = extent.createTest(testName);
    }

    public static ExtentTest getTest() {

        return test;
    }

    public static void flushReport() {

        extent.flush();
    }
}

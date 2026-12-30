
package com.qa.automation.listeners;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.automation.tests.BaseTest;
import com.qa.automation.utilities.ExtentReportManager;
import com.qa.automation.utilities.ScreenshotUtil;


public class TestListener implements ITestListener {

    @Override
    public void onStart(ITestContext context) {

        ExtentReportManager.initReport();
        System.out.println("Extent Report Initialized");
    }

    @Override
    public void onTestStart(ITestResult result) {

        String testName = result.getTestClass().getName()
                + "." + result.getMethod().getMethodName();

        ExtentReportManager.createTest(testName);

        System.out.println("Test Started: " + testName);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        ExtentReportManager.getTest().pass("Test Passed");

        captureTestScreenshot(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        ExtentReportManager.getTest().fail(result.getThrowable());

        captureTestScreenshot(result, "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        ExtentReportManager.getTest().skip("Test Skipped");

        captureTestScreenshot(result, "SKIPPED");
    }

    @Override
    public void onFinish(ITestContext context) {

        ExtentReportManager.flushReport();

        System.out.println("Extent Report Generated Successfully");
    }

    private void captureTestScreenshot(ITestResult result, String status) {

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testClass;

            if (baseTest.getDriver() != null) {

                String testName = result.getMethod().getMethodName();

                String screenshotPath = ScreenshotUtil.captureScreenshot(
                        baseTest.getDriver(),
                        testName + "_" + status
                );

                if (screenshotPath != null) {
                    ExtentReportManager.getTest()
                            .addScreenCaptureFromPath(screenshotPath);
                }
            }
        }
    }
}

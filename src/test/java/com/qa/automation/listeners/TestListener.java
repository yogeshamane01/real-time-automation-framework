
package com.qa.automation.listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.qa.automation.tests.BaseTest;
import com.qa.automation.utilities.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onTestSuccess(ITestResult result) {
        captureTestScreenshot(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        captureTestScreenshot(result, "FAIL");
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        captureTestScreenshot(result, "SKIPPED");
    }

    private void captureTestScreenshot(ITestResult result, String status) {

        Object testClass = result.getInstance();

        if (testClass instanceof BaseTest) {

            BaseTest baseTest = (BaseTest) testClass;

            if (baseTest.getDriver() != null) {
                String testName = result.getMethod().getMethodName();

                ScreenshotUtil.captureScreenshot(
                    baseTest.getDriver(),
                    testName + "_" + status
                );
            }
        }
    }
}

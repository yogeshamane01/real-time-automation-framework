
package com.qa.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

import com.qa.automation.utilities.Log;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {

        Log.info("========== Browser Setup Started ==========");

        driver = new ChromeDriver();

        Log.info("Chrome browser launched successfully");
    }

    @AfterMethod
    public void tearDown() {

        if (driver != null) {

            Log.info("Closing browser");

            driver.quit();

            Log.info("Browser closed successfully");
        }

        Log.info("========== Browser Teardown Completed ==========");
    }

    public WebDriver getDriver() {
        return driver;
    }
}

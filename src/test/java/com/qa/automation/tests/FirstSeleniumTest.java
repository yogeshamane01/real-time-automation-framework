
package com.qa.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstSeleniumTest {

	private WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();

	}

	@Test
	public void launchBrowser() {
		driver.get("https://www.saucedemo.com/");

		String actualTitle = driver.getTitle();

		Assert.assertEquals(actualTitle, "Swag Labs", "Page title verification failed!");
		System.out.println("Page title verification passed!");

	}

	@AfterMethod
	public void tearDown() {
		if(driver != null) {
			driver.quit();
		}
	}

}

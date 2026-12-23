
package com.qa.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstSeleniumTest extends BaseTest {

	@Test
	public void launchBrowser() {
		driver.get("https://www.saucedemo.com/");

		String actualTitle = driver.getTitle();

		Assert.assertEquals(actualTitle, "Swag Labs", "Page title verification failed!");
		System.out.println("Page title verification passed!");

	}
}

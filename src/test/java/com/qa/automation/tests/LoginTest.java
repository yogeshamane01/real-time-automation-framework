package com.qa.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.automation.pages.LoginPage;

public class LoginTest extends BaseTest{

	@Test
	public void validLoginTest() {

		driver.get("https://www.saucedemo.com/");

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("standard_user", "secret_sauce");

		String actualTitle = driver.getTitle();

		Assert.assertEquals(actualTitle, "Swag Labs","Login verification failed!");

		String actualHeading = loginPage.getProductsPageHeading();
		Assert.assertEquals(actualHeading, "Products","Products page verification failed!");
//		ScreenshotUtil.captureScreenshot(driver, "validLoginTest");
	}

	@Test
	public void invalidUsernameTest() {

		driver.get("https://www.saucedemo.com/");

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("invalid_user", "secret_sauce");
		String actualErrorMessage = loginPage.getLoginErrorMessage();

		String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";

		Assert.assertEquals(actualErrorMessage, expectedErrorMessage,"Error message verification failed!");
//		ScreenshotUtil.captureScreenshot(driver, "invalidUsernameTest");
	}

	@Test
	public void invalidPasswordTest() {

		driver.get("https://www.saucedemo.com/");

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("standard_user", "wrong_password");
		String actualErrorMessage = loginPage.getLoginErrorMessage();

		String expectedErrorMessage = "Epic sadface: Username and password do not match any user in this service";

		Assert.assertEquals(actualErrorMessage, expectedErrorMessage,"Error message verification failed!");
//		ScreenshotUtil.captureScreenshot(driver, "invalidPasswordTest");
	}

	@Test
	public void blankCredentialsTest() {

		driver.get("https://www.saucedemo.com/");

		LoginPage loginPage = new LoginPage(driver);

		loginPage.login("", "");
		String actualErrorMessage = loginPage.getLoginErrorMessage();

		String expectedErrorMessage = "Epic sadface: Username is required";

		Assert.assertEquals(actualErrorMessage, expectedErrorMessage,"Error message verification failed!");
//		ScreenshotUtil.captureScreenshot(driver, "blankCredentialsTest");
	}
}

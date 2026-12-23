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
	}
}


package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.qa.automation.utilities.Log;

public class LoginPage extends BasePage {

	@FindBy(id = "user-name")
	private WebElement username;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(id = "login-button")
	private WebElement loginButton;

	private By userLocator = By.id("user-name");
	private By passLocator = By.id("password");
	private By submitButtonLocator = By.id("login-button");
	private By productsHeading = By.className("title");
	private By errorMessageLocator = By.cssSelector("h3[data-test='error']");

	public LoginPage(WebDriver driver) {

		super(driver);

		PageFactory.initElements(driver, this);

		Log.info("LoginPage initialized");
	}

	public void login(String user, String pass) {

		Log.info("Login process started");

		enterText(userLocator, user);

		enterText(passLocator, pass);

		clickElement(submitButtonLocator);

		Log.info("Login process completed");
	}

	public String getProductsPageHeading() {

		Log.info("Retrieving Products page heading");

		return getElementText(productsHeading);
	}

	public String getLoginErrorMessage() {

		Log.info("Retrieving login error message");

		return getElementText(errorMessageLocator);
	}
}

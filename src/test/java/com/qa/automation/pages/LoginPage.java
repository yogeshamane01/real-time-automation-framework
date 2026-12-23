package com.qa.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage extends BasePage{

    @FindBy(id = "user-name")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login-button")
    private WebElement loginButton;
    
    private By userLocator = By.id("user-name");
    private By passLocator = By.id("password");
    private By submitButtonLocator = By.id("login-button");

    public LoginPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver, this);
    }
    
    public void login(String user, String pass) {
//    	username.sendKeys(user);
//    	password.sendKeys(pass);
//    	loginButton.click();
    	
    	
    	waitForVisibility(userLocator).sendKeys(user);
    	waitForVisibility(passLocator).sendKeys(pass);
    	waitForClickability(submitButtonLocator).click();
    }
}
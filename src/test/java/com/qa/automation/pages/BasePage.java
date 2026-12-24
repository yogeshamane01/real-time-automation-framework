package com.qa.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class BasePage {
	
	protected WebDriver driver;
	private WebDriverWait wait;
	
	public BasePage(WebDriver driver) {
		this.driver = driver;
		 wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	}
	
	/*
	 *This Method is used to wait until locator is visible  
	 */


	public WebElement waitForVisibility(By locator) {
		
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}
	
	
	/*
	 *This Method is used to wait until locator is clickable 
	 */
	public WebElement waitForClickability(By locator) {
		
		return wait.until(ExpectedConditions.elementToBeClickable(locator));
	}
	
//	This method is used to click any button
	public void clickElement(By locator) {
		waitForClickability(locator).click();
	}
	
//	This method is used to send the text in any field
	public void enterText(By locator, String text) {
		WebElement element = waitForVisibility(locator);
		element.clear();
		element.sendKeys(text);
	}
	
//	 This method is used to get the Lable/Text of the field
	public String getElementText(By locator) {
		return waitForVisibility(locator).getText();
	}
	
	
	
	
	
}

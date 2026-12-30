
package com.qa.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.qa.automation.utilities.Log;

public class BasePage {

    protected WebDriver driver;

    private WebDriverWait wait;

    public BasePage(WebDriver driver) {

        this.driver = driver;

        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        Log.info("BasePage initialized");
    }

    /*
     * Wait until the element is visible
     */
    public WebElement waitForVisibility(By locator) {

        Log.info("Waiting for element visibility: " + locator);

        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator));

        Log.info("Element is visible: " + locator);

        return element;
    }

    /*
     * Wait until the element is clickable
     */
    public WebElement waitForClickability(By locator) {

        Log.info("Waiting for element clickability: " + locator);

        WebElement element = wait.until(
                ExpectedConditions.elementToBeClickable(locator));

        Log.info("Element is clickable: " + locator);

        return element;
    }

    /*
     * Click any element
     */
    public void clickElement(By locator) {

        try {

            Log.info("Clicking element: " + locator);

            waitForClickability(locator).click();

            Log.info("Element clicked successfully: " + locator);

        } catch (Exception e) {

            Log.error("Failed to click element: " + locator, e);

            throw e;
        }
    }

    /*
     * Enter text into any field
     */
    public void enterText(By locator, String text) {

        try {

            Log.info("Entering text into field: " + locator);

            WebElement element = waitForVisibility(locator);

            element.clear();

            element.sendKeys(text);

            Log.info("Text entered successfully into field: " + locator);

        } catch (Exception e) {

            Log.error("Failed to enter text into field: " + locator, e);

            throw e;
        }
    }

    /*
     * Retrieve text from any element
     */
    public String getElementText(By locator) {

        try {

            Log.info("Retrieving text from element: " + locator);

            String elementText = waitForVisibility(locator).getText();

            Log.info("Text retrieved successfully from element: " + locator);

            return elementText;

        } catch (Exception e) {

            Log.error("Failed to retrieve text from element: " + locator, e);

            throw e;
        }
    }
}

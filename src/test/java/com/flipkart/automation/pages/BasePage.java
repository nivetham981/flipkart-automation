package com.flipkart.automation.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {

	    protected WebDriver driver;
	    protected WebDriverWait wait;

	    // Constructor
	    public BasePage(WebDriver driver) {
	        this.driver = driver;
	        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    }

	    // Wait until element is visible
	    protected WebElement waitForVisible(By locator) {
	        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	    }

	    // Wait until element is clickable
	    protected WebElement waitForClickable(By locator) {
	        return wait.until(ExpectedConditions.elementToBeClickable(locator));
	    }

	    // Click element
	    protected void click(By locator) {
	        waitForClickable(locator).click();
	    }

	    // Enter text
	    protected void sendKeys(By locator, String text) {
	        waitForVisible(locator).sendKeys(text);
	    }

	    // Clear and enter text
	    protected void clearAndType(By locator, String text) {
	        WebElement element = waitForVisible(locator);
	        element.clear();
	        element.sendKeys(text);
	    }
	}

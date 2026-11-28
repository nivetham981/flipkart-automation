package com.flipkart.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    // Locators
    private By closeLoginPopup = By.xpath("//span[@role='button' and text()='✕']");
    private By searchBox = By.name("q");

    // Constructor
    public HomePage(WebDriver driver) {
        super(driver);
    }

    // Close login popup if displayed
    public void closePopup() {
        try {
            click(closeLoginPopup);
        } catch (TimeoutException e) {
            System.out.println("Login popup did not appear");
        }
    }

    // Search for a product
    public void searchProduct(String product) {
        sendKeys(searchBox, product);
        waitForVisible(searchBox).sendKeys(Keys.ENTER);
    }
}
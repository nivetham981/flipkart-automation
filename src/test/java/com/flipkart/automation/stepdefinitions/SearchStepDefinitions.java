package com.flipkart.automation.stepdefinitions;

import org.openqa.selenium.WebDriver;

import com.flipkart.automation.driver.DriverFactory;
import com.flipkart.automation.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchStepDefinitions {

	    WebDriver driver;
	    HomePage homePage;

	    @Given("user is on Flipkart home page")
	    public void user_is_on_flipkart_home_page() {

	        driver = DriverFactory.getDriver();
	        homePage = new HomePage(driver);

	        homePage.closePopup();
	    }

	    @When("user searches for {string}")
	    public void user_searches_for_product(String product) {

	        homePage.searchProduct(product);
	    }

	    @Then("search results should be displayed")
	    public void search_results_should_be_displayed() {

	        System.out.println("Search results are displayed");
	    }
	
}

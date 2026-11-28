package com.flipkart.automation.hooks;

import org.openqa.selenium.WebDriver;

import com.flipkart.automation.driver.DriverFactory;
import com.flipkart.automation.utils.ConfigReader;

import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {

	    WebDriver driver;

	    @Before
	    public void setUp() {

	        driver = DriverFactory.initDriver();

	        String url = ConfigReader.getProperty("url");
	        driver.get(url);
	    }

	    @After
	    public void tearDown() {

	        DriverFactory.quitDriver();
	    }
	}


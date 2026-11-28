package com.flipkart.automation.driver;

import java.time.Duration;

import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;

import com.flipkart.automation.utils.ConfigReader;

public class DriverFactory {

	private static WebDriver driver;

	// Initialize browser
	public static WebDriver initDriver() {

		ConfigReader.loadProperties();

		String browser = ConfigReader.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {

		    ChromeOptions options = new ChromeOptions();

		    options.setPageLoadStrategy(PageLoadStrategy.EAGER);

		    driver = new ChromeDriver(options);
		}
		else if (browser.equalsIgnoreCase("edge")) {
		    driver = new EdgeDriver();
		}
		else {
		    throw new RuntimeException("Unsupported browser: " + browser);
		}
		driver.manage().timeouts()
	      .pageLoadTimeout(Duration.ofSeconds(60));

	driver.manage().window().maximize();

	return driver;
}

// Get the current driver
public static WebDriver getDriver() {
	return driver;
}

// Close browser
public static void quitDriver() {
	if (driver != null) {
		driver.quit();
		driver = null;
	}

}
}

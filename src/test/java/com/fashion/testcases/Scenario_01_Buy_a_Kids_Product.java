package com.fashion.testcases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.fashion.pages.Dashboard;

public class Scenario_01_Buy_a_Kids_Product {
	

	@Test
	public void tc_01_h2o_Login() throws Exception {
		// Browser
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		Dashboard dashboard = new Dashboard(driver);
		// Type URL
		driver.get(dashboard.getPropertyValue("baseURL"));
		dashboard.enterUserName();
		dashboard.enterPassword();
		dashboard.clickLoginButton();
	}
}

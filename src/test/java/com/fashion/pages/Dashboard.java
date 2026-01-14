package com.fashion.pages;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Dashboard {
	WebDriver driver;
	// Dashboard page locators
	// Locators for login page
	By login_Username_editbox = By.id("username");
	By login_Password_editbox = By.id("password");
	By login_Login_Button = By.xpath("//button[text()='Login']");
	By homepage_UserManagement_tab = By.xpath("//*[text()='User Management']");
	By homepage_DeviceManagement_tab = By.xpath("//*[text()='Device Management']");
	By homepage_EcommerceFashion_tab = By.xpath("//*[text()='E-commerce-Fashion']");
	By homepage_H2OJewellery_tab = By.xpath("//*[text()='H2O Jewellery']");
	By homepage_LoggedInAs_text = By.id("userDisplay");
	By homepage_Logout_button = By.xpath("//*[text()='Logout']");

	// Constructor that will be automatically called as soon as the object of the
	// class is created
	public Dashboard(WebDriver driver) {
		this.driver = driver;
	}

	// read property file test data
	public String getPropertyValue(String key) throws Exception {
		// Classname objectName = new Classname();
		Properties p = new Properties();
		FileInputStream fi = new FileInputStream(".\\src\\test\\resources\\testdata\\QA_F1_testdata.properties");
		p.load(fi);

		String keyValue = p.getProperty(key);
		return keyValue;
	}

	public void enterUserName() throws Exception {
		driver.findElement(login_Username_editbox).sendKeys(getPropertyValue("login_Username"));
	}

	public void enterPassword() throws Exception {
		driver.findElement(login_Password_editbox).sendKeys(getPropertyValue("login_Password"));
	}

	public void clickLoginButton() {
		driver.findElement(login_Login_Button).click();
	}

	public void clikcUserManagementTab() {
		driver.findElement(homepage_UserManagement_tab).click();
	}

	public void clikcDeviceManagementTab() {
		driver.findElement(homepage_DeviceManagement_tab).click();
	}

	public void clickEcommerceFashionTab() {
		driver.findElement(homepage_EcommerceFashion_tab).click();
	}

	public void clickH2OJewelleryTab() {
		driver.findElement(homepage_H2OJewellery_tab).click();
	}

	public void clickLogoutButton() {
		driver.findElement(homepage_Logout_button).click();
	}
	//Get the text who Logged In As text
	public String getTextLoggedInAs() {
		String loggedInUserName = driver.findElement(homepage_LoggedInAs_text).getText();
		return loggedInUserName;		
	}
	
}

package com.orangehrm.pages;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actionDriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage {

	private ActionDriver actionDriver;
	
	//Define Locators
	private By userName = By.name("username");
	private By passwordField = By.cssSelector("input[type='password']");
	private By loginBtn = By.xpath("//button[text()=' Login ']");
	private By errorMessage = By.xpath("//p[text()='Invalid credentials']");
	private static final Logger logger = BaseClass.logger;
	
	//Constructor
	public LoginPage(WebDriver driver) {
		//this.actionDriver = new ActionDriver(driver);
		this.actionDriver = BaseClass.getActionDriver();
		logger.info("Action Driver is created");
		
	}
	
	//Method to login
	public void login(String login, String password) {
		
		actionDriver.enterText(userName, login);
		actionDriver.enterText(passwordField, password);
		actionDriver.click(loginBtn);
		
	}
	
	//Method to check if error is displayed
	public boolean errorMsgDisplayed() {
		return actionDriver.isElementToBeDisplayed(errorMessage);
	}
	
	//Get error message
	public String getErrorMessage()
	{
		String errMsg = actionDriver.getText(errorMessage);
		return errMsg;
	}
	
	//Verify Error Message
	public boolean verifyErrorMessage(String expectedValue)
	{
		return actionDriver.compareText(errorMessage, expectedValue);
	}
}


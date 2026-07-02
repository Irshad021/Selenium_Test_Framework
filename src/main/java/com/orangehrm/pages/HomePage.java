package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actionDriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {

	private ActionDriver actionDriver;
	//Locators
	private By adminTab = By.xpath("//h6[text()='Dashboard']");
	private By userIDBtn = By.className("oxd-userdropdown-name");
	private By logoutBtn = By.linkText("Logout");
	private By orangeHRMLogo = By.xpath("//div[@class='oxd-brand-banner']//img");
			
	
	//Constructor
	public HomePage(WebDriver driver) {
		//this.actionDriver = new ActionDriver(driver);
		this.actionDriver = BaseClass.getActionDriver();
		
	}
	
	//Method to verify the Admin Tab is visible
	public boolean adminTabVisible()
	{
		return actionDriver.isElementToBeDisplayed(adminTab);
	}
	
	public boolean orangeHRMLogo() {
		return actionDriver.isElementToBeDisplayed(orangeHRMLogo);
	}
	
	public void logout() {
		actionDriver.click(userIDBtn);
		actionDriver.click(logoutBtn);
	}
}

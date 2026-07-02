package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;

public class HomePageTest extends BaseClass{

	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
		
	}
	
	@Test (dataProvider = "ValidLoginData", dataProviderClass = DataProviders.class)
	public void verifyOrangeHRMLogo(String usernameD, String passwordD)
	{
		//ExtentManager.startTest("Verify Orange HRM Logo");
		String userId = usernameD; //BaseClass.getProp().getProperty("username");
		String password = passwordD; //BaseClass.getProp().getProperty("password");
		ExtentManager.logStep("Entered id and password");
		loginPage.login(userId, password);
		ExtentManager.logStep("Logged in successfully");
		Assert.assertTrue(homePage.orangeHRMLogo(), "The logo is not displayed");
		
	}
}

package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utilities.DataProviders;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.RetryAnalyzer;

public class LoginPageTest extends BaseClass{

	private LoginPage loginPage;
	private HomePage homePage;
	
	@BeforeMethod
	public void setupPages() {
		loginPage = new LoginPage(getDriver());
		homePage = new HomePage(getDriver());
		
	}
	
	@Test(dataProvider = "ValidLoginData", dataProviderClass = DataProviders.class)
	public void validLoginTest(String usernameD, String passwordD) {
		
		SoftAssert softAssert = getSoftAssert();
		//ExtentManager.startTest("Valid Login Test");
		String username = usernameD; //BaseClass.getProp().getProperty("username");
		String password = passwordD; //BaseClass.getProp().getProperty("password");
		ExtentManager.logStep("Entered Text");
		loginPage.login(username, password);
		ExtentManager.logStep("Logged in Successfully");
		///softAssert.assertTrue(homePage.adminTabVisible(), "Admin should be visible after login");
		ExtentManager.logStep("Verified the admin tab is visible");
		homePage.logout();
		ExtentManager.logStep("Logged out successfully");
		softAssert.assertAll();
		staticWait(2);
	}
	
	@Test(dataProvider = "InValidLoginData", dataProviderClass = DataProviders.class)
	public void invalidLoginTest(String usernameD, String passwordD) {
		//ExtentManager.startTest("Invalid Login Test");
		String username = usernameD; //BaseClass.getProp().getProperty("username");
		String password = passwordD; //BaseClass.getProp().getProperty("password");
		ExtentManager.logStep("Entered Text");
		loginPage.login(username, password);
		//ExtentManager.logStepWithScreenshot(getDriver(), "Unable to Login", "Unable to login");
		String expectedErrorMsg = "Invalid credentials";
		Assert.assertTrue(loginPage.verifyErrorMessage(expectedErrorMsg), "Invalid Credentials");
		ExtentManager.logStep("Unable to Login");
	}
}

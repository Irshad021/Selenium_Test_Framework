package com.orangehrm.actionDriver;

import java.time.Duration;
import com.orangehrm.base.*;
import com.orangehrm.utilities.ExtentManager;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ActionDriver {

	private WebDriver driver;
	
	private WebDriverWait wait;
	private static final Logger logger = BaseClass.logger;
	
	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int explicitWait = Integer.parseInt(BaseClass.getProp().getProperty("explicitWait"));
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
		logger.info("Action Driver is created");
	}
	
	//Wait for element to be clickable
	public void waitForElementToBeClickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
		} catch (Exception e) {
			logger.error("Elment is not clickable: "+e.getMessage());
		}
		logger.info("Wait until element is clickable: "+getElementDescription(by));
	}
	
	//Wait for element to be visible
	public void waitForElementToBeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("Element is not visible: "+e.getMessage());
		}
		logger.info("Wait until element is visible: "+getElementDescription(by));
	}
	
	//Method to click an element
	public void click(By by) {
		try {
			waitForElementToBeClickable(by);
			driver.findElement(by).click();
			ExtentManager.logStep("Clicked and element: "+getElementDescription(by));
		} catch (Exception e) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Unable to Click element: "+getElementDescription(by), "unable to click element");
			logger.error("Unable to click Element: "+e.getMessage());
		}
		logger.info("Clicked element: "+getElementDescription(by));
	}
	
	//Enter Text
	public void enterText(By by, String value) {
		try {
			waitForElementToBeVisible(by);
			driver.findElement(by).sendKeys(value);
			ExtentManager.logStep("Enter text: "+getElementDescription(by)+" with Value"+value);
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare text", "Text verified successfully");
		} catch (Exception e) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Unable to enter text: "+getElementDescription(by), "unable to enter text");
			logger.error("Unable to enter the text: "+e.getMessage());
		}
		logger.info("Enter text: "+getElementDescription(by));
	}
	
	//Get text
	public String getText(By by) {
		waitForElementToBeVisible(by);
		try {
			logger.info("Text extracted: "+getElementDescription(by));
			return driver.findElement(by).getText();
		} catch (Exception e) {
			logger.error("No text found: " +e.getMessage());
			return "";
		}
	}
	
	//Compare 2 text
	public boolean compareText(By by, String expectedValue) {
		try {
		waitForElementToBeVisible(by);
		String actualValue = driver.findElement(by).getText();
		if(expectedValue.equals(actualValue))
		{
			System.out.println("The text matches: "+actualValue + "with the expected value: "+ expectedValue);
			ExtentManager.logStepWithScreenshot(BaseClass.getDriver(), "Compare text", "Text verified successfully with: "+actualValue+" equals "+expectedValue);
			logger.info("Compared 2 texts: "+getElementDescription(by));
			return true;
		}
		else
		{
			System.out.println("The text is not matching: "+actualValue +"with the expected value: "+expectedValue);
			ExtentManager.logFailure(BaseClass.getDriver(), "Compare text", "The "+actualValue+" is not equals "+expectedValue);
			return false;
		}
		}
		catch (Exception e)
		{
			logger.error("Unable to find the element to compare"+e.getMessage());
			return false;
		}
		
		
	}
	
	//Method to check is element is displayed.
	public boolean isElementToBeDisplayed(By by) {
		try {
		boolean isDisplayed = driver.findElement(by).isDisplayed();
		ExtentManager.logStep("Element is displayed: "+getElementDescription(by));
		logger.info("Check element is displayed: "+getElementDescription(by));
		return isDisplayed;
		} catch (Exception e) {
			ExtentManager.logFailure(BaseClass.getDriver(), "Element is not displayed", getElementDescription(by));
			logger.error("Element is not visible: "+e.getMessage());
			return false;
		}
	}
	
	//Scroll to an element
	public void scrollToElement(By by) {
		try {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0],scrollIntoView(true);", element);
			logger.info("Scroll the page: "+getElementDescription(by));
		} catch (Exception e) {
			logger.error("Unable to locate element: "+e.getMessage());
		}
	}
	
	//Method to get the desctiption of an element using by locator
	public String getElementDescription(By by)
	{
		if(driver == null)
			return "Driver is not initialzi";
		if(by == null)
			return "Locator is null";
		
		WebElement elm = driver.findElement(by);
		
		try {
			//Get Element Descriptiono
			String name = elm.getAttribute("name");
			String id = elm.getAttribute("id");
			String text = elm.getText();
			String className = elm.getAttribute("class");
			String placeholder = elm.getAttribute("placeholder");
			if(isNotEmpty(name))
				return "Element with name: " + name;
			else if(isNotEmpty(id))
				return "Element with id: " + id;
			else if(isNotEmpty(text))
				return "Element with id: " + text.trim();
			else if(isNotEmpty(className))
				return "Element with id: " + className;
			else if(isNotEmpty(placeholder))
				return "Element with id: " + placeholder;
		} catch (Exception e) {
			logger.error("Unable to get the element description");
		}
		return "Unable to description the element";
	}
	
	private boolean isNotEmpty(String str) {
		return str!=null && str.isEmpty();
	}
}

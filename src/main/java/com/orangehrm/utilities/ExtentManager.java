package com.orangehrm.utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentManager {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
	private static Map<Long, WebDriver> driverMap= new HashMap<>();
	
	//Initialize Extent Report
	public synchronized static ExtentReports getReporter() {
		if(extent==null)
		{
			String reportPath = System.getProperty("user.dir")+"/src/test/resources/extentreports/ExtentReport.html";
			ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
			spark.config().setReportName("Automation Test Report");
			spark.config().setDocumentTitle("OrangeHRM Report");
			spark.config().setTheme(Theme.DARK);
			extent = new ExtentReports();
			extent.attachReporter(spark);
			extent.setSystemInfo("Operating System ", System.getProperty("os.name"));
			extent.setSystemInfo("Java Version ", System.getProperty("java.version"));
			
			
		}
		return extent;
	}
	
	//Start the test
	public synchronized static ExtentTest startTest(String testName) {
		ExtentTest extentTest = getReporter().createTest(testName);
		test.set(extentTest);
		return extentTest;
		
		
	}
	
	//End the test
	public synchronized static void endTest() {
		getReporter().flush();
	}
	
	//Get Current Thread's Test
	public static ExtentTest getTest() {
		return test.get();
	}
	
	//Method to get the name of the current test
	public static String getTestName() {
		ExtentTest currentTest = getTest();
		if(currentTest!=null)
			return currentTest.getModel().getName();
		else
			return "No test is currently active for this thread";
	}
	
	//Log a step
	public static void logStep(String logMessage) {
		getTest().info(logMessage);
		
	}
	
	//Log a step with screenshot
	public static void logStepWithScreenshot(WebDriver driver, String logMessage, String screenshotMessage)
	{
		attachScreenshot(driver, screenshotMessage);
		getTest().pass(logMessage);
		
		//screenshot method
		
	}
	//Loa a Failure
	public static void logFailure(WebDriver driver, String logMessage, String screenshotMessage) {
		String colorMsg = String.format("<span style='color:red;'>%s</span>", logMessage);
		attachScreenshot(driver, screenshotMessage);
		getTest().fail(colorMsg);
		
	}
	//Log a skip
	public static void logSkip(String logMessage) {
		String colorMsg = String.format("<span style='color:orange;'>%s</span>", logMessage);
		getTest().skip(logMessage);
		
	}
	
	//Take Screenshot with date and time
	public synchronized static String takeScreenshot(WebDriver driver, String ssName) {
		System.out.println("Taking Screenshot...");
		TakesScreenshot ts= (TakesScreenshot)driver;
		System.out.println(driver);
		File src = ts.getScreenshotAs(OutputType.FILE);
		//Format date and time for file name
		String timeStamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
		
		//Saving a screenshot
		
		String desPath = System.getProperty("user.dir")+"/src/test/resources/screenshots/"+ssName+timeStamp+".png";
		File finalPath = new File(desPath);
		System.out.println("Saving screenshot to: " + desPath);
		System.out.println("Source Exists : " + src.exists());
		try {
			FileUtils.copyFile(src,  finalPath);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		///Convert Screenshot to Base64 for embedding in Reports
		String base64Format = convertToBase64(finalPath);
		return base64Format;
	}
	
	//Convert Screenshot to Base64 Format
	public static String convertToBase64(File screenshotFile) {
		
		String base64Format = "";
		//Read the file content into a byte array
		byte[] fileContent = null;
		try {
			fileContent = FileUtils.readFileToByteArray(screenshotFile);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		//convert  the byte array to Base64
		base64Format = Base64.getEncoder().encodeToString(fileContent);
		return base64Format;
	}
	//Register driver
	public static void registerDriver(WebDriver driver) {
		driverMap.put(Thread.currentThread().getId(), driver);
	}
	
	//Attach Screenshot using Base64
	public synchronized static void attachScreenshot(WebDriver driver, String message) {
		System.out.println("attachScreenshot called");
			try {
				String ScreenshotB64 = takeScreenshot(driver, getTestName());
				getTest().info(message, com.aventstack.extentreports.MediaEntityBuilder.createScreenCaptureFromBase64String(ScreenshotB64).build());
			} catch (Exception e) {
				getTest().fail("Failed to attach screenshot");
				e.printStackTrace();
			}
			
		
	}
	
}

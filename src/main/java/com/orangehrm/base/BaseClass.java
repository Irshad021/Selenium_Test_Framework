package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.asserts.SoftAssert;

import com.orangehrm.actionDriver.ActionDriver;
import com.orangehrm.utilities.ExtentManager;
import com.orangehrm.utilities.LoggerManager;

public class BaseClass {

	protected static Properties prop;
	//protected static WebDriver driver;
	//private static ActionDriver actionDriver;
	public static final Logger logger = LoggerManager.getLogger(BaseClass.class);
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actionDriver = new ThreadLocal<>();
	protected static ThreadLocal<SoftAssert> softAssert = new ThreadLocal<>();
	
	@BeforeSuite
	public void loadConfig() throws IOException {
		// Load the config file
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		prop.load(fis);
		logger.info("Properties file is loaded");
		
		//Start the Extent Report
		//ExtentManager.getReporter();
	}
	
	@BeforeMethod
	public synchronized void setup() throws IOException
	{
		launchBrowser();
		configureBrowser();
		//Intialize the Actoin Driver
		if(actionDriver.get() == null)
		{
			actionDriver.set(new ActionDriver(driver.get()));
			System.out.println("ActionDriver intance is created and Thread ID: "+Thread.currentThread().getId());
			logger.info("Action Driver Initilize: "+Thread.currentThread().getId());
		}
		logger.info("Browser is configured");
		logger.trace("Too trace the execution");
		logger.error("Show as an error message");
		logger.debug("This is the debug message");
		logger.fatal("This is the fatal message");
		logger.warn("This is the warn message");
	}

	private synchronized void launchBrowser() {
		// Initiallize the webdriver and driver defined in the config.properties
		String browser = prop.getProperty("browser");

		if (browser.equals("chrome")) {
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--headless");
			options.addArguments("--disable-notifications");
			options.addArguments("--disable-features=PasswordLeakDetection");
			driver.set(new ChromeDriver(options));
			ExtentManager.registerDriver(getDriver());
			logger.info("Chrome Driver Intialize");

		} else if (browser.equals("firefox")) {
			FirefoxOptions option = new FirefoxOptions();
			option.addArguments("--headless");
			driver.set(new FirefoxDriver(option));
			ExtentManager.registerDriver(getDriver());
			logger.info("Firefox Driver Intialize");
		} else if (browser.equals("edge")) {
			EdgeOptions option = new EdgeOptions();
			option.addArguments("--headless");
			driver.set(new EdgeDriver(option));
			ExtentManager.registerDriver(getDriver());
			logger.info("Edge Driver Intialize");
		} else {
			throw new IllegalArgumentException("Browser Not supported: " + browser);
		}
	}

	private void configureBrowser() {
		/// Configure Implicate wait
		int implicitWait = Integer.parseInt(prop.getProperty("implicitWait"));
		driver.get().manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

		// Maximize the browser
		driver.get().manage().window().maximize();

		// Navigate to url
		String url = prop.getProperty("url");
		getDriver().get(url);
		logger.info("Open URL");
	}

	@AfterMethod
	public synchronized void teardown() {
		if (driver != null) {
			driver.get().quit();
		}
		driver.remove();
		actionDriver.remove();
		//driver = null;
		//actionDriver = null;
		System.out.println("WebDriver is closed");
		logger.info("Close WebDriver");
		//ExtentManager.endTest();
	}
	
	//Driver getter method
	public static WebDriver getDriver() {
		try {
			if(driver.get()==null)
			{
				System.out.println("WebDriver is not initialize");
				throw new IllegalStateException("WebDrive is not initiallize");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return driver.get();
	}
	
	//Acction Driver getter method
		public static ActionDriver getActionDriver() {
			if(actionDriver.get()==null)
			{
				System.out.println("WebDriver is not initialize");
				throw new IllegalStateException("WebDrive is not initiallize");
			}
			return actionDriver.get();
		}
	
	//Driver setter method
	public void setDriver(WebDriver driver) {
		this.driver.set(driver);
	}
	
	//Use this method instead of Thread.sleep.
	public void staticWait(int seconds) {
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
	}
	
	//Getter method for prop
	public static Properties getProp() {
		return prop;
	}
	
	public SoftAssert getSoftAssert() {
		return softAssert.get();
	}

}

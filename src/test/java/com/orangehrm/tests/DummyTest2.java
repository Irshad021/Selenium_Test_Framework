package com.orangehrm.tests;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyTest2 extends BaseClass{

	@Test
	public void dummyTest()
	{
		String title = getDriver().getTitle();
		//ExtentManager.startTest("Verify the title 2 ");
		assert title.equals("OrangeHRM"): "Test is failed";
		ExtentManager.logStep("Verified the title of the page.");
		System.out.println("The test is pass");
		ExtentManager.logStep("Validation successfully");
	}
	
}

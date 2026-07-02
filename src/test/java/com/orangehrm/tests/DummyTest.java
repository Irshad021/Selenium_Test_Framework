package com.orangehrm.tests;
import org.testng.SkipException;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utilities.ExtentManager;

public class DummyTest extends BaseClass{

	@Test
	public void dummyTest()
	{
		String title = getDriver().getTitle();
		//ExtentManager.startTest("Verify the Title");
		assert title.equals("OrangeHRM"): "Test is failed";
		System.out.println("The test is pass");
		ExtentManager.logSkip("This test is skipped");
		throw new SkipException("Skipping this test");
	}
	
}

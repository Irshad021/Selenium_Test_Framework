package com.orangehrm.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.utilities.APIUtility;
import com.orangehrm.utilities.ExtentManager;

import io.restassured.response.Response;

public class ApiTest {
	
	@Test
	public void verifyGetUserID() {

	//Step1:Define API end point
		String endpoint = "https://jsonplaceholder.typicode.com/users/1";
		ExtentManager.logStep("End Point: "+endpoint);
		
		//Step2: Send GET Request
		ExtentManager.logStep("Sending GET Request");
		Response response = APIUtility.sendGetRequest(endpoint);
		//Step3: Validate the status code
		ExtentManager.logStep("Validating Status code");
		boolean isStatusCodeValid = APIUtility.validateStatusCode(response, 200);
		Assert.assertTrue(isStatusCodeValid, "Status code is not as expected");
		
	}
}

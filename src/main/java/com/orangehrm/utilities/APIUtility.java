package com.orangehrm.utilities;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIUtility {

	//Method to sent the GET Request
	public static Response sendGetRequest(String endpoint)
	{
		return RestAssured.get(endpoint);
	}
	
	//Method to sent the POST Request
	public static Response sendPostRequest(String endpoint, String payload)
	{
		return RestAssured.given().header("content-type", "application/json")
		.body(payload)
		.post();
	}
	
	//Method to validate RESPONSE Code
	public static boolean validateStatusCode(Response response, int statusCode)
	{
		int actualStatusCode = response.getStatusCode();
		return actualStatusCode == statusCode;
	}
	
	//Method to extract value from json
	public static String getJsonValue(Response response, String value)
	{
		return response.jsonPath().getString(	value);
	}
}

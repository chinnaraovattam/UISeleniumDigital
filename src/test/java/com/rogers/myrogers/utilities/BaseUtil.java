package com.rogers.myrogers.utilities;

import org.openqa.selenium.WebDriver;

import com.jayway.restassured.response.Response;

import cucumber.api.Scenario;


public class BaseUtil {

	private WebDriver driver;

	private Scenario scenario;
	
	private Response response;
	
	
	public WebDriver getDriver()
	{
		return driver;
		}
	public void setDriver(WebDriver driver)
	{
		System.out.println("inside setDriver");
		this.driver=driver;
		System.out.println(this.driver+"in base");
	}
	public Scenario getScenario()
	{
		return scenario;
		}
	public void setScenario(Scenario scenario)
	{
		
		this.scenario=scenario;
		//System.out.println(this.scenario+"in base");
	
	}
	
	public Response getResponse()
	{
		System.out.println(response.prettyPrint());
		return response;
		
		}
	public void setResponse(Response response)
	{
		
		this.response=response;
		System.out.println(this.response);
	
	}
	
	
}



	

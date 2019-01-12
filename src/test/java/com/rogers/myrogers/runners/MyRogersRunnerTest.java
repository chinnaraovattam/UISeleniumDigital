package com.rogers.myrogers.runners;
import org.junit.runner.RunWith;
import cucumber.api.CucumberOptions;
import cucumber.api.junit.Cucumber;


@RunWith(Cucumber.class)
	@CucumberOptions(

		features = {"./src/test/resources/features/Validate Account overview Page with solaris account.feature"}
		,glue={"com.rogers.myrogers.stepdefinitions"}
			,plugin = {"html:target/site/cucumber-pretty",
			        "json:target/cucumber.json"}
			        

			)//,tags ={"@SmokeTest"}
	public class MyRogersRunnerTest  
	{
	
} 

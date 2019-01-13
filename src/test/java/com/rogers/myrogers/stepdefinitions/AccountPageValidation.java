package com.rogers.myrogers.stepdefinitions;

import java.util.HashMap;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.By;

import com.jayway.restassured.response.Response;
import com.rogers.myrogers.pageactions.Account_PageAction;
import com.rogers.myrogers.pageactions.BSS_NewWirelessActivationChoosePhone_PageAction;
import com.rogers.myrogers.pageactions.GenericActions;
import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.DataInputReader;
import com.rogers.myrogers.utilities.RequestBodyFormation;
import com.rogers.myrogers.utilities.RestSupport;
import com.rogers.myrogers.wrappers.GenericWrappers;

import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class AccountPageValidation {
	BaseUtil baseUtil;
	//Scenario scenario;
	public static String app="UI";
	Account_PageAction Accountobject=null;
	GenericWrappers genericwrappers=null;
	GenericActions genericactions=null;
	RestSupport Restobject=null;
	RequestBodyFormation Requestobject=null;
	public static String url;
	 public static Response response;   
	HashMap<String,String> Data = new HashMap<String,String>();
	public static Logger logger = Logger.getLogger(AccountPageValidation.class);
	
	public AccountPageValidation(BaseUtil baseUtil)
	{
		this.baseUtil	 = baseUtil;
		//this.scenario=baseUtil.getScenario();
		
		Accountobject= new Account_PageAction(baseUtil.getDriver());
		genericwrappers= new GenericWrappers();
		genericactions=new GenericActions();
		PropertyConfigurator.configure("log4j.properties");
		System.out.println("Inside stepdefinition constructor page object"+Accountobject.toString());
		System.out.println("Inside stepdefinition constructor"+this.baseUtil.toString());
		Restobject= new RestSupport(baseUtil);
		Requestobject=new RequestBodyFormation(baseUtil);
	}
	

	@Given("^open the application and bypass the captcha for the data \"([^\"]*)\" under \"([^\"]*)\"$")
	public void open_the_application_and_bypass_the_captcha_for_the_data_under(String TestData, String SheetName) throws Throwable {
	    Data= DataInputReader.ReadTestData("Solaris_Account", SheetName).get(TestData);
	    Accountobject.loadUrl("Solarisdigital");
		Accountobject.captchabypass(Data.get("BPEmailAddress"),Data.get("BPPassword"));

	}

	@When("^Logging to the solaris account$")
	public void logging_to_the_solaris_account() throws Throwable {
		 // Data= DataInputReader.ReadTestData("Solaris_Account", SheetName).get(TestData);
		  Accountobject.loginrogers(Data.get("RogersUserName"),Data.get("RogersPasswod"));
	}

	@When("^click on required account$")
	public void click_on_required_account() throws Throwable {
		  //Data= DataInputReader.ReadTestData("Solaris_Account", SheetName).get(TestData);
		  Accountobject.selectABan(Data.get("Account"));
	}

	@Then("^Validate the account details$")
	public void validate_the_account_details() throws Throwable {
	    
	}
	@Given("^Insert captured screenshots to word document$")
	public void insert_captured_screenshots_to_word_document() throws Throwable {
		genericwrappers.writeDocument();
		 
		/*String object = "";
		 By element = null; 
		element = By.xpath(object); 
		genericactions.DevicesetUp(element,"MyRogers");*/
	}
	/**
	 * API
	 */
	@Given("^Load \"([^\"]*)\"  url$")
	public void load_url(String ModuleName) throws Throwable {
	    Restobject.baseURL(ModuleName);
	}

	@When("^user posts the  captcha bypass call using endpoint \"([^\"]*)\" for the data \"([^\"]*)\" under \"([^\"]*)\"$")
	public Response user_posts_the_captcha_bypass_call_using_endpoint_for_the_data_under(String ResourceURL, String TestData, String SheetName) throws Throwable {
		Data= DataInputReader.ReadTestData("Solaris_Account", SheetName).get(TestData);
		url= Restobject.EndpointURLwithNoqueryparam(ResourceURL);
		System.out.println("Final URL"+url);
		//String[] columnnames = {Data.get("BPEmailAddress"),Data.get("BPPassword")};
		//String bodyparam = Requestobject.UserRequest(columnnames);		
		response =Restobject.postRequestwithouttoken(url);
		System.out.println("Response is" + response.prettyPrint());
		return response;
		
	}

	@Then("^Validate the response code \"([^\"]*)\" and response \"([^\"]*)\" param as \"([^\"]*)\"$")
	public void validate_the_response_code_and_response_param_as(int ResponseCode, String Keyparam, String KeyValue) throws Throwable {
		Restobject.httpcodeAssertion(response, ResponseCode);
		Restobject.responseValidation(response, Keyparam, KeyValue);
	}

}

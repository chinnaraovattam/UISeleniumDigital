#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.

@tag
Feature: Title of your feature
  I want to use this template for my feature file
@launch  
Scenario: Verify the account details after signin
Given open the application and bypass the captcha for the data "TD_001" under "Solaris_Account"
When  Logging to the solaris account 
And   click on required account
Then  Validate the account details	

#@launch 
Scenario: Mobile_Write the screenshots to Document
Given  Insert captured screenshots to word document	 
#@launch 
Scenario: API_Validate ByPass captcha post call
Given Load "Solarisdigital"  url 
When user posts the  captcha bypass call using endpoint "/user/v1/registration/recaptchaBypass" for the data "TD_001" under "Solaris_Account"
Then Validate the response code "200" and response "status" param as "Success"




	 
	 
	 


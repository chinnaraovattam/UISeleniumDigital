#Author: your.email@your.domain.com
#Keywords Summary :
#Feature: List of scenarios.
#Scenario: Business rule through list of steps with arguments.
#Given: Some precondition step
#When: Some key actions
#Then: To observe outcomes or validation
#And,But: To enumerate more Given,When,Then steps
#Scenario Outline: List of steps for data-driven as an Examples and <placeholder>
#Examples: Container for s table
#Background: List of steps run before each of the scenarios
#""" (Doc Strings)
#| (Data Tables)
#@ (Tags/Labels):To group Scenarios
#<> (placeholder)
#""
## (Comments)
#Sample Feature Definition Template
@tag
Feature: Title of your feature
  I want to use this template for my feature file

#@launch 
Scenario: API_Validate ByPass captcha post call
Given Load "Solarisdigital"  url 
When user posts the  captcha bypass call using endpoint "/user/v1/registration/recaptchaBypass" for the data "TD_001" under "Solaris_Account"
Then Validate the response code "200" and response "status" param as "Success"

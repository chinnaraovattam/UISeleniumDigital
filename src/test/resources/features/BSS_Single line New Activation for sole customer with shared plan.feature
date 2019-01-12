#Author: chinnarao.vattam@rci.rogers.ca

Feature: Single line New Activation for sole customer with shared plan

  @launch
  Scenario: select the device plan
    Given the devices page to choose plan
    When select the desired data plan
    And choose the plan type
    And choose the required paln
    Then click the continue button for the plan creation

  #Scenario: select the customer type
    #Given the customer type selection popup
    #When asks for selecting new or exsting customer
    #Then select the new to Rogers wireless buttion
#
  #Scenario: select the add-ons to the plan
    #Given the add-on page to select add-ons
    #When select the additional plans for prticular line
    #Then click the continue for add the selected add-ons
#
  #Scenario: Review the Order
    #Given the review order page
    #When the order details displayed
    #Then verify the plans selected, plan addon deatils, outline fees, monthly fees
    #And click the continue button on Review Order page
#
  #Scenario: create customer profile
    #Given the create profile for customer
    #When asks for Business type, company name, customer details, billing address, shipping address, language
    #Then enter all the valid customer profile deatils
    #And click the continue button on create profile page
#
  #Scenario: credit eavluation
    #Given the credit eavluation for customer
    #When aks for DOB, ID proof of the customer
    #Then select the Credit card option fisrt
    #And give the credit card details of the customer
    #And select the Driving license as second Id proof
    #And give the driving licence deatils of the customer
    #And check for authentication
    #And sumbit the credit eavluation
#
  #Scenario: Choose a number
    #Given the Choose a number page to choose the avilable mobile number
    #When aks for new number
    #Then click on select a new number
    #And give the city name as Ottawa
    #And click find avialbe number
    #And save the selected number
    #And check for authentication
    #And clcik continue for payment options
#
  #Scenario: select biling cycle and payment option
    #Given the biling and payment to select billing cycle, payment option
    #When aks for billing method and payment option
    #Then select online bill
    #And seelct pre-authorized credit card
    #And click find avialbe number
    #And save the selected number
    #And check for authentication
    #And clcik continue review order
#
  #Scenario: review order
    #Given the order review page
    #When aks for review the order deatils
    #Then verify the order deatils
#
  #Scenario: the order conformation
    #Given the oder conformatio page
    #When aks for conform the order
    #Then clcik the conform order

package com.rogers.myrogers.stepdefinitions;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.rogers.myrogers.pageactions.BSS_NewWirelessActivationChoosePhone_PageAction;
import com.rogers.myrogers.pageactions.DB_UI_Login_PageAction;
import com.rogers.myrogers.pageactions.OM_UI_Login_PageAction;
import com.rogers.myrogers.pagefactory.BSS_NewWirelessActivationChoosePhone_PageObjects;
import com.rogers.myrogers.utilities.BaseUtil;

import cucumber.api.DataTable;
import cucumber.api.PendingException;
import cucumber.api.Scenario;
import cucumber.api.java.en.Given;
import cucumber.api.java.en.Then;
import cucumber.api.java.en.When;

public class BSSSinglelineNewActivationSoleCustomer{
	
	
	BaseUtil baseUtil;
	//Scenario scenario;
	public static String app="UI";
	BSS_NewWirelessActivationChoosePhone_PageAction BSSNewWirelessobject=null;
	public static Logger logger = Logger.getLogger(BSSSinglelineNewActivationSoleCustomer.class);
	
	

	public BSSSinglelineNewActivationSoleCustomer(BaseUtil baseUtil)
	{
		this.baseUtil	 = baseUtil;
		//this.scenario=baseUtil.getScenario();
		
		BSSNewWirelessobject= new BSS_NewWirelessActivationChoosePhone_PageAction(baseUtil.getDriver());		
		PropertyConfigurator.configure("log4j.properties");
		System.out.println("Inside stepdefinition constructor page object"+BSSNewWirelessobject.toString());
		System.out.println("Inside stepdefinition constructor"+this.baseUtil.toString());
	}

	@Given("^the devices page to choose plan$")
	public void the_devices_page_to_choose_plan() throws Throwable {
		BSSNewWirelessobject.loadUrl("DashBoard");
		BSSNewWirelessobject.selectdevice();
	}

	@When("^select the desired data plan$")
	public void select_the_desired_data_plan() throws Throwable {
	    
	}

	@When("^choose the plan type$")
	public void choose_the_plan_type() throws Throwable {
		
 
	}

	@When("^choose the required paln$")
	public void choose_the_required_paln() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click the continue button for the plan creation$")
	public void click_the_continue_button_for_the_plan_creation() throws Throwable {
	    
	}

	@Given("^the customer type selection popup$")
	public void the_customer_type_selection_popup() throws Throwable {
	   
	}

	@When("^asks for selecting new or exsting customer$")
	public void asks_for_selecting_new_or_exsting_customer() throws Throwable {
	    
	}

	@Then("^select the new to Rogers wireless buttion$")
	public void select_the_new_to_Rogers_wireless_buttion() throws Throwable {
	   
	}

	@Given("^the add-on page to select add-ons$")
	public void the_add_on_page_to_select_add_ons() throws Throwable {
	    
	}

	@When("^select the additional plans for prticular line$")
	public void select_the_additional_plans_for_prticular_line() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click the continue for add the selected add-ons$")
	public void click_the_continue_for_add_the_selected_add_ons() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the review order page$")
	public void the_review_order_page() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^the order details displayed$")
	public void the_order_details_displayed() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^verify the plans selected, plan addon deatils, outline fees, monthly fees$")
	public void verify_the_plans_selected_plan_addon_deatils_outline_fees_monthly_fees() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click the continue button on Review Order page$")
	public void click_the_continue_button_on_Review_Order_page() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the create profile for customer$")
	public void the_create_profile_for_customer() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^asks for Business type, company name, customer details, billing address, shipping address, language$")
	public void asks_for_Business_type_company_name_customer_details_billing_address_shipping_address_language() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^enter all the valid customer profile deatils$")
	public void enter_all_the_valid_customer_profile_deatils() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click the continue button on create profile page$")
	public void click_the_continue_button_on_create_profile_page() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the credit eavluation for customer$")
	public void the_credit_eavluation_for_customer() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^aks for DOB, ID proof of the customer$")
	public void aks_for_DOB_ID_proof_of_the_customer() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^select the Credit card option fisrt$")
	public void select_the_Credit_card_option_fisrt() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^give the credit card details of the customer$")
	public void give_the_credit_card_details_of_the_customer() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^select the Driving license as second Id proof$")
	public void select_the_Driving_license_as_second_Id_proof() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^give the driving licence deatils of the customer$")
	public void give_the_driving_licence_deatils_of_the_customer() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^check for authentication$")
	public void check_for_authentication() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^sumbit the credit eavluation$")
	public void sumbit_the_credit_eavluation() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the Choose a number page to choose the avilable mobile number$")
	public void the_Choose_a_number_page_to_choose_the_avilable_mobile_number() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^aks for new number$")
	public void aks_for_new_number() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click on select a new number$")
	public void click_on_select_a_new_number() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^give the city name as Ottawa$")
	public void give_the_city_name_as_Ottawa() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^click find avialbe number$")
	public void click_find_avialbe_number() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^save the selected number$")
	public void save_the_selected_number() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^clcik continue for payment options$")
	public void clcik_continue_for_payment_options() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the biling and payment to select billing cycle, payment option$")
	public void the_biling_and_payment_to_select_billing_cycle_payment_option() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^aks for billing method and payment option$")
	public void aks_for_billing_method_and_payment_option() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^select online bill$")
	public void select_online_bill() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^seelct pre-authorized credit card$")
	public void seelct_pre_authorized_credit_card() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^clcik continue review order$")
	public void clcik_continue_review_order() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the order review page$")
	public void the_order_review_page() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^aks for review the order deatils$")
	public void aks_for_review_the_order_deatils() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^verify the order deatils$")
	public void verify_the_order_deatils() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Given("^the oder conformatio page$")
	public void the_oder_conformatio_page() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@When("^aks for conform the order$")
	public void aks_for_conform_the_order() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}

	@Then("^clcik the conform order$")
	public void clcik_the_conform_order() throws Throwable {
	    // Write code here that turns the phrase above into concrete actions
	    throw new PendingException();
	}	



}

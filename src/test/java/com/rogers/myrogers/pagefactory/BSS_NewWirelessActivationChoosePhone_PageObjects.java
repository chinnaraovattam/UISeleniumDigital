package com.rogers.myrogers.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.rogers.myrogers.wrappers.GenericWrappers;

public class BSS_NewWirelessActivationChoosePhone_PageObjects extends GenericWrappers  {
	
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"deviceSection\"]/device-listing/section[1]/div/div/div/div[2]/div/input")
	public WebElement deviceSearch;
	
	@FindBy(how = How.XPATH, using = ".//span[contains(text(),'iPhone X')]/following::div[@class='col-xs-12 button-style']/a/div")
	public WebElement addToCart;	
	
	@FindBy(how = How.XPATH, using = ".//span[@class='ui-slider-handle ui-state-default ui-corner-all']")
	public WebElement planType;	
	
	@FindBy(how = How.XPATH, using = "//div[3]//div[3]/div[1]//div[4]/button")
	public WebElement plan;
	
	@FindBy(how = How.XPATH, using = "//div[2]//div[2]/div[2]/button")
	public WebElement continueForm;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"ngdialog4\"]/div[2]/div[1]/div[2]//div[2]/div[2]/button")
	public WebElement newToRogersContinue;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"slide-_1_multilinecompatibleaddon\"]//div[2]/div[2]/div")
	public WebElement deviceProtection;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(),\"Unlimited CanadaWide Sent & Received Text, Picture & Video Messages\")]")
	public WebElement planService;
	
	@FindBy(how = How.XPATH, using = "//span[contains(text(),\"Shareable data across devices and team members\")]")
	public WebElement planDataType;
	
	@FindBy(how = How.XPATH, using = "//form/section/div/div/div/button")
	public WebElement reviewOrderContinue;
	
	//Create Profile page
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"business_drop\"]")
	public WebElement businessType;	
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_bname\"]")
	public WebElement companyName;	
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_fname\"]")
	public WebElement firstName;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_lname\"]")
	public WebElement lastName;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_email\"]")
	public WebElement email;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_cemail\"]")
	public WebElement coniormEmail;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_phoneno\"]")
	public WebElement contactNumber;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"prop_gst\"]")
	public WebElement gstAccountNumber;
	
	@FindBy(how = How.XPATH, using = "//div[11]/nac-address/input")
	public WebElement billingAddress;

	@FindBy(how = How.XPATH, using = "//div[13]/div[1]/label/label")
	public WebElement shippingAddress;
	
	@FindBy(how = How.XPATH, using = "//div[14]/div[3]/label/label")
	public WebElement language;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"recaptcha-anchor\"]/div[5]")
	public WebElement captchaCheckBox;
	
	@FindBy(how = How.XPATH, using = "//form/div/div/div/div[3]/div[1]/div")
	public WebElement continueCreateProfile;

	//Credit Evaluation page	
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"dobyear\"]")
	public WebElement dobYear;
		
	@FindBy(how = How.XPATH, using = "//*[@id=\"dobmonth\"]")
	public WebElement dobMonth;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"dobday\"]")
	public WebElement dobDay;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"selectedFirstId\"]")
	public WebElement firstID;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"pan\"]")
	public WebElement cardnumber;
	
	@FindBy(how = How.XPATH, using = "//nac-credit-card//div[5]//div[1]/select")
	public WebElement cardExpirayDateMonth;
		
	@FindBy(how = How.XPATH, using = "//nac-credit-card//div[5]//div[2]/select")
	public WebElement cardExpirayDateYear;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"selectedSecondId\"]")
	public WebElement secondID;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"province\"]")
	public WebElement province;	
	 	
	@FindBy(how = How.XPATH, using = "//*[@id=\"dlMonth\"]")
	public WebElement licenseExpiryMonth;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"dlExpiryDate\"]")
	public WebElement licenseExpiryDate;
		
	@FindBy(how = How.XPATH, using = "//*[@id=\"dlYear\"]")
	public WebElement licenseExpiryYear;
	
	@FindBy(how = How.XPATH, using = "//*[@id=\"dlCardNumber\"]")
	public WebElement licenseNumber;
	
	@FindBy(how = How.XPATH, using = "//form/div[4]/div[4]/div[1]/input")
	public WebElement authCheckbox;		
	
	@FindBy(how = How.XPATH, using = "//form/div[5]/div/div[1]/div")
	public WebElement creditEvalutionContinue;		
	
	//Choose a Number
	
	//Payment
	
	//Review Order
	
	//Confirmation

	
}

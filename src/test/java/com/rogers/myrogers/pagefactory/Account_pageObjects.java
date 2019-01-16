package com.rogers.myrogers.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

//import com.rogers.myrogers.pageactions.GenericActions;
import com.rogers.myrogers.wrappers.GenericWrappers;

public class Account_pageObjects extends GenericWrappers {
	

	@FindBy(how = How.NAME, using = "emailaddress")
	public WebElement bpEmailAddress;
	
	@FindBy(how = How.NAME, using = "password")
	public WebElement bpPassword;	
	
	@FindBy(how = How.ID, using = "getkeyButton")
	public WebElement getKey;	
	
	@FindBy(how = How.XPATH, using = "//ul[@id='nav-main']")
	public WebElement accountOverview;
	
	@FindBy(how = How.XPATH, using = "//a[@class='signin-interceptor sign-in-button-el']")
	public WebElement signinMyRogers;
	
	@FindBy(how = How.XPATH, using = "//iframe[contains(@src,'/web/totes/easylogin/signin/en/')]")
	public WebElement signinFrame;
	
	@FindBy(how = How.XPATH, using = "//input[@id='username']")
	public WebElement signinMyRogersUserName;
	
	@FindBy(how = How.XPATH, using = "//input[@type='password']")
	public WebElement  signinMyRogersPasswod;
	
	@FindBy(how = How.XPATH, using = ".//button[@class='primary-button state-btn']")
	public WebElement signinMyRogersLogon;
	
	@FindBy(how = How.XPATH, using = "//button[contains(text(),'Skip')]")
	public WebElement  skip;
	
	@FindBy(how = How.XPATH, using = ".//*[@class='ute-secondLevelNav-header']")
	public WebElement usageAndServices;
	
	@FindBy(how = How.XPATH, using = "//span[@class='signedin']/a/span")
	public WebElement  welcomeText;
	
/*	@FindBy(how = How.XPATH, using = ".//*[@class='ute-secondLevelNav-header']")
	public WebElement usageAndServices;*/
	
	public String Ban =".//*[@class='account-number-txt']/span[contains(text(),'data')]";
}

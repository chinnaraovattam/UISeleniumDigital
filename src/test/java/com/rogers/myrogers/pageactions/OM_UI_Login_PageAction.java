package com.rogers.myrogers.pageactions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
//import javax.servlet.http.Cookie;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;

import com.rogers.myrogers.pagefactory.OM_UI_Login_PageObjects;
import com.rogers.myrogers.stepdefinitions.Hooks;
import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.LoadConfig;

import cucumber.api.Scenario;

public class OM_UI_Login_PageAction extends OM_UI_Login_PageObjects {
	
	BaseUtil baseUtil;
	WebDriver driver=null;
	Scenario scenario;
	String url=Hooks.UIBaseUrl;
	String 	newurl="https://ustymcypressm03v.asg.com/AsgOMService/content";
	Set<org.openqa.selenium.Cookie> cookiesInstance1=new HashSet<Cookie>();

	
	 public static Logger logger = Logger.getLogger(OM_UI_Login_PageAction.class);
		public OM_UI_Login_PageAction(WebDriver driver)
		{
			System.out.println("inside jobpanel page action"+driver);
			this.driver=driver;
			PageFactory.initElements(driver,this);
			PropertyConfigurator.configure("log4j.properties");
		}
		
		
		public OM_UI_Login_PageAction loadUrl(String ModuleName){	
			String url = null;
			try
		{
			 url =LoadConfig.getUIUrl(ModuleName);
			 System.out.println("UI Url is" + url);
				driver.get(url);
		}
		catch(Exception e)
		{
			logger.info("url "+url+"is not loaded successfully"+e.getMessage());
			Assert.fail("url "+url+"is not loaded successfully");
			
		}
			return this;
			}	
		
	
	public OM_UI_Login_PageAction enterUserNameInLoginPage(String userName)
	{	
		
		try
	{
			enterElement(driver, userNameFieldInLoginPage, userName);		
			System.out.println("Value is entered in user name field");
			fluentWaitValueAppear(driver,userNameFieldInLoginPage,userName);
			fluentWaitElementDisappear(driver,userNameReqdTextInLoginPage);
			//System.out.println("DBUrl"+DBUrl);
			logger.info("User Name "+userName+" is entered in the User Name field in login page");
	}
	catch(Exception e)
	{
		logger.info("User Name "+userName+" is not entered in the User Name field in login page"+e.getMessage());
		Assert.fail("User Name "+userName+" is not entered in the User Name field in login page");
	}
		return this;
		}
	public OM_UI_Login_PageAction enterPasswordInLoginPage(String password)
	{	
		try
	{
			enterElement(driver, passwordFieldInLoginPage,password);		
			System.out.println("Value is entered in password field");
			fluentWaitElementDisappear(driver,passwordReqdTextInLoginPage);
			logger.info("Password "+password+" is entered in the Password field in login page");
	}
	catch(Exception e)
	{
		logger.info("Password "+password+" is not entered in the Password field in login page"+e.getMessage());
		Assert.fail("Password "+password+" is not entered in the Password field in login page");
	}
		return this;
		}
		
	
	public OM_UI_Login_PageAction clickOnLoginButton()
	{		
		try
	{
			clickElement(driver,loginButtonInLoginPage);	
		//	fluentWaitElementAppear(driver,errorInLoginPage);
		//	fluentWaitElementDisappear(driver,errorInLoginPage);
			fluentWaitElementDisappear(driver,loginHeaderInLoginPage);
			System.out.println("Login button is clicked");
			
			logger.info("Login button is clicked properly");
	}
	catch(Exception e)
	{
		logger.info("Login button is not clicked properly"+e.getMessage());
		Assert.fail("Login buttton is not clicked properly");
	}
		return this;
		}
	public OM_UI_Login_PageAction enterUserNameInSSOPage(String userName)
	{	
	try
	{
			enterElement(driver, userNameFieldInSSOPage, userName);		
			System.out.println("Value is entered in user name field");
			fluentWaitValueAppear(driver,userNameFieldInSSOPage,userName);
			logger.info("User Name "+userName+" is entered in the User Name field in SSO page");
	}
	catch(Exception e)
	{
		logger.info("User Name "+userName+" is not entered in the User Name field in SSO page"+e.getMessage());
		Assert.fail("User Name "+userName+" is not entered in the User Name field in SSO page");
	}
		return this;
		}
	public OM_UI_Login_PageAction enterPasswordInSSOPage(String password)
	{	
	try
	{
			enterElement(driver,passwordFieldInSSOPage,password);	
			fluentWaitValueDisappear(driver,passwordFieldInSSOPage,"");
			System.out.println("Value is entered in password field");
			logger.info("Password is entered in the Password field in SSO page");
	}
	catch(Exception e)
	{
		logger.info("Password is not entered in the Password field in SSO page"+e.getMessage());
		Assert.fail("Password is not entered in the Password field in SSO page");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction clickOnLoginButtonInSSOPage()
	{		
		try
	{
			clickElement(driver,loginButtonInSSOPage);	
			fluentWaitElementAppear(driver,rejectButtonInSSO);
			
			System.out.println("Login button is clicked in SSO page");
			
			logger.info("Login button is clicked properly in SSO page");
	}
	catch(Exception e)
	{
		logger.info("Login button is not clicked properly in SSO page"+e.getMessage());
		Assert.fail("Login buttton is not clicked properly in SSO page");
	}
		return this;
		}
	
	
	public OM_UI_Login_PageAction clickOnAcceptButtonInSSOPage()
	{		
		try
	{
			scrollInToView(driver,acceptButtonInSSO);
			clickElement(driver,acceptButtonInSSO);	
			System.out.println("Accpet button is clicked in SSO page");
			
			logger.info("Accept button is clicked properly in SSO page");
	}
	catch(Exception e)
	{
		logger.info("Accept button is not clicked properly in SSO page"+e.getMessage());
		Assert.fail("Accept buttton is not clicked properly in SSO page");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction clickOnLoginSSOButton()
	{		
		try
	{
			clickElement(driver,loginSSOButtonInLoginPage);	
			fluentWaitElementAppear(driver,identityProviderHeader);
			System.out.println("Login button is clicked");
			logger.info("Login SSO button is clicked properly");
	}
	catch(Exception e)
	{
		logger.info("Login SSO button is not clicked properly"+e.getMessage());
		Assert.fail("Login SSO buttton is not clicked properly");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction clickOnSignOutButton()
	{		
		try
	{       
			refreshBrowser(driver);
			clickElement(driver,signOutLink);	
			fluentWaitElementAppear(driver,loginButtonInLoginPageForList);
			System.out.println("Sign out link is clicked");
			logger.info("Sign Out link is clicked properly");
	}
	catch(Exception e)
	{
		logger.info("Sign Out link is not clicked properly"+e.getMessage());
		Assert.fail("Sign Out link is not clicked properly");
	}
		return this;
		}
	
	
	public OM_UI_Login_PageAction verifyDisplayOfLoginPage()
	{		
		try
	{      System.out.println("verify display of login page");  	
			fluentWaitElementAppear(driver,loginButtonInLoginPageForList);
			String currentURL=driver.getCurrentUrl();
			if(!(currentURL.equalsIgnoreCase(url)))
			{
				logger.info("Login page is not displayed");
				Assert.fail("Login page is not displayed");
			}
			
			logger.info("Login page is displayed properly");
	}
	catch(Exception e)
	{
		logger.info("There is an issue in verifying whether login page is displayed or not"+e.getMessage());
		Assert.fail("There is an issue in verifying whether login page is displayed or not");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction clickOnReloadButton()
	{		
		try
	{      driver.navigate().refresh();
			checkPageIsReady(driver);
	//sleep(driver,2000);
			logger.info("Page is reloaded");
	}
	catch(Exception e)
	{
		logger.info("Page is not reloaded"+e.getMessage());
		Assert.fail("Page is not reloaded");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction verifyDisplayOfErrorMessage()
	{		
		try
	{      
			fluentWaitElementAppear(driver,errorMessageInLoginPage);
			logger.info("Error message is displayed");
			
	}
	catch(Exception e)
	{
		logger.info("Error message is  not displayed"+e.getMessage());
		Assert.fail("Error message is  not displayed");
	}
		return this;
		}
	
	
	public OM_UI_Login_PageAction enterTargetUrl(String targetURL)
	{		
		try
	{       
			driver.get(targetURL);
			logger.info(targetURL +" - url is entered");
	}
	catch(Exception e)
	{
		logger.info(targetURL +" - url is not entered"+e.getMessage());
		Assert.fail(targetURL +" - url is not entered");
	}
		return this;
		}

	public OM_UI_Login_PageAction clickOnBackButton()
	{		
		try
	{       
			cookiesInstance1 = driver.manage().getCookies();
			System.out.println("Coockies = "+cookiesInstance1);
			driver.navigate().back();
			checkPageIsReady(driver);
			logger.info("Back button of browser is clicked");
	}
	catch(Exception e)
	{
		logger.info("Back button of browser is not clicked"+e.getMessage());
		Assert.fail("Back button of browser is not clicked");
	}
		return this;
		}
	
	public OM_UI_Login_PageAction clickOnCloseButton()
	{		
		try
	{       
			cookiesInstance1 = driver.manage().getCookies();
			System.out.println("Coockies = "+cookiesInstance1);
			System.out.println("driver instance in close"+driver);
			driver.close();			
			logger.info("Close button of browser is clicked");
	}
	catch(Exception e)
	{
		logger.info("Close button of browser is not clicked"+e.getMessage());
		Assert.fail("Close button of browser is not clicked");
	}
		return this;
	}
	
	public OM_UI_Login_PageAction reopenBrowserAndEnterOMURL()
	{		
		try
	{      System.out.println("driver instance"+driver+"cap"+Hooks.cap);
	        driver=new ChromeDriver(Hooks.cap);
			driver.get(newurl);
			 for(Cookie cookie : cookiesInstance1)
			 {
			  driver.manage().addCookie(cookie);
			  System.out.println("cookie"+cookie);
			 }
			 driver.manage().window().maximize();
			 driver.get(newurl);
			 Set<Cookie> cookiesInstance2 = driver.manage().getCookies();
			 System.out.println("Coockies 2 = "+cookiesInstance2);

			 // notice that session of previous web driver instanse is achieved
			 Assert.assertEquals(cookiesInstance1, cookiesInstance2);
			logger.info("Browser is reopened and OM url -"+url+" is entered");
	}
	catch(Exception e)
	{
		logger.info("There is an issue in entering OM URL on browser"+e.getMessage());
		Assert.fail("There is an issue in entering OM URL on browser");
	}
		return this;
		}

	public OM_UI_Login_PageAction verifyEncryptionOfPassword() {
		try
		{  
			System.out.println("password get attribute"+passwordFieldInLoginPage.getAttribute("type"));
				if(!(passwordFieldInLoginPage.getAttribute("type").equalsIgnoreCase("password")))
				{
					logger.info("Password field is not encrypted");
					Assert.fail("Password field is not encrypted");
					
				}
				logger.info("Password field is encrypted");
		}
		catch(Exception e)
		{
			logger.info("There is an issue in verifying whether password field is encrypted or not"+e.getMessage());
			Assert.fail("There is an issue in verifying whether password field is encrypted or not");
		}
			return this;
	}


	public OM_UI_Login_PageAction verifyDisplayOfHomePage() {
		try
		{
			fluentWaitElementDisappear(driver, loginButtonInLoginPageForList);
			logger.info("Home Page is displayed");
		}
		catch(Exception e)
		{
			logger.info("Home page is not displayed"+e.getMessage());
			Assert.fail("Home page is not displayed");
			
		}
		return this;
	}


	public OM_UI_Login_PageAction verifyDisplayOfUserNameOnTopCorner(String userName) {
		
		try
		{
			System.out.println("username"+userName);
			By userNamePath=By.xpath(usernamePath.replace("userName",userName));
			System.out.println("username path"+usernamePath);
			clickOnReloadButton();
			if(!(verifyDisplayOfElement(driver,driver.findElement(userNamePath)).equalsIgnoreCase("true")))
					{
				logger.info("User Name - "+userName+" is not displayed on top corner");
				Assert.fail("User Name - "+userName+" is not displayed on top corner");
				
					};
			logger.info("User Name - "+userName+" is displayed on top corner");
		}
		catch(Exception e)
		{
			logger.info("There is an issue in verifying whether username is displayed on top or not"+e.getMessage());
			Assert.fail("There is an issue in verifying whether username is displayed on top or not");
		}
		return this;
	}


	public OM_UI_Login_PageAction verifyUserIsNotLoggedOut(String userName) {
		try
		{
			sleep(driver,2000);
			By userNamePath=By.xpath(usernamePath.replace("userName",userName));
			if(!(verifyDisplayOfElement(driver,driver.findElement(userNamePath)).equalsIgnoreCase("true")))
					{
				logger.info("User - "+userName+" is logged out");
				Assert.fail("User - "+userName+" is logged out");
				
					};
			logger.info("User - "+userName+" is not logged out");
		}
		catch(Exception e)
		{
			logger.info("There is an issue in verifying whether user is logged out or not"+e.getMessage());
			Assert.fail("There is an issue in verifying verifying whether user is logged out or not");
		}
		return this;
		
	}


	public OM_UI_Login_PageAction openURLInNewTab() {
		try
		{
		openNewTab(driver);
		driver.get(url);
		logger.info("URL - "+url+" is opened in new tab");
		}
		catch(Exception e)
		{
			logger.info("URL - "+url+" is not opened in new tab"+e.getMessage());
			Assert.fail("URL - "+url+" is not opened in new tab");
		}
		return this;
	}
	
}
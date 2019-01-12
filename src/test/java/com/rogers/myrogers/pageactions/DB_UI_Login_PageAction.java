package com.rogers.myrogers.pageactions;

import com.rogers.myrogers.pagefactory.DB_UI_Login_PageObjects;
import com.rogers.myrogers.utilities.LoadConfig;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class DB_UI_Login_PageAction extends DB_UI_Login_PageObjects {

	WebDriver driver=null;

	public static Logger logger = Logger.getLogger(DB_UI_Login_PageAction.class);
	public DB_UI_Login_PageAction(WebDriver driver)
	{
		System.out.println("inside jobpanel page action"+driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		PropertyConfigurator.configure("log4j.properties");
	}


	public DB_UI_Login_PageAction loadUrl(String ModuleName){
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


	public DB_UI_Login_PageAction enterUserNameInLoginPage(String userName)
	{

		try
		{
			enterElement(driver, userNameFieldInDBLoginPage, userName);
			System.out.println("Value is entered in user name field");
			fluentWaitValueAppear(driver,userNameFieldInDBLoginPage,userName);
			fluentWaitElementDisappear(driver,userNameReqdTextInDBLoginPage);
			logger.info("User Name "+userName+" is entered in the User Name field in login page");
		}
		catch(Exception e)
		{
			logger.info("User Name "+userName+" is not entered in the User Name field in login page"+e.getMessage());
			Assert.fail("User Name "+userName+" is not entered in the User Name field in login page");
		}
		return this;
	}
	public DB_UI_Login_PageAction enterPasswordInLoginPage(String password)
	{
		try
		{
			enterElement(driver, passwordFieldInDBLoginPage,password);
			System.out.println("Value is entered in password field");
			fluentWaitElementDisappear(driver,passwordReqdTextInDBLoginPage);
			logger.info("Password "+password+" is entered in the Password field in login page");
		}
		catch(Exception e)
		{
			logger.info("Password "+password+" is not entered in the Password field in login page"+e.getMessage());
			Assert.fail("Password "+password+" is not entered in the Password field in login page");
		}
		return this;
	}


	public DB_UI_Login_PageAction clickOnLoginButton()
	{
		try
		{
			clickElement(driver,loginButtonInDBLoginPage);
			fluentWaitElementDisappear(driver,loginHeaderInDBLoginPage);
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

	public DB_UI_Login_PageAction clickOnSignOutButton()
	{
		try
		{
			refreshBrowser(driver);
			clickElement(driver,signOutLink);
			fluentWaitElementAppear(driver,loginButtonInDBLoginPageForList);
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
}
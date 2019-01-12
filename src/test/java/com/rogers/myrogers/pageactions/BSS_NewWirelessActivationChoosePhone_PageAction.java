package com.rogers.myrogers.pageactions;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.rogers.myrogers.pagefactory.BSS_NewWirelessActivationChoosePhone_PageObjects;
import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.LoadConfig;

public class BSS_NewWirelessActivationChoosePhone_PageAction extends BSS_NewWirelessActivationChoosePhone_PageObjects {
	
	BaseUtil baseUtil;
	WebDriver driver=null;
	

	public static Logger logger = Logger.getLogger(BSS_NewWirelessActivationChoosePhone_PageAction.class);
	public BSS_NewWirelessActivationChoosePhone_PageAction(WebDriver driver)
	{
		System.out.println("inside  action"+driver);
		this.driver=driver;
		PageFactory.initElements(driver,this);
		PropertyConfigurator.configure("log4j.properties");
	}


	public void loadUrl(String ModuleName){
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
	
	}
	
	public void selectdevice() throws InterruptedException {
		System.out.println("entered under device section");
		
		Thread.sleep(4000);
		driver.manage().window().maximize();
		clickElement(driver,addToCart);
		slidebar(driver);
		//clickElement(driver,addToCart);
		
		}


}

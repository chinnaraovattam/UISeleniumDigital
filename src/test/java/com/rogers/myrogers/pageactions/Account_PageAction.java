package com.rogers.myrogers.pageactions;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.rogers.myrogers.pagefactory.Account_pageObjects;
import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.LoadConfig;

//import code_gen_engine.KeywordsCoreFunctions;

public class Account_PageAction extends Account_pageObjects {
	
	BaseUtil baseUtil;
    WebDriver driver=null;
    XWPFDocument docx;
	

	public static Logger logger = Logger.getLogger(Account_PageAction.class);
	
	public Account_PageAction(WebDriver driver)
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
			captureScreenShot(driver);
			
		}
		catch(Exception e)
		{
			logger.info("url "+url+"is not loaded successfully"+e.getMessage());
			Assert.fail("url "+url+"is not loaded successfully");

		}
	
	}
	
	public void captchabypass(String BPEmailAddress,String BPPassword) throws Exception {
		System.out.println("entered under device section");
		
		Thread.sleep(4000);
		driver.manage().window().maximize();
		 enterElement(driver,bpEmailAddress,BPEmailAddress);
		 enterElement(driver,bpPassword,BPPassword);
		//slidebar(driver);
		clickElement(driver,getKey);
		captureScreenShot(driver);
		
		
		
		}

	public void  loginrogers(String RUserName,String RPassword) throws Exception
	{
		clickElement(driver,signinMyRogers)	;
	  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	  driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src,'/web/totes/easylogin/signin/en/')]")));
	  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	  captureScreenShot(driver);
      enterElement(driver,signinMyRogersUserName,RUserName);
	  enterElement(driver,signinMyRogersPasswod,RPassword);
	  clickElement(driver,signinMyRogersLogon);
	  driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
	 // waituntil(By.xpath("//button[contains(text(),'Skip')]"),"60");
	  driver.findElement(By.xpath("//button[contains(text(),'Skip')]")).click();
	  driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
	}
	
	
	public void  selectABan(String account) throws Exception
	{
		    
		    By datapath = By.xpath(Ban.replace("data", account));
		    System.out.println("final xpath"+datapath);
		   driver.findElement(datapath).click();
		   captureScreenShot(driver);
			
		   
		  		
		}
	
}

package com.rogers.myrogers.pageactions;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Map.Entry;

import java.util.*;


import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.jayway.restassured.config.ConnectionConfig.CloseIdleConnectionConfig;
import com.rogers.myrogers.pagefactory.OM_UI_Administration_PageObjects;
import com.rogers.myrogers.stepdefinitions.Hooks;
import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.DBQueries;
import com.rogers.myrogers.utilities.DataInputReader;
import com.rogers.myrogers.utilities.DatabaseConnectivity;
import com.rogers.myrogers.utilities.jobStatus;

import cucumber.api.Scenario;

public class OM_UI_Administration_PageAction extends OM_UI_Administration_PageObjects {
	
	BaseUtil baseUtil;
	WebDriver driver=null;
	Scenario scenario=null;
	String filepath;
	String strBackendURLName;
	String deviceName;
	static List<String> dbColumns=new ArrayList<String>();
	static List<String> allDevicesBackendsListInDB=new ArrayList<String>();
	static List<String> allBackendListfromDB=new ArrayList<String>();
	static List<String> lsbackendListUI=new ArrayList<String>();
	String backendName;
	WebElement device=null;
	WebElement rule=null;
	List<WebElement> rootElements=new ArrayList<WebElement>();
	HashMap<String, String> ExcelData = new HashMap<String, String>();
	public static Logger logger = Logger.getLogger(OM_UI_Administration_PageAction.class);
	
		public OM_UI_Administration_PageAction(WebDriver driver,Scenario scenario)
		{
			System.out.println("inside administration page action"+driver);
			this.driver=driver;
			this.scenario=scenario;
			PageFactory.initElements(driver,this);
			PropertyConfigurator.configure("log4j.properties");
		
		}
		
	public OM_UI_Administration_PageAction clickOnAdministrationView()
	{		
		try
	{
			clickElementUsingJavaScript(driver,administrationView);			
			System.out.println("Administration View is clicked");
			
		explicitWaitVisibleForElement(driver,backendsLabel);
			//System.out.println("DBUrl"+DBUrl);
			logger.info("Administration View is clicked properly");
	}
	catch(Exception e)
	{
		e.printStackTrace();
		logger.info("Administration is not clicked properly"+e.getMessage());
		Assert.fail("Administration is not clicked properly");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction verifyDisplayOfFourSubTabsInAdministrationView()
	{		
		try
	{
		explicitWaitVisibleForElement(driver,permissionsLabel);
		explicitWaitVisibleForElement(driver,rulesLabel);
		explicitWaitVisibleForElement(driver,backendsLabel);
		logger.info("Three sub tabs in Administration view are getting displayed");
	}
	catch(Exception e)
	{
		e.printStackTrace();
		logger.info("Three sub tabs in Administration view are not getting displayed"+e.getMessage());
		Assert.fail("Three sub tabs in Administration view are not getting displayed");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfAdministrationTab()
	{		
		try
	{
			if(administrationViewForList.size()!=0)
			{
				logger.info("Administration tab is displayed for non admin user");
				Assert.fail("Administration tab is displayed for non admin user");
			}
			logger.info("Administration tab is not displayed for non admin user");
	}
	catch(Exception e)
	{
		logger.info("There is an issue in verifying the display of Administration tab"+e.getMessage());
		Assert.fail("There is an issue in verifying the display of Administration tab");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyDisplayOfAdministrationTab()
	{		
		try
	{
			explicitWaitVisibleForElement(driver,administrationView);
			logger.info("Administration tab is displayed for admin user");
	}
	catch(Exception e)
	{
		logger.info("Administration tab is not displayed for admin user"+e.getMessage());
		Assert.fail("Administration tab is not displayed for admin user");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction clickOnRulesTab()
	{		
		try
	{
			clickElement(driver,rulesLabel);			
			System.out.println("Rules tab is clicked");
			checkPageIsReady(driver);
			fluentWaitElementAppear(driver, rulesHeaderInRulesScreen);
			sleep(driver,2000);
			logger.info("Rules tab is clicked properly");
	}
	catch(Exception e)
	{
		logger.info("Rules tab is not clicked properly"+e.getMessage());
		Assert.fail("Rules tab is not clicked properly");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyDisplayOfDevicePane()
	{		
		try
	{
			sleep(driver,2000);
			fluentWaitElementAppear(driver,devicesLabelInDevicesPanel);	
			logger.info("Devices pane is displayed");
	}
	catch(Exception e)
	{
		logger.info("Devices Pane is not displayed"+e.getMessage());
		Assert.fail("Devices Pane is not displayed");
	}
		return this;
		}
	
	public static List<String> getAllDevicesWithBackendDetailsFromDB() throws SQLException
	{
		allDevicesBackendsListInDB.clear();
		dbColumns.add("device_name");
		dbColumns.add("backend_name");
		try
		{
//		String expectedQuery = DBQueries.valueOf("deviceNames").getconstants(); 
//		System.out.println("expected Query"+expectedQuery);
	   	DatabaseConnectivity.openDBConnection("OMService");
	   	String expectedQuery =DatabaseConnectivity.gettingQuery("alldevices_backends");
	   	allDevicesBackendsListInDB= DatabaseConnectivity.retrievingListofStringValuesfromDB(expectedQuery,dbColumns);
	   	System.out.println("devices in DB"+allDevicesBackendsListInDB);
	    DatabaseConnectivity.closeDBConnection();
	    dbColumns.clear();
	    logger.info("Device details are fetched from DB");
		}
		catch(Exception e)
		{
			logger.info("There is an issue in fetching device details from DB"+e.getMessage());
			Assert.fail("There is an issue in fetching device details from DB");
		}
		return allDevicesBackendsListInDB;
		
	}
	
	public void splitdeviceBackendName(String deviceBackendName)
	{
		deviceName=deviceBackendName.split("\\|")[0];
		backendName=deviceBackendName.split("\\|")[1];
		System.out.println(deviceName+"devicename");	
		System.out.println(backendName+"backendname");	
	}

	
	public OM_UI_Administration_PageAction verifyDisplayOfAllAvailableDevicesInDevicesPane()
	{	int deviceFlag=0;	
		try
	{
	
	int devicesInDBCount=getAllDevicesWithBackendDetailsFromDB().size();
	System.out.println("devices size"+devicesInDBCount);
	if(getAllDevicesWithBackendDetailsFromDB().size()!=driver.findElements(By.xpath("//div[@class='dev-name']/a/span")).size())
	{
		logger.info("Devices which are not in DB are also getting displayed");
	}
	for(int i=0;i<devicesInDBCount;i++)
	{
	//This xpath will show all devices which are available for moving.Please keep it
	scrollInToView(driver,devicesInRulesPage.get(i));
	explicitWaitClickableForElement(driver,devicesInRulesPage.get(i));
	//System.out.println("devices names in UI"+devicesInRulesPage.get(i).getText());
	clickElement(driver,devicesInRulesPage.get(i));
	for(String deviceBackendName:allDevicesBackendsListInDB)
	{
		System.out.println("device backend name"+deviceBackendName);
		splitdeviceBackendName(deviceBackendName);;
		System.out.println(deviceName+"devicename");
		System.out.println(backendName+"backendname");
		fluentWaitElementAppear(driver, deviceDetailsPaneInRulesPage);
		if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
				{
			deviceFlag=1;
			logger.info("Device with name"+deviceName+" combined with backend "+backendName+"is found in DB");
			System.out.println("device"+"//div[@class='device-name']/span[text()='"+device+"']/following::div[@class='device-backend']/span[contains(text(),'+backendName+')]");
			break;
				}
		}
	if(deviceFlag!=1)
	{
		logger.info("There is a mismatch between devices in DB and devices in UI");
		Assert.fail("There is a mismatch between devices in DB and devices in UI");
	}
	clickOnCloseButtonInDeviceDetailsPane();;
	fluentWaitElementDisappear(driver, deviceDetailsPaneInRulesPage);
	}
	System.out.println("size in UI"+driver.findElements(By.xpath("//div[@class='dev-name']/a/span")).size());
	
		logger.info("All Devices are displayed");
	}
	catch(Exception e)
	{
		logger.info("All Devices are not displayed"+e.getMessage());
		Assert.fail("All Devices are not displayed");
	}
		return this;
	}

	
	public OM_UI_Administration_PageAction clickOnARuleNameInRulesPage(String ruleName)
	{		
		try
	{
			Thread.sleep(2000);
			System.out.println("hello inside rulename in rules page");
			scrollInToView(driver,rule=driver.findElement(By.xpath("//div[@class='rule-title']/div[@class='group-label']/span[text()='"+ruleName+"']")));
			clickElement(driver,rule);			
			System.out.println("rule is clicked");
			fluentWaitElementAppear(driver,driver.findElements(By.xpath("//div[@class='selected-color']/div[@class='rule-title']/div[@class='group-label']/span[text()='"+ruleName+"']")));
			logger.info("Newly added rule is clicked and it is highlighted");
	
	}
	catch(Exception e)
	{
		logger.info("Newly added rule is not clicked properly"+e.getMessage());
		Assert.fail("Newly added rule is not clicked properly");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyARuleIsDeselectedInRulesPage(String ruleName)
	{		
		try
	{
			Thread.sleep(2000);
			System.out.println("hello inside rulename in rules page");
			scrollInToView(driver,driver.findElement(By.xpath("//div[@class='rule-title']/div[@class='group-label']/span[text()='"+ruleName+"']")));
			fluentWaitElementDisappear(driver,driver.findElements(By.xpath("//div[@class='selected-color']/div[@class='rule-title']/div[@class='group-label']/span[text()='"+ruleName+"']")));
			logger.info("Previously selected rule- "+ruleName+ " is now not highlighted");
	}
	catch(Exception e)
	{
		logger.info("Previously selected rule- "+ruleName+ " is now highlighted"+e.getMessage());
		Assert.fail("Previously selected rule- "+ruleName+ " is now highlighted");
	}
		return this;
		}


	public OM_UI_Administration_PageAction clickOnNotAssociatedButtonInRulesPage()
	{		
		try
	{
			clickElement(driver,notAssociatedButtonInRulesPage);			
			System.out.println("Not Associated button is clicked");
			fluentWaitElementAppear(driver,notAssociatedButtonSelectedInRulesPage);
			logger.info("Not Associated button is clicked");
	}
	catch(Exception e)
	{
		logger.info("Not associated button is not clicked"+e.getMessage());
		Assert.fail("Not associated button is not clicked");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnRefreshButtonInDevicesPaneInRulesPage()
	{		
		try
	{
			clickElement(driver,refreshButtonInDevicesPaneInRulesPage);			
			System.out.println("Refresh button is clicked");
			
			logger.info("Refresh button on devices pane is clicked");
	}
	catch(Exception e)
	{
		logger.info("Refresh button on devices pane is not clicked"+e.getMessage());
		Assert.fail("Refresh button on devices pane is not clicked");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction verifyDisplayOfMappedDevicesAfterHighlightingARule(List<String> devices_BackendNames,String ruleName)	{		
		try
	{
			//since deviceFlag is used in other methods of the same scenario, it is initialized to zero again.
			int deviceFlag=0;
			System.out.println("devices_backends"+devices_BackendNames+"after highlighting a rule");
			By devices=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span");
			if(driver.findElements(devices).size()!=devices_BackendNames.size())
			{
				logger.info("There is a mismatch between the number of devices marked for mapping and the one actually mapped");
				Assert.fail("There is a mismatch between the number of devices marked for mapping and the one actually mapped");
				
			}
			for(String device_BackendName:devices_BackendNames)
			{
			deviceFlag=0;
			System.out.println("device_backend"+device_BackendName);	
			splitdeviceBackendName(device_BackendName);
			By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");	
			int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
			System.out.println("no of printers with given name"+noOfPrintersWithGivenName);
			for(int i=0;i<noOfPrintersWithGivenName;i++)
			{
			System.out.println("count"+i);
			scrollInToView(driver,driver.findElements(devicePath).get(i));
			device=driver.findElements(devicePath).get(i);
			System.out.println(device.getText()+"name of the device");
            clickOnADeviceInDevicesPane(device);
			if((driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1))
			{
				System.out.println("inside if ");
				deviceFlag=1;
				clickOnCloseButtonInDeviceDetailsPane();
				logger.info("Device Backend combination -"+device_BackendName+" is displayed in the devices pane");
				break;
			}
		clickOnCloseButtonInDeviceDetailsPane();
			}
			if(deviceFlag!=1)
			{
				logger.info("Some of the Device Backend combinations -"+devices_BackendNames+" are not displayed in the devices pane");
				Assert.fail("Some of the Device Backend combinations -"+devices_BackendNames+" are not displayed in the devices pane");
			}
			
			
			}
			logger.info("Device Backend combination -"+devices_BackendNames+" are mapped to rule- "+ruleName);
	}
	catch(Exception e)
	{
		logger.info("There is an issue in getting devices which are mapped to rule- "+ruleName+e.getMessage());
		Assert.fail("There is an issue in getting devices which are mapped to rule- "+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfMappedDevicesOnClickingNotAssociatedButton(List<String> devices_Backends,String ruleName)	{		
		try
	{
			int devicesCount=0;
			for(String device_Backend:devices_Backends)
			{
			splitdeviceBackendName(device_Backend);
			By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");
			devicesCount=driver.findElements(devicePath).size();
			System.out.println("devicesCount "+devicesCount);
			if(devicesCount!=0)
			{
				for(int i=0;i<devicesCount;i++)
				{
				device=driver.findElements(devicePath).get(i);
				clickOnADeviceInDevicesPane(device);
				System.out.println("devices xpath in non display"+"//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]");
				System.out.println("devices count in non display "+driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size());
				if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
				{
					
					logger.info("Device Backend combination -"+device_Backend+" is displayed in the devices pane");
					Assert.fail("Device Backend combination -"+device_Backend+" is displayed in the devices pane");
				}
				clickOnCloseButtonInDeviceDetailsPane();
				System.out.println("count -"+i);
			}
				}
			else
			{
				logger.info("Device and Backend combination- "+device_Backend+"is not displayed after clicking Not Associated button for the rule- "+ruleName);
				}
			}
				
			logger.info("Device and Backend combinations- "+devices_Backends+" are not displayed after clicking Not Associated button for the rule- "+ruleName);
	}
	catch(Exception e)
	{
		logger.info("There is an issue in getting Device and Backend combinations- "+devices_Backends+" for the rule- "+ruleName+e.getMessage());
		Assert.fail("There is an issue in getting Device and Backend combinations- "+devices_Backends+" for the rule- "+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfRuleNameOnDeviceDetailsPane(String deviceName,String ruleName)	{		
		try
	{
			int devicesCount=0;
			this.deviceName=deviceName;
			By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");
			By ruleElement=By.xpath("//div[@class='rule']//span[text()='"+ruleName+"']");
			devicesCount=driver.findElements(devicePath).size();
			for(int i=0;i<devicesCount;i++)
				{
				device=driver.findElements(devicePath).get(i);
				clickOnADeviceInDevicesPane(device);
				
				if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
				{
						
					if(driver.findElements(ruleElement).size()!=0)
					{
					Assert.fail("Rule name -"+ruleName+"is displayed in the Device Details pane of device backend combination -"+deviceName+"|"+backendName);
					logger.info("Rule name -"+ruleName+"is displayed in the Device Details pane of device backend combination -"+deviceName+"|"+backendName);
				
					}}
				clickOnCloseButtonInDeviceDetailsPane();;
			}
			logger.info("Rule name -"+ruleName+"is not displayed in the Device Details pane of device backend combination -"+deviceName+"|"+backendName);
	}
	catch(Exception e)
	{
		logger.info("There is an issue in getting rules mapped to Device and Backend combinations- "+deviceName+"|"+backendName+e.getMessage());
		Assert.fail("There is an issue in getting rules mapped to Device and Backend combinations- "+deviceName+"|"+backendName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnCloseButtonInDeviceDetailsPane()
	{
		
		try
		{
			clickElement(driver,closeButtonInDeviceDetailsPane);
			fluentWaitElementDisappear(driver,deviceDetailsLabel);
			logger.info("Device Details Pane is closed");
		}
		
		catch(Exception e)
		{
			logger.info("Device Details Pane is not closed"+e.getMessage());
			Assert.fail("Device Details Pane is not closed");
			
		}
		return this;
	
	}
	
	public OM_UI_Administration_PageAction clickOnADeviceInDevicesPane(WebElement device)
	{
		
		try
		{
			System.out.println("device's name"+device.getText());
			
			//assign webelement over here .Don't assign it in scroll in to view.It wont work.Stale element reference exception happens.
			moveToTargetElement(driver,device);
			sleep(driver,2000);
			scrollAndClickElementUsingJavaScript(driver,device);
			fluentWaitElementAppear(driver,deviceDetailsLabel);
			System.out.println("element appeared"+"//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']");
			fluentWaitElementAppear(driver,driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']")));
			
			logger.info("Device "+device.getText()+" is clicked in the Devices Pane");
		}
		
		catch(Exception e)
		{
			logger.info("Device "+device.getText()+" is not clicked in the Devices Pane"+e.getMessage());
			Assert.fail("Device "+device.getText()+" is not clicked in the Devices Pane");
			
		}
		return this;
		
		
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfUnMappedDeviceAfterClickingNotAssociatedButton(List<String> mappedDevices_Backends,String ruleName)	
	{		
		List<String> unMappedDevices_Backends=new ArrayList<String>();
		int deviceFlag=0;
		try
	{
			unMappedDevices_Backends.addAll(getAllDevicesWithBackendDetailsFromDB());
			unMappedDevices_Backends.removeAll(mappedDevices_Backends);
			for(String unMappedDevice_Backend:unMappedDevices_Backends)
			{
				deviceFlag=0;
				splitdeviceBackendName(unMappedDevice_Backend);
				By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");	
				int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
				for(int i=0;i<noOfPrintersWithGivenName;i++)
				{
					device=driver.findElements(devicePath).get(i);
					moveToTargetElement(driver,device);
					clickOnADeviceInDevicesPane(device);	
				if((driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1))
				{
					deviceFlag=1;
					clickOnCloseButtonInDeviceDetailsPane();
					logger.info("Device Backend combination -"+unMappedDevice_Backend+" is displayed in the devices pane");
					break;
				}
				clickOnCloseButtonInDeviceDetailsPane();
				}
				if(deviceFlag!=1)
				{
					logger.info("Some of the Device Backend combinations -"+unMappedDevices_Backends+" are not displayed in the devices pane");
					Assert.fail("Some of the Device Backend combinations -"+unMappedDevices_Backends+" are not displayed in the devices pane");
				}
				}
				logger.info("Device Backend combination -"+unMappedDevices_Backends+" are mapped to rule- "+ruleName);
		}
		catch(Exception e)
		{
			logger.info("There is an issue in getting devices which are unmapped to rule- "+ruleName+e.getMessage());
			Assert.fail("There is an issue in getting devices which are unmapped to rule- "+ruleName);
		}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction clickOnDeviceName(String deviceName,String backendName)	
	{		
	try
	{
		int deviceFlag=0;
		fluentWaitElementAppear(driver, devicesInRulesPage);
		By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");
		System.out.println("device Path"+devicePath+driver.findElements(devicePath).size()+"size");
		int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
		for(int i=0;i<noOfPrintersWithGivenName;i++)
		{
		System.out.println("count"+i+"element"+devicePath+"path"+driver.findElements(devicePath).get(i));
		device=driver.findElements(devicePath).get(i);
        clickOnADeviceInDevicesPane(device);
		if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
		{
		deviceFlag=1;
		logger.info("Device -"+deviceName+"with backend -"+backendName+"is displayed in the devices pane");
	    System.out.println(driver.findElements(devicePath).size()+"webelements size ending"+devicePath+"i"+i);
		break;
		}
		clickOnCloseButtonInDeviceDetailsPane();
		}
		if(deviceFlag!=1)
			{
				logger.info("Device -"+deviceName+"with backend -"+backendName+"is not displayed in the devices pane");
				Assert.fail("Device -"+deviceName+"with backend -"+backendName+"is not displayed in the devices pane");
			}
	}
	
	catch(Exception e)
	{
		logger.info("Device -"+deviceName+"with backend -"+backendName+"is not clicked in the devices pane"+e.getMessage());
		Assert.fail("Device -"+deviceName+"with backend -"+backendName+"is not clicked in the devices pane");
	}
		
	return this;
	}
	
	public OM_UI_Administration_PageAction verifyHeadersDisplayedOnDeviceDetailsPane(String device)	
	{		
	try
	{
			By devicePath=By.xpath("//div[@class='device-name']/span[text()='"+device+"']");	
			scrollInToView(driver,driver.findElement(devicePath));
			fluentWaitElementAppear(driver,deviceDetailsLabel);
			fluentWaitElementAppear(driver,detailsLabelInDeviceDetailsPane);
			fluentWaitElementAppear(driver,rulesLabelInDeviceDetailsPane);
			scrollInToView(driver,otherLabelInDeviceDetailsPane);
			fluentWaitElementAppear(driver,closeButtonInDeviceDetailsPaneForList);
			System.out.println("last step in headers");
			logger.info("All headers are displayed correctly in Device Details Pane in Rules page");
		}
	catch(Exception e)
	{
		logger.info("All headers are not displayed correctly in Device Details Pane in Rules page"+e.getMessage());
		Assert.fail("All headers are not displayed correctly in Device Details Pane in Rules page");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyDisplayOfRuleDetailsOnDeviceDetailsPane(String deviceName,String backendName,String ruleName,HashMap<String,String> elements)
			{	
	
	try
	{		sleep(driver,2000);
	System.out.println("updated entry set"+elements.entrySet());
		for (Map.Entry<String,String> entry : elements.entrySet()) 
	{
			By ruleElement=By.xpath("//span[text()='"+ruleName+"']/ancestor::div[@class='group-label']/following-sibling::table[@class='detail-table']/tbody/tr/td[@class='left-col'][contains(text(),'"+entry.getKey()+"')]/following-sibling::td[@class='right-col']/span[text()='"+entry.getValue()+"']");
			
			System.out.println("//span[text()='"+ruleName+"']/ancestor::div[@class='group-label']/following-sibling::table[@class='detail-table']/tbody/tr/td[@class='left-col'][contains(text(),'"+entry.getKey()+"')]/following-sibling::td[@class='right-col']/span[text()='"+entry.getValue()+"']");
			scrollInToView(driver,driver.findElement(ruleElement));
			logger.info("Rule Details of newly added elements - "+elements.entrySet()+" are displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName);
			
	}
		}
	catch(Exception e)
	{
		logger.info("Rule Details of  elements - "+elements.entrySet()+" are not displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName+e.getMessage());
		Assert.fail("Rule Details of elements - "+elements.entrySet()+" are not displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName);
		}
		return this;
		}
	
public OM_UI_Administration_PageAction verifyNonDisplayOfRuleNameOnDeviceDetailsPane(String deviceName,String backendName,String ruleName)
{	
try
{		

	By ruleNamePath=By.xpath(ruleNameInDeviceDetailsPane.replace("ruleName",ruleName));
	
	System.out.println(driver.findElements(ruleNamePath).size()+"rule name path"+ruleNamePath+"rule name");
	if(driver.findElements(ruleNamePath).size()!=0)
	{
		logger.info("Rule name - "+ ruleName+ " is displayed in the device details pane of device - "+deviceName+"mapped to backend - "+backendName);
		Assert.fail("Rule name - "+ ruleName+ " is displayed in the device details pane of device - "+deviceName+"mapped to backend - "+backendName);
	}
	logger.info("Rule name - "+ ruleName+ " is not displayed in the device details pane of device - "+deviceName+"mapped to backend - "+backendName);
}
catch(Exception e)
{
logger.info("Not able to verify whether rule - "+ruleName+"is mapped to device - "+deviceName+"of backend - "+backendName+e.getMessage());
Assert.fail("Not able to verify whether rule - "+ruleName+"is mapped to device - "+deviceName+"of backend - "+backendName);
}
return this;
}
	
public OM_UI_Administration_PageAction verifyNonDisplayOfRuleDetailsOnDeviceDetailsPane(String deviceName,String backendName,String ruleName,HashMap<String,String> elements)
{	
try
{		sleep(driver,2000);
System.out.println("removed elements entry set"+elements.entrySet());
for (Map.Entry<String,String> entry : elements.entrySet()) 
{
	By ruleElement=By.xpath("//span[text()='"+ruleName+"']/ancestor::div[@class='group-label']/following-sibling::table[@class='detail-table']/tbody/tr/td[@class='left-col'][contains(text(),'"+entry.getKey()+"')]/following-sibling::td[@class='right-col']/span[text()='"+entry.getValue()+"']");
	
	System.out.println("//span[text()='"+ruleName+"']/ancestor::div[@class='group-label']/following-sibling::table[@class='detail-table']/tbody/tr/td[@class='left-col'][contains(text(),'"+entry.getKey()+"')]/following-sibling::td[@class='right-col']/span[text()='"+entry.getValue()+"']");
	if(!(driver.findElements(ruleElement).size()==0))
	{
	logger.info("Rule Details of removed elements - "+elements.entrySet()+" are displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName);
	Assert.fail("Rule Details of removed elements - "+elements.entrySet()+" are displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName);
	}
	logger.info("Rule Details of removed elements - "+elements.entrySet()+" are not displayed on device details pane of device - "+deviceName+"mapped to backend - "+backendName);
}

}
catch(Exception e)
{
	logger.info("There is an issue in verifying whether the elements - "+elements.entrySet()+" are displayed in the device details pane of device - "+deviceName+" with backend -"+backendName + "or not"+e.getMessage());
	Assert.fail("There is an issue in verifying whether the elements - "+elements.entrySet()+" are displayed in the device details pane of device - "+deviceName+" with backend -"+backendName + "or not");
}
return this;
}
		
	public OM_UI_Administration_PageAction mapDevicesToKeyElementOfARuleNameInRulesPage(String ruleName,String keyName,String valueOfRootElement,List<String> devices_Backends)
	{
		try
		{	 int deviceFlag=0;
			By rootElement=By.xpath("//div/app-asg-app-rules-treenode//div[contains(@name,'"+ruleName+"|"+keyName+":"+valueOfRootElement+"')]");
			scrollInToView(driver,driver.findElement(rootElement));
			for(String device_Backend:devices_Backends)
			{
			deviceFlag=0;
			splitdeviceBackendName(device_Backend);
			By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");
			int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
		System.out.println(noOfPrintersWithGivenName+"size"+"deviceName in mapping"+deviceName+"backendName in mapping"+backendName);
			for(int i=0;i<noOfPrintersWithGivenName;i++)
			{
				scrollInToView(driver,driver.findElements(devicePath).get(i));
				device=driver.findElements(devicePath).get(i);
				System.out.println(device.getText()+"name of the device");
            clickOnADeviceInDevicesPane(device);
			if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
			{
			deviceFlag=1;
			dragAndDropUsingLocatableAdd(driver, device,driver.findElement(rootElement));
			clickOnCloseButtonInDeviceDetailsPane();
			//If it is not working means please put sleep.
			logger.info("Device with name -"+deviceName+" and mapped to backend "+backendName+" are mapped to the rule-"+ruleName);
		    System.out.println(driver.findElements(devicePath).size()+"webelements size ending"+devicePath+"i"+i);
		    break;
		   	}
			clickOnCloseButtonInDeviceDetailsPane();
			}
			if(deviceFlag!=1)
				{
					logger.info("Some of the Device Backend combinations -"+devices_Backends+" are not displayed in the devices pane");
					Assert.fail("Some of the Device Backend combinations -"+devices_Backends+" are not displayed in the devices pane");
				}
		
				}
			}
		
		catch(Exception e)
		{
			logger.info("Devices and Backends -"+devices_Backends+" are not mapped to the rule-"+ruleName+e.getMessage());
			Assert.fail("Devices and Backends -"+devices_Backends+" are not mapped to the rule-"+ruleName);
		}
			
		return this;
		}
	
	public OM_UI_Administration_PageAction mapDevicesToChildElementOfAKeyElementOfARuleNameInRulesPage(String ruleName,Map<String,String> elements,String deviceName,String backendName)
	{
		try
		{	int deviceFlag=0;
		    this.deviceName=deviceName;
		    String partialPathOfElement="//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName;
		    String delimiter ="|";
		    String xpathAppended ="";
		    for(Entry<String, String> entry : elements.entrySet()) {
		        String key = entry.getKey();
		        String value = entry.getValue();
		        System.out.println(key + " " + value);
		        xpathAppended=xpathAppended+delimiter+key+":"+ value;	
		      }
		    By targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");	
		    System.out.println("Target xpath"+targetElement);
			scrollInToView(driver,driver.findElement(targetElement));
			deviceFlag=0;
			By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");
			int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
			for(int i=0;i<noOfPrintersWithGivenName;i++)
			{
			device=driver.findElements(devicePath).get(i);
            clickOnADeviceInDevicesPane(device);
			if(driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1)
			{
			deviceFlag=1;
			dragAndDropUsingLocatableAdd(driver, device,driver.findElement(targetElement));
			clickOnCloseButtonInDeviceDetailsPane();
			logger.info("Device with name -"+deviceName+" and mapped to backend "+backendName+" is mapped to the rule-"+ruleName);
		    System.out.println(driver.findElements(devicePath).size()+"webelements size ending"+devicePath+"i"+i);
			break;
			}
			clickOnCloseButtonInDeviceDetailsPane();
			}
			if(deviceFlag!=1)
				{
					logger.info("Device -"+deviceName+"with backend -"+backendName+"is not displayed in the devices pane");
					Assert.fail("Device -"+deviceName+"with backend -"+backendName+"is not displayed in the devices pane");
				}
			
			}
		catch(Exception e)
		{
			logger.info("Device -"+deviceName+"with backend -"+backendName+"is not mapped to the rule-"+ruleName+e.getMessage());
			Assert.fail("Device -"+deviceName+"with backend -"+backendName+"is not mapped to the rule-"+ruleName);
		}
			
		return this;
		}
	
	public OM_UI_Administration_PageAction mapDeviceToARuleNameInRulesPage(String ruleName,String deviceName,String backendName)
	{
	try
	{
		int deviceFlag=0;
		this.deviceName=deviceName;
		System.out.println("inside mapping method"+deviceName+"backendName"+backendName);
		By ruleElement=By.xpath("//div[@class='group-label']/span[text()='"+ruleName+"']");
		scrollInToView(driver,driver.findElement(ruleElement));
		By devicePath=By.xpath("//button/span[contains(text(),'Not associated')]/following::div[@class='dev-component element-for-moving']//a/span[text()='"+deviceName+"']");	
		int noOfPrintersWithGivenName=driver.findElements(devicePath).size();
		for(int i=0;i<noOfPrintersWithGivenName;i++)
		{
			device=driver.findElements(devicePath).get(i);
			clickOnADeviceInDevicesPane(device);	
		if((driver.findElements(By.xpath("//div[@class='device-name']/span[text()='"+deviceName+"']/following::div[@class='device-backend']/span[contains(text(),'"+backendName+"')]")).size()==1))
		{
			deviceFlag=1;
			dragAndDropUsingLocatableAdd(driver,driver.findElement(devicePath),driver.findElement(ruleElement));
			clickOnCloseButtonInDeviceDetailsPane();
			logger.info("Device back end combination- "+deviceName+"|"+backendName+ "is dragged to the rule Name"+ruleName);
			break;
		}
		clickOnCloseButtonInDeviceDetailsPane();
		}
		if(deviceFlag!=1)
		{
			logger.info("Device back end combination- "+deviceName+"|"+backendName+ " is not there in the rules page");
			Assert.fail("Device back end combination- "+deviceName+"|"+backendName+ " is not there in the rules page");
		}
		}
	
	catch(Exception e)
	{
		logger.info("Device backend combination- "+deviceName+"|"+backendName+"  is not mapped to the rule name-"+ruleName+e.getMessage());
		Assert.fail("Device backend combination- "+deviceName+"|"+backendName+" is not mapped to the rule-"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnCreateNewRuleButton()
	{		
		try
	{
			sleep(driver,2000);
			clickElement(driver,createNewRuleButton);			
			System.out.println("Create New Rules button is clicked");
			fluentWaitElementAppear(driver,ruleEditorLabel);
			logger.info("Create New Rule button is clicked");
	}
	catch(Exception e)
	{
		logger.info("Create New Rule button is not clicked properly"+e.getMessage());
		Assert.fail("Create New Rule button is not clicked properly");
	}
		return this;
		}
	public OM_UI_Administration_PageAction verifyDisplayOfCreateNewRuleButton()
	{		
		try
	{
			sleep(driver,2000);
			if(createNewRuleButton.isDisplayed()==true)
				{	
				logger.info("Create New Rule button is displayed");
				}			
			else
			{
			logger.info("Create New Rule button is not displayed");
			Assert.fail("Create New Rule button is not displayed");
			}
	}
	catch(Exception e)
	{
		logger.info("There is an issue in verifying the display of Create New Rule button"+e.getMessage());
		Assert.fail("There is an issue in verifying the display of Create New Rule button");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction enterRuleNameOnRuleEditorPage(String ruleName)
	{	
		try
	{
			enterElement(driver, ruleNameFieldInRuleEditorScreen,ruleName);		
			System.out.println("Value is entered in rule name field");
			fluentWaitValueAppear(driver,ruleNameFieldInRuleEditorScreen,ruleName);
			logger.info("Rule Name "+ruleName+" is entered in the Rule Name field in Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Rule Name "+ruleName+" is not entered in the Rule Name field in Rule Editor page"+e.getMessage());
		Assert.fail("Rule Name "+ruleName+" is not entered in the Rule Name field in Rule Editor page");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction verifyRuleNameOnRuleEditorPageInEditMode(String ruleName)
	{	
		try
	{
			System.out.println("rule name is displayed with old value");
			fluentWaitValueAppear(driver,ruleNameFieldInRuleEditorScreen,ruleName);
			clearInputField(driver,ruleNameFieldInRuleEditorScreen);
			logger.info("Rule Name "+ruleName+" is displayed in the Rule Name field in Rule Editor page in edit mode");
	}
	catch(Exception e)
	{
		logger.info("Rule Name "+ruleName+"is not displayed in the Rule Name field in Rule Editor page in edit mode"+e.getMessage());
		Assert.fail("Rule Name "+ruleName+"is not displayed in the Rule Name field in Rule Editor page in edit mode");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction deleteRuleNameOnRuleEditorPageInEditMode(String ruleName)
	{	
		try
	{
			System.out.println("rule name is displayed with old value");
			fluentWaitValueAppear(driver,ruleNameFieldInRuleEditorScreen,ruleName);
			deleteValueInInputField(driver,ruleNameFieldInRuleEditorScreen);
			clickElement(driver,ruleEditorLabel.get(0));
			logger.info("Rule Name "+ruleName+" is deleted on edit mode");
	}
	catch(Exception e)
	{
		logger.info("Rule Name "+ruleName+"is not deleted on edit mode"+e.getMessage());
		Assert.fail("Rule Name "+ruleName+"is not deleted on edit mode");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyKeyNamesOnRuleEditorPageInEditMode(List<String> keys)
	{	
		try
	{	
			System.out.println("key values are verified"+keys);
			System.out.println("count of key fields in edit mode"+keyFieldsInEditMode.size());
			if(!(keyFieldsInEditMode.size()==keys.size()))
			{
			logger.info("All key fields are not displayed in edit mode");
			Assert.fail("All key fields are not displayed in edit mode");
			}
			
			for(int i=0;i<keys.size();i++)
			{
				fluentWaitValueAppear(driver,keyFieldsInEditMode.get(i),keys.get(i));
				//for clear input field no error message will be generated. This will be used in normal data flow
				clearInputField(driver,keyFieldsInEditMode.get(i));
				System.out.println("inside for loop");
			}
			logger.info("Key Names fields are verified for previous values and for edit mode the existing values are deleted");
	}
	catch(Exception e)
	{
		logger.info("Key Names fields are not displayed with previous values"+e.getMessage());
		Assert.fail("Key Names fields are not displayed with previous values");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction deleteKeyNamesOnRuleEditorPageInEditModeandVerifyingDisplayOfErrorMessage(List<String> keys,String errorMessage)
	{	
		try
	{	
			System.out.println("key values are verified"+keys+"keys size"+keys.size());
			System.out.println("count of key fields in edit mode"+keyFieldsInEditMode.size());
			if(!(keyFieldsInEditMode.size()==keys.size()))
			{
			logger.info("All key fields are not displayed in edit mode");
			Assert.fail("All key fields are not displayed in edit mode");
			}
			
			for(int i=0;i<keys.size();i++)
			{
				//here delete is used for making the error message to come.
				clickOnEditIconOfARuleNameInRuleEditorPage();
				fluentWaitValueAppear(driver,keyFieldsInEditMode.get(i),keys.get(i));
				deleteValueInInputField(driver,keyFieldsInEditMode.get(i));
				verifyDisplayOfErrorMessageOnLeavingKeyFieldBlank(errorMessage);
				clickOnCancelImageOnRuleEditorPageForRuleAndKeys();
			}
			logger.info("Key names are deleted and display of error messages is verified for each field after making it blank");
	}
	catch(Exception e)
	{
		logger.info("Not able to delete values in key name field"+e.getMessage());
		Assert.fail("Not able to delete values in key name field");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction enterInValidKeyNamesAndRuleNameOnRuleEditorPageandVerifyingDisplayOfErrorMessage(List<String> keys,String errorMessage)
	{	
		try
	{	
			System.out.println("key values are verified"+keys+"keys size"+keys.size());
			System.out.println("count of key fields in edit mode"+keyFieldsInEditMode.size());
			if(!(keyFieldsInEditMode.size()==keys.size()))
			{
			logger.info("All key fields are not displayed in edit mode");
			Assert.fail("All key fields are not displayed in edit mode");
			}
	//Here +1 indicates rule name field
			for(int i=0;i<keys.size()+1;i++)
			{
				clickOnEditIconOfARuleNameInRuleEditorPage();
				enterElement(driver,inputFieldsInRuleEditorPage.get(i),"@&#*#(#");
				if(i==0)
				{
					System.out.println("count"+i);
					verifyDisplayOfErrorMessageOnEnteringInvalidValuesInRuleAndValueFields(errorMessage);
				}
				else
				{
				verifyDisplayOfErrorMessageOnEnteringInvalidValuesInKeyField(errorMessage);
				}
				clickOnCancelImageOnRuleEditorPageForRuleAndKeys();
			}
			logger.info("Entered special characters in key names and rule name field and verified the display of error messages for each field");
	}
	catch(Exception e)
	{
		logger.info("Not able to enter special characters in key name fields"+e.getMessage());
		Assert.fail("Not able to enter special characters in key name fields");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction enterInValidKeyValuesOnRuleEditorPageInEditModeandVerifyingDisplayOfErrorMessage(String keyName,List<String> values,String errorMessage)
	{	
		try
	{	
			System.out.println("values of root elements are verified"+values+"values size"+values.size());
			System.out.println("count of key fields in edit mode"+keyFieldsInEditMode.size());
			for(String value:values)
			{
			clickOnEditIconOfRootElementOnRuleEditorPage(keyName, value);
			enterValueOnRuleEditorPage("#@#@#@##");
			verifyDisplayOfErrorMessageOnEnteringInvalidValuesInRuleAndValueFields(errorMessage);
			clickOnCancelImageOnRuleEditorPageForElements(keyName, value);
			logger.info("Verification of error message on entering invalid value for root element with key name - "+keyName+ " and value - "+value+" is verified.");
			}
			logger.info("Verification of error messages on entering invalid values for root elements with key name - "+keyName+ " and values - "+values+" are verified.");
			
	}
	catch(Exception e)
	{
		logger.info("There is an issue in verifying error messages on entering invalid values for root elements with key name - "+keyName+ " and values - "+values+"  "+e.getMessage());
		Assert.fail("There is an issue in verifying error messages on entering invalid values for root elements with key name - "+keyName+ " and values - "+values);
	}
		return this;
		}
	
	

	public OM_UI_Administration_PageAction clickOnApplyImageOnRuleEditorPageForARule()
	{	
		try
	{
			clickElementUsingJavaScript(driver,applyIconInRuleEditorScreen);		
			System.out.println("applyIconInRuleEditorScreen");			
			logger.info("Apply icon is clicked on Rule Editor page after creating rule name");
	}
	catch(Exception e)
	{
		logger.info("Apply icon is not clicked properly on Rule Editor page after creating rule name"+e.getMessage());
		Assert.fail("Apply icon is not clicked properly on Rule Editor page after creating rule name");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnApplyImageOnRuleEditorPageForElements(String keyName,String value)
	{	
		try
	{
			scrollAndClickElement(driver,applyIconInRuleEditorScreen);		
			System.out.println("applyIconInRuleEditorScreen");
			System.out.println("ApplyImage"+"//div[@class='dev-name']/span[@class='key'][contains(text(),'"+keyName+"')]/following-sibling::span[@class='value'][text()='"+value+"']");
			fluentWaitElementAppear(driver,driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+keyName+"')]/following-sibling::span[@class='value'][text()='"+value+"']")));
			logger.info("Apply icon is clicked on Rule Editor page after creating elements");
	}
	catch(Exception e)
	{
		logger.info("Apply icon is not clicked properly on Rule Editor page after creating elements"+e.getMessage());
		Assert.fail("Apply icon is not clicked properly on Rule Editor page after creating elements");
	}
		return this;
		}
	
	
	public OM_UI_Administration_PageAction clickOnCancelImageOnRuleEditorPageForElements(String keyName,String value)
	{	
		try
	{
			clickElement(driver,cancelIconInRuleEditorScreen);		
			System.out.println("cancelIconInRuleEditorScreen");
			System.out.println("CancelImage"+"//div[@class='dev-name']/span[@class='key'][contains(text(),'"+keyName+"')]/following-sibling::span[@class='value'][text()='"+value+"']");
			fluentWaitElementAppear(driver,driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+keyName+"')]/following-sibling::span[@class='value'][text()='"+value+"']")));
			logger.info("Cancel icon is clicked on Rule Editor page after creating elements");
	}
	catch(Exception e)
	{
		logger.info("Cancel icon is not clicked properly on Rule Editor page after creating elements"+e.getMessage());
		Assert.fail("Cancel icon is not clicked properly on Rule Editor page after creating elements");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnCancelImageOnRuleEditorPageForRuleAndKeys()
	{	
		try
	{
			clickElement(driver,cancelIconInRuleEditorScreen);		
			System.out.println("cancelIconInRuleEditorScreen");
			fluentWaitElementDisappear(driver,cancelIconInRuleEditorScreenForList);
			logger.info("Cancel icon is clicked on Rule Editor page after viewing rule name and key names in edit mode");
	}
	catch(Exception e)
	{
		logger.info("Cancel icon is not clicked properly on Rule Editor page after viewing rule name and key names in edit mode"+e.getMessage());
		Assert.fail("Cancel icon is not clicked properly on Rule Editor page after viewing rule name and key names in edit mode ");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnAddIconOnRuleEditorPage()
	{	
		try
	{
			scrollAndClickElement(driver,addIconInRuleEditorScreen);		
			System.out.println("addIconInRuleEditorScreen");
			explicitWaitVisibleForElement(driver,enterValueFieldInRuleEditorScreen);
			logger.info("Add icon is clicked on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Add icon is not clicked properly on Rule Editor page"+e.getMessage());
		Assert.fail("Add icon is not clicked properly on Rule Editor page");
	}
		return this;
		}

	public OM_UI_Administration_PageAction verifyDisplayOfNewRootElementOnRuleEditorPage(String keyName)
	{	
		try
	{
			fluentWaitElementAppear(driver, newRootElementInRuleEditorScreen);
			fluentWaitTextAppear(driver,newRootElementInRuleEditorScreen.get(newRootElementInRuleEditorScreen.size()-1), keyName);
			logger.info("New root element is created on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("New root element is not created on Rule Editor page"+e.getMessage());
		Assert.fail("New root element is not created on Rule Editor page");
	}
		return this;
		}

	public OM_UI_Administration_PageAction enterKeyNameOnRuleEditorPage(String keyName)
	{	
		try
	{      //This is for clubbing scenarios of user story -1220
			
			enterElement(driver,enterKeyNameFieldInRuleEditorScreen,keyName);		
			System.out.println("key Name is entered");
			fluentWaitValueAppear(driver,enterKeyNameFieldInRuleEditorScreen, keyName);
			logger.info("Key name is entered on Rule Editor page");
	}		
	catch(Exception e)
	{
		logger.info("Key name is not entered properly on Rule Editor page"+e.getMessage());
		Assert.fail("Key name is not entered properly on Rule Editor page");

	}
		return this;
		}


	public OM_UI_Administration_PageAction enterValueOnRuleEditorPage(String value)
	{	
		try
	{
			//valuesOfRootElements.add(value);
			System.out.println("entered value on rule editor page"+value);
			enterElement(driver,enterValueFieldInRuleEditorScreen,value);	
			clickElement(driver,ruleEditorLabel.get(0));
			System.out.println("Value is entered");
			logger.info("Value is entered on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Value is not entered properly on Rule Editor page"+e.getMessage());
		Assert.fail("Value is not entered properly on Rule Editor page");
	}
		return this;
		}

	public OM_UI_Administration_PageAction clickOnAddIconOfRootElementOnRuleEditorPage(String rootKey,String value)
	{	
		try
	{
			//sleep(driver,2000);
			int noOfRootElements=driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::span/md-icon[text()='add_box']")).size();
			System.out.println("root elements"+ noOfRootElements);
			System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::span/md-icon[text()='add_box']");
			By addIcon=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::span/md-icon[text()='add_box']");
			System.out.println("going to click add icon in root element");
			scrollAndClickElement(driver,driver.findElement(addIcon));		
			System.out.println("addIconInRootElementOnRuleEditorScreen");
			fluentWaitElementAppear(driver,new ArrayList<WebElement>(Arrays.asList(enterValueFieldInRuleEditorScreen)));
			logger.info("Add icon in root element is clicked on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Add icon in root element is not clicked properly on Rule Editor page"+e.getMessage());
		Assert.fail("Add icon in root element is not clicked properly on Rule Editor page");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnDeleteIconOfRootElementOnRuleEditorPage(String rootKey,String value)
	{	
		try
	{
			int noOfRootElements=driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='delete']")).size();
			System.out.println("root elements"+ noOfRootElements);
			System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='delete']");
			By deleteIcon=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='delete']");
			System.out.println("going to click delete icon in root element");
			clickElement(driver,driver.findElement(deleteIcon));		
			System.out.println("deleteIconInRootElementOnRuleEditorScreen");
			fluentWaitElementDisappear(driver,driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']")));
			logger.info("Delete icon in root element is clicked on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Delete icon in root element is not clicked properly on Rule Editor page"+e.getMessage());
		Assert.fail("Delete icon in root element is not clicked properly on Rule Editor page");
	}
		return this;
		}
	

	public OM_UI_Administration_PageAction clickOnEditIconOfRootElementOnRuleEditorPage(String rootKey,String value)
	{	
		try
	{       
			int noOfRootElements=driver.findElements(By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='mode_edit']")).size();
			System.out.println("root elements"+ noOfRootElements);
			System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='mode_edit']");
			By editIcon=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]/following::span[text()='"+value+"']/following::button/span[@class='mat-button-wrapper']/md-icon[text()='mode_edit']");
			System.out.println("going to click delete icon in root element");
			clickElement(driver,driver.findElement(editIcon));		
			System.out.println("editIconInRootElementOnRuleEditorScreen");
			explicitWaitVisibleForElement(driver,enterValueFieldInRuleEditorScreen);
			logger.info("Edit icon of element with value"+value+" is clicked on Rule Editor page");
		
	}
	catch(Exception e)
	{
		logger.info("Edit icon of element with value"+value+" is not clicked on Rule Editor page"+e.getMessage());
		Assert.fail("Edit icon of element with value"+value+" is not clicked on Rule Editor page");
	}
		return this;
		}
	
	
	
	public OM_UI_Administration_PageAction verifyDisplayOfNewChildElementOnRuleEditorPage(String childKey,String rootKey,String rootValue)
	{	
		try
	{
		//Here the xpath is finding the ancestor of the new child element thereby confirming the new child element is the child of given parent element
			System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[@class='dev-component']/div/div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]");
			System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[@class='dev-component']/div/div[@class='dev-name']/span[@class='value'][contains(text(),'"+rootValue+"')]");
			
		
		By rootValuePath=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='value'][contains(text(),'"+rootValue+"')]");
			
			By rootKeyPath=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]");
			System.out.println("key"+"//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='key'][contains(text(),'"+rootKey+"')]");
			fluentWaitElementAppear(driver, driver.findElements(rootKeyPath));
			System.out.println("root elements key appeared");
			System.out.println("root value"+"//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKey+"')]/following-sibling::span[@class='value'][text()='']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='value'][contains(text(),'"+rootValue+"')]");
			fluentWaitElementAppear(driver, driver.findElements(rootValuePath));	
			System.out.println("verifyDisplay of new child element");
			explicitWaitVisibleForElement(driver,enterValueFieldInRuleEditorScreen);
			logger.info("New child element is created under the parent key in Rule Editor page-"+rootKey);
	}
	catch(Exception e)
	{
		logger.info("New child element is not created under the parent key in Rule Editor page-"+rootKey+e.getMessage());
		Assert.fail("New child element is not created under the parent key in Rule Editor page-"+rootKey);
	}
		return this;
		}
		
	public OM_UI_Administration_PageAction clickOnApplyButtonOnRuleEditorPage()
	{	
		try
	{
			if(ruleEditorLabel.size()!=0)
			{
			clickElement(driver,applyButtonInRuleEditorScreen);		
			fluentWaitElementAppear(driver, rulesHeaderInRulesScreen);
			logger.info("Apply button is clicked on Rule Editor page");
			}
			else
			{
				logger.info("Not in Rule Editor page");
			}
	}
	catch(Exception e)
	{
		logger.info("Apply button is not clicked properly on Rule Editor page"+e.getMessage());
		Assert.fail("Apply button in root element is not clicked properly on Rule Editor page");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnCancelButtonOnRuleEditorPage()
	{	
		try
	{
			clickElementUsingJavaScript(driver,cancelButtonInRuleEditorScreen);		
			fluentWaitElementAppear(driver, rulesHeaderInRulesScreen);
			logger.info("Cancel button is clicked on Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Cancel button is not clicked properly on Rule Editor page"+e.getMessage());
		Assert.fail("Cancel button in root element is not clicked properly on Rule Editor page");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyDisplayOfLabelsInAdminPage() 				
	{
		try
		{
			explicitWaitVisibleForElement(driver, rulesLabel);
			explicitWaitVisibleForElement(driver, permissionsLabel);
			logger.info("Appropriate tabs are displayed on Administration page");
			
		}
		catch(Exception e)
		{
			logger.info("Appropriate tabs are NOT displayed on Administration page"+e.getMessage());
			Assert.fail("Appropriate tabs are NOT displayed on Administration page");
		}
			return this;
	}


	public OM_UI_Administration_PageAction verifyDisplayOfRootElementsOnRulesPage(String ruleName,String keyName,List<String> values)
	{	
		try
	{
			System.out.println("values list"+values);
			for(String valueOfRootElement:values)
			{
			System.out.println("inside for loop");
			System.out.println("//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName+"|"+keyName+":"+valueOfRootElement+"')]");
			//scrolling is not happening withouth sleep
			sleep(driver,2000);	
			By rootElement=By.xpath("//div/app-asg-app-rules-treenode//div[contains(@name,'"+ruleName+"|"+keyName+":"+valueOfRootElement+"')]");
			scrollInToView(driver,driver.findElement(rootElement));
			logger.info("Newly created root elements are displayed under rule-"+ruleName);
			}
	}
	catch(Exception e)
	{
		logger.info("Newly created root elements are not displayed under rule-"+ruleName+" "+e.getMessage());
		Assert.fail("Newly created root elements are not displayed under rule -"+ruleName);
	}
		return this;
		}
	
	
	
	
	public OM_UI_Administration_PageAction clickOnDeleteIconForARule(String ruleName)
	{
		try
		{
			By deleteButton=By.xpath(deleteButtonPath.replace("ruleName",ruleName));
			scrollAndClickElement(driver,driver.findElement(deleteButton));
			fluentWaitElementAppear(driver,messagePopupInRulesPage);
			logger.info("Delete button corresponding to the rule - "+ruleName+" is clicked");
		}
		catch(Exception e)
		{
			logger.info("Delete button corresponding to the rule - "+ruleName+" is not clicked "+e.getMessage());	
			Assert.fail("Delete button corresponding to the rule - "+ruleName+" is not clicked ");	
			
		}
		return this;
			
	}
	
	public OM_UI_Administration_PageAction clickOnEditIconForARuleInRulesPage(String ruleName)
	{
		try
		{
			sleep(driver,2000);
			//scrollInToView(driver,driver.findElement(By.xpath("//span[text()='AutomationRule11']")));
			By editButton=By.xpath(editButtonPath.replace("ruleName",ruleName));
			System.out.println("edit button path"+editButtonPath);
			scrollAndClickElementUsingJavaScript(driver,driver.findElement(editButton));
			fluentWaitElementAppear(driver,ruleEditorLabel);
			logger.info("Edit button corresponding to the rule - "+ruleName+" is clicked");
		}
		catch(Exception e)
		{
			logger.info("Edit button corresponding to the rule - "+ruleName+" is not clicked "+e.getMessage());	
			Assert.fail("Edit button corresponding to the rule - "+ruleName+" is not clicked");	
			
		}
		return this;
			
	}
	
	public OM_UI_Administration_PageAction deleteSameRuleOnRulesPage(String ruleName)
	{	
		try
			{
			System.out.println("inside deletion"+ruleName);
			By rule=By.xpath(rulePath.replace("ruleName",ruleName));
			System.out.println("rule path"+rule);
			//This is required when there are multiple rules
			Thread.sleep(2000);
			System.out.println("size of rules"+driver.findElements(rule).size());
			if(driver.findElements(rule).size()==1)
				{
				System.out.println("inside deletion if");
				clickOnDeleteIconForARule(ruleName);
				clickOnYesButtonInConfirmationPopUpOnRulesPage();
				System.out.println("inside deletion after clicking yes");
				}
			logger.info("Rule "+ruleName+" with same name is deleted");
			}
	
	catch(Exception e)
	{
		logger.info("Rule "+ruleName+" with same name is not deleted"+e.getMessage());
		Assert.fail("Rule "+ruleName+" with same name is not deleted");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnYesButtonInConfirmationPopUpOnRulesPage()
	{	
		try
			{
			
				fluentWaitElementAppear(driver, messagePopupInRulesPage);
				clickElement(driver,yesButtonInRulesMessagePopup);
				fluentWaitElementDisappear(driver, messagePopupInRulesPage);
				clickOnRefreshButtonInDevicesPaneInRulesPage();
				logger.info("Yes button in Message pop up is clicked");
			}
	
	catch(Exception e)
	{
		logger.info("Yes button in Message pop up is not clicked"+e.getMessage());
		Assert.fail("Yes button in Message pop up is not clicked");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnExpandIconOfRootElementsOnRulesPage(String ruleName,String keyName,List<String> values)
	{	
		try
	{ System.out.println("values"+values);
	System.out.println("Key Names"+keyName);
			for(String valueOfRootElement:values)
			{
			System.out.println("inside for loop");
			System.out.println("//div/app-asg-app-rules-treenode//div[contains(@name,'"+ruleName+"|"+keyName+":"+valueOfRootElement+"')]//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]");
			//scrolling is not happening without sleep
			sleep(driver,3000);	
			By expandIconOfRootElement=By.xpath(expandIconInRulesPage.replace("ruleName", ruleName).replace("keyName",keyName).replaceAll("valueOfRootElement",valueOfRootElement));
	        By keyValueAndExpandIconOfRootElement=By.xpath(elementFollowedByexpandIconInRulesPage.replace("ruleName", ruleName).replace("keyName",keyName).replaceAll("valueOfRootElement",valueOfRootElement));
			while(driver.findElements(expandIconOfRootElement).size()!=0)
			{
			System.out.println("expand Icon"+driver.findElements(expandIconOfRootElement).size());
			scrollAndClickElementUsingJavaScript(driver,driver.findElement(expandIconOfRootElement));
			fluentWaitElementDisappear(driver,driver.findElements(keyValueAndExpandIconOfRootElement));
			}
			logger.info("Expand icons of newly created root elements are clicked under rule-"+ruleName);
			}
	}
	catch(Exception e)
	{
		logger.info("Expand icons of newly created root elements are not clicked under rule-"+ruleName+e.getMessage());
		Assert.fail("Expand icons of newly created root elements are not clicked under rule -"+ruleName);
	}
		return this;
		}
	public OM_UI_Administration_PageAction clickOnExpandIconOfRootElementsOnRuleEditorPage(String ruleName,HashMap<String,List<String>>allElements,Integer noOfElements)
	{	
		try
	{ 
			
			int sizeOfMap=allElements.size();
				int count=1;
			 	    for(Entry<String, List<String>> entry : allElements.entrySet()) {
			        String key = entry.getKey();
			        List<String> values = entry.getValue();
			        System.out.println(key + " " + values);
			        for(int i=0;i<values.size();i++)
			        {
			        String partialPathOfElement="//div/asg-app-rules-edit-treenode[@ng-reflect-node='"+key+":"+values.get(i)+"']//md-icon[@class='collapse-icon mat-icon material-icons']";
			        System.out.println("partial path"+partialPathOfElement);
			        By targetElement=By.xpath(partialPathOfElement);
			        if(!(count==sizeOfMap))
			        {
			        clickElement(driver,driver.findElement(targetElement));
			        }
			        }
		count++;
			logger.info("Expand icons of all elements are clicked under rule-"+ruleName);
			 	    }
			 	    }

	catch(Exception e)
	{
		logger.info("Expand icons of newly created root elements are not clicked under rule-"+ruleName+e.getMessage());
		Assert.fail("Expand icons of newly created root elements are not clicked under rule -"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfRuleDetailsOnRulesPage(String ruleName)
	{	
		try
	{ 
		By rule=By.xpath(rulePath.replace("ruleName",ruleName));	
		fluentWaitElementDisappear(driver,driver.findElements(rule));
		logger.info("Rule with name - "+ruleName+"is not displayed");
	}
	catch(Exception e)
	{
		logger.info("Rule with name - "+ruleName+"is not displayed "+e.getMessage());
		Assert.fail("Rule with name - "+ruleName+"is not displayed "+ruleName);
	}
	return this;
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfAllElementsOnRulesPage(String ruleName,HashMap<String,List<String>> allElements,int noOfElements)
	{	
		try
	{
			System.out.println("size"+noOfElements+"verifyDisplayOfAllElements");
			  for(int i=0;i<noOfElements;i++)
		        {
				String partialPathOfElement="//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName;
			    String delimiter ="|";
			    String xpathAppended ="";
			
			    for(Entry<String, List<String>> entry : allElements.entrySet()) {
			        String key = entry.getKey();
			        List<String> values = entry.getValue();
			        System.out.println(key + " " + values+entry+"entry");
			       
			        if((values.get(i).equalsIgnoreCase("dummy")))
					   {
						   System.out.println("dummy break");
						break;
					   }
					xpathAppended=xpathAppended+delimiter+key+":"+ values.get(i);
			        By targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");	
				    System.out.println("Target xpath in display in if for modification"+targetElement);
				//scrolling is not happening without sleep
		sleep(driver,2000);	
			scrollInToView(driver,driver.findElement(targetElement));
			        }} 
			logger.info("All elements are displayed under rule-"+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("All elements are not displayed under rule-"+ruleName+e.getMessage());
		Assert.fail("All elements are not displayed under rule -"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfOldElementsOnRulesPageForModification(String ruleName,HashMap<String,List<String>> allElements,int noOfElements,String changedKeyName,int noOfParentElement)
	{	
		try
	{
			System.out.println("non display of old elements"+allElements);
			  for(int i=0;i<noOfElements;i++)
		        {
				String partialPathOfElement="//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName;
			    String delimiter ="|";
			    String xpathAppended ="";
			    for(Entry<String, List<String>> entry : allElements.entrySet()) {
			    
			        String key = entry.getKey();
			        List<String> values = entry.getValue();
			        System.out.println(key + " " + values+"changed key name"+i);
			        if((values.get(i).equalsIgnoreCase("dummy")))
					   {
						   System.out.println("dummy break");
						break;
					   }
			       	xpathAppended=xpathAppended+delimiter+key+":"+ values.get(i);
			        By targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");	
				    if((key.equalsIgnoreCase(changedKeyName)&&i==noOfParentElement))
				{
					 System.out.println("Target xpath in non display for if for modification"+targetElement+driver.findElements(targetElement).size());
				    sleep(driver,2000);	
			if(driver.findElements(targetElement).size()!=0)
			{
				logger.info("Old element before modification is displayed in the rule - "+ruleName);
				Assert.fail("Old element before modification is displayed in the rule - "+ruleName);
			}
			}
			        }
			} 
			logger.info("Elements before modification are not displayed under rule-"+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("There is an issue in verifying whether the modified elements are displayed under rule-"+ruleName+"or not"+e.getMessage());
		Assert.fail("There is an issue in verifying whether the modified elements are displayed under rule-"+ruleName+"or not"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfOldElementsOnRulesPageForDeletion(String ruleName,HashMap<String,List<String>> allElements,int noOfElements,String changedKeyName,int noOfParentElement)
	{	
		try
	{
			 By targetElement=null;
			System.out.println("non display of old elements"+allElements);
			  for(int i=0;i<noOfElements;i++)
		        {
				  int j=0;
				String partialPathOfElement="//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName;
			    String delimiter ="|";
			    String xpathAppended ="";
			    ArrayList<String>  allKeys = new ArrayList<String>(allElements.keySet());
			       System.out.println("all keys"+allKeys);
			    for(Entry<String, List<String>> entry : allElements.entrySet()) {
			    System.out.println("entering loop again"+entry);
			        String key = entry.getKey();
			        List<String> values = entry.getValue();
			        System.out.println(key + " " + values+"changed key name"+i);
			        if((values.get(i).equalsIgnoreCase("dummy")))
					   {
						   System.out.println("dummy break");
						break;
					   }
			       	xpathAppended=xpathAppended+delimiter+key+":"+ values.get(i);
			       targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");	
				    System.out.println("Target xpath in non display"+targetElement+driver.findElements(targetElement).size()+"changedKeyName"+changedKeyName+"i"+i);
				    
					if(i==noOfParentElement)
					{				
					System.out.println("Target xpath in non display for if for deletion"+"j"+j+targetElement+driver.findElements(targetElement).size());
					sleep(driver,2000);	
					if(j>=allKeys.indexOf(changedKeyName))
					{
						System.out.println("inside if j"+j+targetElement+"size"+driver.findElements(targetElement).size());
						if(driver.findElements(targetElement).size()!=0)
						{
						logger.info("Removed element is displayed in the rule - "+ruleName);
						Assert.fail("Removed element is displayed in the rule - "+ruleName);
						}
					}
//					 xpathAppended=xpathAppended+delimiter+key+":"+ values.get(i);
//					 targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");
					} 
					j++;
						}
			    
					}
			  	logger.info("Removed elements before modification are not displayed under rule-"+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("There is an issue in verifying whether the deleted elements are displayed under rule-"+ruleName+"or not"+e.getMessage());
		Assert.fail("There is an issue in verifying whether the deleted elements are displayed under rule-"+ruleName+"or not"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyDisplayOfAllElementsOnRulesPageAfterDeletion(String ruleName,HashMap<String,List<String>> allElements,int noOfElements,String changedKeyName,int noOfParentElement)
	{	
		try
	{
			
			  for(int i=0;i<noOfElements;i++)
		        {
				String partialPathOfElement="//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName;
			    String delimiter ="|";
			    String xpathAppended ="";
			    System.out.println("entry set in all elements after deletion"+allElements.entrySet());
			    for(Entry<String, List<String>> entry : allElements.entrySet()) {
			    
			        String key = entry.getKey();
			        List<String> values = entry.getValue();
			        System.out.println(key + " " + values+"changedKeyName"+changedKeyName+"no of element"+i);
			   if((key.equalsIgnoreCase(changedKeyName)&&i==noOfParentElement))
			   {
				   System.out.println("break inside if");
				   break;
			   }
			   System.out.println("outside break if");
			   if((values.get(i).equalsIgnoreCase("dummy")))
			   {
				   System.out.println("dummy break");
				break;
			   }
			        xpathAppended=xpathAppended+delimiter+key+":"+ values.get(i);
			        By targetElement=By.xpath(partialPathOfElement+xpathAppended+"')]");	
				    System.out.println("Target xpath in display deletion"+targetElement);
				//scrolling is not happening withouth sleep
		sleep(driver,2000);	
			scrollInToView(driver,driver.findElement(targetElement));
			        } }
			logger.info("All elements are displayed under rule - "+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("All elements are not displayed under rule - "+ruleName+e.getMessage());
		Assert.fail("All elements are not displayed under rule - "+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfChildElementWithRootElementsOnRulesPage(String ruleName,String keyName,List<String> values,String childKeyName,List<String> childValues)
	{	
		try
	{
			for(int i=0;i<values.size();i++)
			{
				System.out.println("inside for loop");
				System.out.println("//div/app-asg-app-rules-treenode//div[@class='dev-component admin-devices-group-container'][contains(@name,'"+ruleName+"|"+keyName+":"+values.get(i)+"|"+childKeyName+":"+childValues.get(i)+"')]");
				//scrolling is not happening withouth sleep
				By rootElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+values.get(i)+"|"+childKeyName+":"+childValues.get(i)+"')]");
			fluentWaitElementDisappear(driver,driver.findElements(rootElement));
			
			logger.info("Deleted root elements and children are not displayed");
			}
	}
	catch(Exception e)
	{
		logger.info("Deleted root elements and children are displayed"+e.getMessage());
		Assert.fail("Deleted root elements and children are displayed");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction clickOnEditIconOfARuleNameInRuleEditorPage()
	{	
		try
	{
			//sometimes click is not working
			sleep(driver,2000);
			clickElementUsingJavaScript(driver,editIconOfRuleNameInRuleEditorScreen);		
			System.out.println("editIconInRuleEditorScreen");
			fluentWaitElementAppear(driver, keyFieldsInEditMode);
			logger.info("Edit icon is clicked on Rule Editor page after creating elements");
	}
	catch(Exception e)
	{
		logger.info("Edit icon is not clicked on Rule Editor page after creating elements"+e.getMessage());
		Assert.fail("Edit icon is not clicked on Rule Editor page after creating elements");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction enterKeyNameOnRuleEditorPageInEditMode(List<String> keyNames)
	{	
		try
	{
			for(int i=0;i<keyNames.size();i++)
			{//if I put i=0 headers are also coming from excel
				System.out.println(keyNames.get(i)+"keyNames");
			enterElement(driver,keyFieldsInEditMode.get(i),keyNames.get(i));		
			System.out.println("key Names are entered in the edit mode");
			
			}
			logger.info("Key Names are entered in corresponding fields in edit mode in Rule Editor page");
	}
	catch(Exception e)
	{
		logger.info("Key Names are not entered in corresponding fields in edit mode in Rule Editor page"+e.getMessage());
		Assert.fail("Key Names are not entered in corresponding fields in edit mode in Rule Editor page");
	}
		return this;
		}
	public OM_UI_Administration_PageAction verifyDisplayOfNewlyAddedChildElementOnRulesPage(String ruleName,String keyName,String keyValue,String childKeyName,String childValue)
	{	
		try
	{
			
				System.out.println("inside for loop");
				System.out.println("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons invisible'][contains(text(),'keyboard_arrow_right')]");
				sleep(driver,2000);	
				By downArrowIconOfRootElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons invisible'][contains(text(),'keyboard_arrow_right')]");
				By rightArrowIconOfRootElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]");
				System.out.println("downarrow exists"+downArrowIconOfRootElement+driver.findElements(downArrowIconOfRootElement).size());
				if(driver.findElements(downArrowIconOfRootElement).size()==0)
				{
					System.out.println("inside if condition in verify Display Of New element");
					clickElement(driver,driver.findElement(rightArrowIconOfRootElement));
				}
			By childElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]");
			System.out.println("element display"+"//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]");
			scrollInToView(driver,driver.findElement(childElement));
			System.out.println("newly added child element"+childValue);
			logger.info("Newly created child root element is displayed under rule-"+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("Newly created child root element is not displayed under rule-"+ruleName+e.getMessage());
		Assert.fail("Newly created child root element is not displayed under rule -"+ruleName);
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfNewlyAddedChildElementOnRulesPage(String ruleName,String keyName,String keyValue,String childKeyName,String childValue)
	{	
		try
	{
			
				System.out.println("inside for loop");
				System.out.println("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons invisible'][contains(text(),'keyboard_arrow_right')]");
				sleep(driver,2000);	
				By downArrowIconOfRootElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons invisible'][contains(text(),'keyboard_arrow_right')]");
				By rightArrowIconOfRootElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"')]/div/md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]");
				System.out.println("downarrow exists"+downArrowIconOfRootElement+driver.findElements(downArrowIconOfRootElement).size());
				if(driver.findElements(downArrowIconOfRootElement).size()==0)
				{
					System.out.println("inside if condition in verify Display Of New element");
					clickElement(driver,driver.findElement(rightArrowIconOfRootElement));
				}
			By childElement=By.xpath("//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]");
			System.out.println("element non display"+"//div[contains(@name,'"+ruleName+"|"+keyName+":"+keyValue+"|"+childKeyName+":"+childValue+"')]");
			if(driver.findElements(childElement).size()!=0)
				{
				System.out.println("newly added child element is displayed"+childValue);
				logger.info("Newly created child root element with value - "+childValue+"  is displayed under rule-"+ruleName);
				Assert.fail("Newly created child root element with value - "+childValue+"  is displayed under rule-"+ruleName);
				}
			logger.info("Newly created child root element is not displayed under rule - "+ruleName);
			}
	
	catch(Exception e)
	{
		logger.info("There is an issue in verifying whether the new child element is getting displayed or not under rule - "+ruleName+e.getMessage());
		Assert.fail("There is an issue in verifying whether the new child element is getting displayed or not under rule - "+ruleName);
	}
		return this;
		}
	public OM_UI_Administration_PageAction verifyDisplayOfRulesPage()
	{	
		try
	{		
		fluentWaitElementAppear(driver,rulesHeaderInRulesScreen);
			
			logger.info("Rules page is displayed");
			}
	
	catch(Exception e)
	{
		logger.info("Rules page is not displayed"+e.getMessage());
		Assert.fail("Rules page is not displayed");
	}
		return this;
		}
	
	public OM_UI_Administration_PageAction verifyNonDisplayOfChildElementsWithRootElementsOnRuleEditorPage(String ruleName,String keyName,String keyValue,String childKeyName,String childValue)
	{	
		try
	{
				System.out.println("inside for loop");
				System.out.println("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKeyName+"')]/following-sibling::span[@class='value'][text()='"+childValue+"']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='value'][contains(text(),'"+keyValue+"')]");
				By rootValuePath=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKeyName+"')]/following-sibling::span[@class='value'][text()='"+childValue+"']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='value'][contains(text(),'"+keyValue+"')]");
				By rootKeyPath=By.xpath("//div[@class='dev-name']/span[@class='key'][contains(text(),'"+childKeyName+"')]/following-sibling::span[@class='value'][text()='"+childValue+"']/ancestor::div[contains(@class,'dev-component')]/div/div[@class='dev-name']/span[@class='key'][contains(text(),'"+keyName+"')]");
				fluentWaitElementDisappear(driver,driver.findElements(rootValuePath));
				fluentWaitElementDisappear(driver,driver.findElements(rootKeyPath));
			
			logger.info("Newly created root elements and children are not displayed");
		
	}
	catch(Exception e)
	{
		logger.info("Newly created root elements and children are displayed"+e.getMessage());
		Assert.fail("Newly created root elements and children are displayed");
	}
		return this;
		}

	
	public OM_UI_Administration_PageAction verifyApplyIconIsDisplayedAsDisabled()	
	{	
		try 
	{
			explicitWaitVisibleForElement(driver,applyIconInRuleEditorScreen);
			if(applyIconInRuleEditorScreen.isEnabled())
			{
				logger.info("Apply Icon is displayed as enabled");
				Assert.fail("Apply Icon is displayed as enabled");
				
			}
			
			logger.info("Apply Icon is displayed as disabled");
	}
	catch(Exception e)
	{
		logger.info("Not able to verify the state of Apply icon" +e.getMessage());
		Assert.fail("Not able to verify the state of Apply icon");
	}
		return this;
	}
	
	public OM_UI_Administration_PageAction verifyApplyButtonIsDisplayedAsDisabled()	
	{	
		try 
	{
			explicitWaitVisibleForElement(driver,applyButtonInRuleEditorScreen);
			if(applyButtonInRuleEditorScreen.isEnabled())
			{
				System.out.println("applybutton"+applyButtonInRuleEditorScreen.isEnabled());
				logger.info("Apply Icon is displayed as enabled");
				Assert.fail("Apply Icon is displayed as enabled");
				
			}
			
			logger.info("Apply Icon is displayed as disabled");
	}
	catch(Exception e)
	{
		logger.info("Not able to verify the state of Apply icon" +e.getMessage());
		Assert.fail("Not able to verify the state of Apply icon");
	}
		return this;
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfErrorMessageOnEnteringInvalidValuesInKeyField(String errorMessage)	
	{	
		try 
	{
			System.out.println("verify display");
			//System.out.println("size"+errorMessageForSpecialCharactersInRuleEditorScreen.size());
			sleep(driver,2000);
			clickElement(driver,ruleEditorLabel.get(0));
		
			fluentWaitElementAppear(driver,driver.findElements(By.xpath(errorMessageForSpecialCharsInKeyField.replace("errorMessage",errorMessage))));
				System.out.println("error message"+driver.findElements(By.xpath(errorMessageForSpecialCharsInKeyField.replace("errorMessage",errorMessage))).get(0).getText());
			logger.info("Error message with the text - "+errorMessage+" is displayed in key field");
	}
	catch(Exception e)
	{
		logger.info("Error message with the text - "+errorMessage+" is not displayed in key field"+e.getMessage());
		Assert.fail("Error message with the text - "+errorMessage+" is not displayed in key field");
	}
		return this;
	}	
	
	public OM_UI_Administration_PageAction verifyDisplayOfErrorMessageOnEnteringInvalidValuesInRuleAndValueFields(String errorMessage)	
	{	
		try 
	{
			System.out.println("verify display of error message on rule and value fields"+errorMessageForSpecialCharsInNonKeyFields.replace("errorMessage",errorMessage));
			//System.out.println("size"+errorMessageForSpecialCharactersInRuleEditorScreen.size());
			sleep(driver,2000);
			clickElement(driver,ruleEditorLabel.get(0));
		
			fluentWaitElementAppear(driver,driver.findElements(By.xpath(errorMessageForSpecialCharsInNonKeyFields.replace("errorMessage",errorMessage))));
				System.out.println("error message"+driver.findElements(By.xpath(errorMessageForSpecialCharsInNonKeyFields.replace("errorMessage",errorMessage))).get(0).getText());
			logger.info("Error message with the text - "+errorMessage+" is displayed in non key field");
	}
	catch(Exception e)
	{
		logger.info("Error message with the text - "+errorMessage+" is not displayed in non key field"+e.getMessage());
		Assert.fail("Error message with the text - "+errorMessage+" is not displayed in non key field");
	}
		return this;
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfErrorMessageOnLeavingKeyFieldBlank(String errorMessage)	
	{	
		try 
	{
			fluentWaitElementAppear(driver,driver.findElements(By.xpath(errorMessageForLeavingFieldsBlank.replace("errorMessage",errorMessage))));
			System.out.println("error message"+driver.findElements(By.xpath(errorMessageForLeavingFieldsBlank.replace("errorMessage",errorMessage))).get(0).getText());
			logger.info("Error message with the text - "+errorMessage+" is displayed");
	}
	catch(Exception e)
	{
		logger.info("Error message with the text - "+errorMessage+" is not displayed"+e.getMessage());
		Assert.fail("Error message with the text - "+errorMessage+" is not displayed");
	}
		return this;
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfErrorMessageOnLeavingRuleFieldBlank(String errorMessage)	
	{	
		try 
	{
			System.out.println("error message rule blank"+errorMessageForLeavingRuleFieldBlank.replace("errorMessage",errorMessage));
			fluentWaitElementAppear(driver,driver.findElements(By.xpath(errorMessageForLeavingRuleFieldBlank.replace("errorMessage",errorMessage))));
			logger.info("Error message with the text - "+errorMessage+" is displayed");
	}
	catch(Exception e)
	{
		logger.info("Error message with the text - "+errorMessage+" is not displayed"+e.getMessage());
		Assert.fail("Error message with the text - "+errorMessage+" is not displayed");
	}
		return this;
	}
	
	public OM_UI_Administration_PageAction verifyDisplayOfErrorMessageOnEnteringExistingRuleNameInInputField(String errorMessage)	
	{	
		try 
	{
			System.out.println("verify display");
			//System.out.println("size"+errorMessageForSpecialCharactersInRuleEditorScreen.size());
			
			clickElement(driver,ruleEditorLabel.get(0));
			fluentWaitElementAppear(driver,driver.findElements(By.xpath("//div[@class='existed-rule-name-error']/span[text()='"+errorMessage+"']")));
				System.out.println("error message"+driver.findElements(By.xpath("//div[@class='existed-rule-name-error']/span[text()='"+errorMessage+"']")).get(0).getText());
			logger.info("Error message with the text - "+errorMessage+" is displayed");
	}
	catch(Exception e)
	{
		logger.info("Error message with the text - "+errorMessage+" is not displayed"+e.getMessage());
		Assert.fail("Error message with the text - "+errorMessage+" is not displayed");
	}
		return this;
	}	
	
	
	public OM_UI_Administration_PageAction clickOnPermissionsTab()			
	{		
		try
	{
			clickElement(driver,permissionsLabel);			
			fluentWaitElementAppear(driver,userPermissionsHeaderInPermissionsScreen);										
			logger.info("Permissions label is clicked");
	}
	catch(Exception e)
	{
		logger.info("Permissions label is not clicked properly"+e.getMessage());
		Assert.fail("Permissions label is not clicked properly");
	}
		return this;
	}

	public OM_UI_Administration_PageAction enterSearchCriteriaOnUserPermissionsTab(String searchCriteria)	
	{	
		try
	{
			explicitWaitVisibleForElement(driver, searchFieldOnAdministration);
			clickElement(driver, searchFieldOnAdministration);
			enterElement(driver, searchFieldOnAdministrationAfterClickOnIt, searchCriteria);		
			System.out.println("Value is entered in search field");
			//fluentWaitValueAppear(driver,searchFieldOnAdministrationAfterClickOnIt,"ya");	
			logger.info("Search criteria "+searchCriteria+" is entered in the search field in User permissions tab");
	}
	catch(Exception e)
	{
		logger.info("Search criteria "+searchCriteria+" is NOT entered in the search field in User permissions tab"+e.getMessage());
		Assert.fail("Search criteria "+searchCriteria+" is NOT entered in the search field in User permissions tab");
	}
		return this;
	}	


	public String returnSearchResultsFromDropdownOnUserPermissionsTab (){
		return searchResults.getText();
	}
	
	public OM_UI_Administration_PageAction selectUserFromSearchResultsOnUserPermissionsTab()	
	{	
		String res = searchResult_1.getText().toString();
		try
	{
			clickElement(driver, searchResult_1);
			fluentWaitTextAppear(driver, searchFieldWithSelectedUserOnAdministration, res);
			logger.info("User -  " + res + " is selected ");
	}
	catch(Exception e)
	{
		logger.info("User -  "+ res + " is NOT selected "+e.getMessage());
		Assert.fail("User -  "+ res + " is NOT selected ");
		//System.out.println("User is NOT selected");			
	}
		return this;
	}	
	
	public OM_UI_Administration_PageAction selectAdminRoleFromDropdownOnUserPermissionsTab()	
	{	
		try
	{
			clickElement(driver, roleDropDown);
			//Thread.sleep(3000);
			clickElement(driver, adminRoleFromDropDown);
			fluentWaitElementAppear(driver,AdminTextInRoleDropdown);
			logger.info("Admin Role is selected ");
	}
	catch(Exception e)
	{
		logger.info("Admin Role is NOT selected "+e.getMessage());
		Assert.fail("Admin Role is NOT selected ");
		//System.out.println("Admin Role is NOT selected ");		
	}
		return this;
	}	
	
	public OM_UI_Administration_PageAction clickOnAddButtonOnUserPermissionsTab()	
	{	
		try
	{
			clickElement(driver, AddButtonInUserPermissionsTab);
			logger.info("Add button is clicked ");
	}
	catch(Exception e)
	{
		logger.info("Add button is NOT clicked "+e.getMessage());
		Assert.fail("Add button is NOT clicked ");
	}
		return this;
	}	
	
	public OM_UI_Administration_PageAction verifyUserIsAddedToAdminRole()	
	{	
		String resAdmin = adminUserInTableInUserPermissionsTab.getText().toString() ;   
		try 
	{
			explicitWaitVisibleForElement(driver,tableWithAdminsInUserPermissionsTab);
			fluentWaitTextAppear(driver, adminUserInTableInUserPermissionsTab, resAdmin);
			logger.info("User -  " + resAdmin + " is added to Admin role ");
	}
	catch(Exception e)
	{
		logger.info("User -  " + resAdmin + " is NOT added to Admin role " +e.getMessage());
		Assert.fail("User -  " + resAdmin + " is NOT added to Admin role");
	}
		return this;
	}


	public OM_UI_Administration_PageAction clickonBackendTab()
	{
		try
		{
			clickElement(driver,backendsLabel);
			fluentWaitElementAppear(driver,backendURLinbackendTab);
			logger.info("Backend is clicked");
		}
		catch(Exception e)
		{
			logger.info("Backend is not clicked properly"+e.getMessage());
			Assert.fail("Backend is not clicked properly");
		}
		return this;
	}

	public OM_UI_Administration_PageAction DeleteBackendEntry (String sURL, String sName)
	{
		try
		{
            sleep(driver,1000);
			fluentWaitElementAppear(driver,backendURLinbackendTab);
			List<WebElement> backendList = backendTable;
			for(WebElement ele: backendList){
				if(ele.findElement(By.xpath("td[@class='left-part']")).getText().contains(sURL) || ele.findElement(By.xpath("td[@class='role-part']")).getText().contains(sName))
				{
					fluentWaitElementAppear(driver, ele.findElement(By.xpath("td[@class='remove-part']")));
					ele.findElement(By.xpath("td[@class='remove-part']")).click();
					clickElement(driver, backendconfirmationYes);
					logger.info("Backend is deleted");
				}
			}

		}
		catch(Exception e)
		{
			logger.info("Backend is not deleted properly"+e.getMessage());
			Assert.fail("Backend is not deleted properly");
		}
		return this;
	}
	public static List<String> BackendListfromDB() throws SQLException
	{
		allBackendListfromDB.clear();
		dbColumns.add("backend_endpoint");
		dbColumns.add("backend_name");
		try
		{
			DatabaseConnectivity.openDBConnection("OMService");
			String expectedQuery =DatabaseConnectivity.gettingQuery("backend_list");
			allBackendListfromDB= DatabaseConnectivity.retrievingListofStringValuesfromDB(expectedQuery,dbColumns);
			System.out.println("devices in DB"+allBackendListfromDB);
			DatabaseConnectivity.closeDBConnection();
			dbColumns.clear();
			logger.info("BackEnd details are fetched from DB");
		}
		catch(Exception e)
		{
			logger.info("There is an issue in fetching BackEnd details from DB"+e.getMessage());
			Assert.fail("There is an issue in fetching BackEnd details from DB");
		}
		return allBackendListfromDB;
	}

	public OM_UI_Administration_PageAction verifyDisplayOfAllAvailableBackendList()
	{
		try{
			List<WebElement> backendListUI = backendTable;
			lsbackendListUI.clear();
			BackendListfromDB();
			if(backendListUI.size() != allBackendListfromDB.size())
			{
				Assert.fail("Number of Backends in UI does not match with DB count");
			}
			for(WebElement ele: backendListUI) {
				lsbackendListUI.add(ele.findElement(By.xpath("td[@class='left-part']")).getText() + "|" + ele.findElement(By.xpath("td[@class='role-part']")).getText());
				fluentWaitElementAppear(driver, ele.findElement(By.xpath("td[@class='remove-part']")));
				if(!ele.findElement(By.xpath("td[@class='remove-part']")).getText().contains("delete"))
				{
					Assert.fail("Delete icon is not visible for Backend " + ele.findElement(By.xpath("td[@class='role-part']")).getText());
				}

			}
			Collections.sort(allBackendListfromDB);
			Collections.sort(lsbackendListUI);
			if(!allBackendListfromDB.equals(lsbackendListUI))
			{
				Assert.fail("Backend list in UI does not match with DB");
			}

		}
		catch(Exception e)
		{
			logger.info("Issue in verifying the backend list"+e.getMessage());
			Assert.fail("Issue in verifying the backend list");
		}
		return this;
	}

	public OM_UI_Administration_PageAction validateBackendPage(String sbackendURL, String sbackendName, String saddbtnEnabled, String sError)
	{
		try{
            sleep(driver,1000);
			enterElement(driver, txtbackendURL, sbackendURL);
			enterElement(driver, txtbackendName, sbackendName);
			System.out.println(btnAddbackend.isEnabled());

			switch (saddbtnEnabled)
			{
				case "True": {
					fluentWaitElementAppear(driver, btnAddbackend);
					if (!btnAddbackend.isEnabled()) {
						Assert.fail("Add button should be enabled, but it is disabled");
					}
					clickElement(driver,btnAddbackend);
					break;
				}
				case "False": {
                    sleep(driver,1000);
					if (btnAddbackend.isEnabled()) {
						Assert.fail("Add button should not be enabled, but it is enabled");
					}
				}
			}

			if(sError != null && !sError.isEmpty())
			{
				fluentWaitElementAppear(driver, URLandNameError);
				List<WebElement> ele = URLandNameError;
				for(WebElement ele1:ele)
				{
					if (!ele1.getText().contains(sError))
					{
						Assert.fail("Expected error message is not displayed" + sError);
					}
				}
			}
		}
		catch(Exception e)
		{
			logger.info("Issue in verifying the backend page"+e.getMessage());
			Assert.fail("Issue in verifying the backend page");
		}
		return this;
	}

	public OM_UI_Administration_PageAction verifyDisplayrecentBackend(String arg1, String arg2)
	{
		try{
            sleep(driver,1000);
            fluentWaitElementAppear(driver, backendTable);
			List<WebElement> backendListUI = backendTable;
			for(WebElement recentele: backendListUI) {
				strBackendURLName += recentele.findElement(By.xpath("td[@class='left-part']")).getText() + "|" + recentele.findElement(By.xpath("td[@class='role-part']")).getText();
			}
			if(!strBackendURLName.contains(arg2))
			{
				Assert.fail("Recently added Backend is not visible "+arg2);
		}
		}
		catch(Exception e)
		{
			logger.info("Issue in verifying the recent backend list"+e.getMessage());
			Assert.fail("Issue in verifying the recent backend list");
		}
		return this;
	}

	public OM_UI_Administration_PageAction deleteBackendNotAppear(String arg1, String arg2)
	{
		try{
            sleep(driver,1000);
            fluentWaitElementAppear(driver, backendTable);
			List<WebElement> backendListUI = backendTable;
            strBackendURLName = "";
            for(WebElement recentele: backendListUI) {
				strBackendURLName += recentele.findElement(By.xpath("td[@class='left-part']")).getText() + "|" + recentele.findElement(By.xpath("td[@class='role-part']")).getText();
			}
			if(strBackendURLName.contains(arg2))
			{
				Assert.fail("Recently added Backend is still not deleted"+arg2);
			}
		}
		catch(Exception e)
		{
			logger.info("Issue in verifying the recently deleted backend "+e.getMessage());
			Assert.fail("Issue in verifying the recently deleted backend ");
		}
		return this;
	}
	
	
	//Create & Edit  Rule

    /**
     * Create Rule
     * @param TestData
     * @param SheetName
     * @throws InterruptedException
     * @throws IOException
     */
    public void ruleCreation(String TestData,String SheetName) throws InterruptedException, IOException{
  	  ExcelData = DataInputReader.ReadTestData("UITestData",SheetName).get(TestData);
  	  String[] RuleKeyNames = null;
  	  String[] RuleKeyValues = null;    	  
  	  ArrayList<String> KeyNamesColumns = new ArrayList<String>();
  	  ArrayList<String> KeyValuesColumns = new ArrayList<String>();
  	  clickElement(driver,createNewRuleButton) ; 
  	  enterElement(driver,ruleNameFieldInRuleEditorScreen,ExcelData.get("RuleName"));		  
    	clickOnApplyImageOnRuleEditorPageForARule();		  
		 
		KeyNamesColumns = DataInputReader.SameNameColumns("UITestData",SheetName,"KeyNames_Level");
		KeyValuesColumns =DataInputReader.SameNameColumns("UITestData",SheetName,"KeyValues_Level"); 
 	   
		for (int z=0;z<KeyNamesColumns.size();z++) { 
  	 if (ExcelData.get(KeyNamesColumns.get(z)).contains("~")){
     	  RuleKeyNames = ExcelData.get(KeyNamesColumns.get(z)).split("~");
     	  RuleKeyValues =ExcelData.get( KeyValuesColumns.get(z)).split("~");
     	  }
  	 By addrulenameicon=By.xpath(rulenameaddicon.replace("TRuleName",ExcelData.get("RuleName")));		  
		  clickElement(driver,driver.findElement(addrulenameicon));   		
  	 for (int i=0;i<RuleKeyNames.length;i++){   	   
  		if(z==0) {
 		   enterElement(driver,enterKeyNameFieldInRuleEditorScreen,RuleKeyNames[i]);
  		}    	 
 		  enterElement(driver,enterValueFieldInRuleEditorScreen,RuleKeyValues[i]);
 		  Thread.sleep(500);   		
 		 clickOnApplyImageOnRuleEditorPageForARule();
		  if(i<RuleKeyNames.length-1){
		   By addicon=By.xpath(ruleattributeaddicon.replace("RuleKeyName",RuleKeyNames[i].trim()).replace("RuleKeyValue",RuleKeyValues[i].trim()));		  
		  clickElement(driver,driver.findElement(addicon));
		  }
 		  }     	 
		}
		clickOnApplyButtonOnRuleEditorPage();
  	
    }
    
    //Dynamic Rule Edit
    
    /**
     * Update Rule Names & Key Names
     */
    public void ruleNamesKeysUpdate(String TestData,String SheetName) throws InterruptedException, IOException{
    	  String[] RuleKeyNames = null;
    	  ExcelData = DataInputReader.ReadTestData("UITestData",SheetName).get(TestData);
    	  By editicon = By.xpath(ruleediticon.replace("RuleName", ExcelData.get("RuleName")));
    	  scrollAndClickElement(driver,driver.findElement(editicon));
    	  By namekeyediticon = By.xpath(rulenamekeyediticon.replace("TRuleName", ExcelData.get("RuleName")));
    	  clickElement(driver,driver.findElement(namekeyediticon));    	 
    	  RuleKeyNames = ExcelData.get("KeyNames").split("~");
    	  int totalkeys = keyFieldsInEditMode.size();
    	  System.out.println("KeySize" + totalkeys);
    	  
    	  enterKeyNameOnRuleEditorPageInEditMode(Arrays.asList(RuleKeyNames));
    	  
    	  /**
    	  for (int i=0;i<RuleKeyNames.length;i++){ 
    		  clearInputField(driver,keyFieldsInEditMode.get(i)); 
    			enterElement(driver,keyFieldsInEditMode.get(i),RuleKeyNames[i]);
    			String value1= keyFieldsInEditMode.get(i).getAttribute("value");
    			System.out.println("Keyvalue updated" + value1);
    			 Thread.sleep(1000);    		
    	  } 
    	  **/
    	  enterElement(driver,ruleNameFieldInRuleEditorScreen,ExcelData.get("UpdatedRuleName"));
    	  Thread.sleep(1000);
    	  clickOnApplyImageOnRuleEditorPageForARule();   	
    	clickOnApplyButtonOnRuleEditorPage();
 	  
      }
       
    /**
     * Update Rule AttributeValues
     */
    
    public void ruleAttributesUpdate(String TestData,String SheetName) throws InterruptedException, IOException{
  	  ArrayList<String> ExsitingKeyValues = new ArrayList<String>();
  	  ArrayList<String> UpdatedKeyValues = new ArrayList<String>();
  	  String[] Existingattributes = null; 
  	  String[] Updatedattributes = null;
  	  String[] KeyNames = null; 
  	 
  	  ExcelData = DataInputReader.ReadTestData("UITestData",SheetName).get(TestData);
  	  By editicon = By.xpath(ruleediticon.replace("RuleName", ExcelData.get("RuleName")));
  	 scrollAndClickElement(driver,driver.findElement(editicon));    	  
  	  ExsitingKeyValues = DataInputReader.SameNameColumns("UITestData",SheetName,"KeyValues_Level");
  	  UpdatedKeyValues =DataInputReader.SameNameColumns("UITestData",SheetName,"UpdateValues_Level");    	  
  	  for (int z=0;z<UpdatedKeyValues.size();z++) { 
  	    	 if (ExcelData.get(UpdatedKeyValues.get(z)).contains("~")){
  	    		 Updatedattributes   = ExcelData.get(UpdatedKeyValues.get(z)).split("~");
  	    		 Existingattributes =ExcelData.get( ExsitingKeyValues.get(z)).split("~");
  	       	     KeyNames  = ExcelData.get("KeyNames").split("~");
  	       	  } 
  	 		  for (int i=0;i<Updatedattributes.length;i++){ 
  	    	  By attributeediticon=By.xpath(ruleattributeediticon.replace("RuleKeyName",KeyNames[i].trim()).replace("RuleKeyValue",Existingattributes[i].trim()));		  		  
     	 		  clickElement(driver,driver.findElement(attributeediticon));
  	   		  enterElement(driver,enterValueFieldInRuleEditorScreen,Updatedattributes[i]);
  	   		  Thread.sleep(500);   		
  	   		clickOnApplyImageOnRuleEditorPageForARule();    	 		 
  	 		   By iconexpand=By.xpath(expandicon.replace("KeyName:KeyValue",KeyNames[i].trim()+":"+Existingattributes[i].trim()));		  
  	  		  clickElement(driver,driver.findElement(iconexpand));    	 		 
  	   		  }     	 
  	  	}  	  
  	clickOnApplyButtonOnRuleEditorPage();
    }

}


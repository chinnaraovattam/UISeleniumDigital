package com.rogers.myrogers.pageactions;

import cucumber.api.Scenario;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

import com.rogers.myrogers.pagefactory.DB_UI_Printers_PageObjects;

import java.util.*;

public class DB_UI_Printers_PageAction extends DB_UI_Printers_PageObjects {

	WebDriver driver = null;
	Scenario scenario = null;

	public static Logger logger = Logger.getLogger(DB_UI_Printers_PageAction.class);
	public DB_UI_Printers_PageAction(WebDriver driver, Scenario scenario) {
		System.out.println("inside Printers page action" + driver);
		this.driver = driver;
		this.scenario = scenario;
		PageFactory.initElements(driver, this);
		PropertyConfigurator.configure("log4j.properties");
	}

	public DB_UI_Printers_PageAction clickOnPrintersView() {
		try {
			explicitWaitVisibleForElement(driver, printersView);
			clickElementUsingJavaScript(driver, printersView);
			checkPageIsReady(driver);
			System.out.println("Printers button is clicked");
		} catch (Exception e) {
			e.printStackTrace();
			logger.info("Printers button is not clicked properly" + e.getMessage());
			Assert.fail("Printers button is not clicked properly");
		}
		return this;
	}


	public DB_UI_Printers_PageAction verifyDisplayOfAllPrinters() {
		try {
			checkPageIsReady(driver);
			fluentWaitElementAppear(driver, printersHeaderInPrintersScreen);
			sleep(driver, 1000);
			try {
				explicitWaitVisibleForElement(driver, printersTableRow2);
			} catch (Exception subexc) {
				logger.info("Table not loaded. Click printers again");
			}
			logger.info("Printers page is displayed");
		} catch (Exception e) {
			logger.info("Printers page is not displayed" + e.getMessage());
			Assert.fail("Printers page is not displayed");
		}
		return this;
	}

	public DB_UI_Printers_PageAction DeletePrinter(String printerName) {
		try {
			System.out.println("Inside Delete printer");
			sleep(driver, 1000);
			WebElement element = checkIfPrinterIsPresent(printerName);
			if (element != null) {
				clickActionsButton(element);
				sleep(driver, 1000);
				fluentWaitElementAppear(driver, DeleteOption);
				DeleteOption.click();
				System.out.println("Delete button clicked");
			} else {
				System.out.println("Printer is not found");
				Assert.fail("Printer is not found");
			}
		} catch (Exception e) {
			logger.info("Printer is not deleted properly" + e.getMessage());
			Assert.fail("Printer is not deleted properly");
		}
		return this;
	}

	private void clickActionsButton(WebElement element) throws InterruptedException {
		System.out.println("Inside Click Actions button");
		fluentWaitElementAppear(driver, element.findElement(By.xpath("mat-cell/div/div[@class='printer-action']/button")));
		scrollAndClickElement(driver, element.findElement(By.xpath("mat-cell/div/div[@class='printer-action']/button")));
		System.out.println("Actions button clicked");
	}

	public void verifyDeletionOfPrinter(String printerName) {
		try {
			clickOnPrintersView();
			verifyDisplayOfAllPrinters();
			if (checkIfPrinterIsPresent(printerName) != null) {
				Assert.fail("Printer is displayed. Not deleted properly.");
			} else {
				logger.info("Printer is not displayed");
				System.out.println("Printer is not displayed");
			}
		} catch (Exception e) {
			logger.info("Printer verification not completed. Exception thrown." + e.getMessage());
			Assert.fail("Printer verification not completed. Exception thrown.");
		}
	}

	private WebElement checkIfPrinterIsPresent(String printerName) {
		boolean isPresent = false;
		WebElement element = null;
		try {
			System.out.println("Checking if the printer is present");
			List<WebElement> printerList = printersTableRow;
			for (WebElement ele : printerList) {
				if (ele.findElement(By.xpath("mat-cell[contains(@class,'printer-name')]")).getText().trim().equalsIgnoreCase(printerName)) {
					isPresent = true;
					element = ele;
					System.out.println("Input printer found");
					break;
				}
			}
			if (!isPresent) {
				if (paginationNext.isEnabled()) {
					System.out.println("Printer not found in this page. clicking next");
					callpaginationNext();
					element = checkIfPrinterIsPresent(printerName);
				} else {
					System.out.println("Printer not found");
				}
			}
		} catch (Exception e) {
			logger.info("Printer check could not be completed");
		}
		return element;
	}

	public void callpaginationNext() {
		clickElementUsingJavaScript(driver, paginationNext);
		verifyDisplayOfAllPrinters();
		System.out.println("Next in pagination is clicked.");
	}

	public void verifyDeleteOptionNotAvailable(String printerName) {
		try {
			WebElement element = checkIfPrinterIsPresent(printerName);
			if (element != null) {
				clickActionsButton(element);
				sleep(driver, 1000);
				if (driver.findElements(By.xpath("//div[contains(@class,'mat-menu-content')]/div/button")).isEmpty()) {
					logger.info("Delete button is not visible");
				} else if (DeleteOption.getText().trim().equalsIgnoreCase("Delete")) {
					Assert.fail("Delete option is visible");
				} else {
					logger.info("Delete button is not visible");
				}
			} else {
				logger.info("Printer is not present.");
				Assert.fail("Printer not found");
			}
		} catch (Exception e) {
			logger.info("Testing Failed");
			Assert.fail("Testing failed");
		}
	}

	public void validateTheWidgets(String userType) {
		try {
			checkPageIsReady(driver);
			sleep(driver, 1000);
			Map<String, Integer> widgetList = getWidgetDetails();
			if (widgetList.size() > 0) {
				System.out.println("Widget List: " + widgetList);
				if (userType.equalsIgnoreCase("Admin")) {
					Assert.assertEquals(5, widgetList.size());
					logger.info("Success:Admin User has 5 widgets displayed");
				} else if (userType.equalsIgnoreCase("Regular")) {
					Assert.assertEquals(4, widgetList.size());
					Assert.assertNotEquals(true, widgetList.containsKey("new"));
					logger.info("Success:Regular user has 4 widgets displayed. New is not displayed");
				}
			} else {
				Assert.fail("Widgets list is empty");
			}
		} catch (Exception exp) {
			exp.printStackTrace();
			Assert.fail("Exception occurred: " + exp.getMessage());
		}
	}

	private Map<String, Integer> getWidgetDetails() {
		System.out.println("inside get widget details");
		Map<String, Integer> widgetList = null;
		try {
			sleep(driver,1000);
			int attempt = 0;
			boolean exp = false;
			while(attempt<2){
				try{
					fluentWaitElementAppearAfterLongTime(driver,widgetElementList);
					System.out.println("before explicit wait");
					explicitWaitVisibleForElementList(driver, widgetElementList);
					System.out.println("before fluent wait");
					fluentWaitElementAppear(driver, widgetElementList);
					if (widgetElementList.size() > 0) {
						if(widgetElementList.size()!=5 || widgetElementList.size()!=4){
							sleep(driver,1000);
						}
						System.out.println("elem size: " + widgetElementList.size());
						widgetList = new TreeMap<String, Integer>();
						for (WebElement elem : widgetElementList) {
							System.out.println("before count");
							Integer count = Integer.parseInt(elem.findElement(By.xpath(widgetcountPath)).getText().trim());
							System.out.println("before status");
							String status = elem.findElement(By.xpath(widgetStatusPath)).getText().trim();
							widgetList.put(status, count);
						}
					} else {
						Assert.fail("Widgets did not appear");
					}
				} catch (StaleElementReferenceException staleExp){
					exp=true;
					if(attempt==1){
						throw new Exception(staleExp);
					}
				}
				if(exp){
					exp=false;
					attempt++;
				} else{
					break;
				}
			}
		} catch (Exception e) {
			//e.printStackTrace();
			Assert.fail("Exception occurred: " + e.getMessage());
		}
		return widgetList;
	}

	public void clickWidget(String status) {
		String widgetElemTemp = widgetElement.replace("status",status);
		try{
			explicitWaitVisibleForElement(driver,driver.findElement(By.xpath(widgetElemTemp)));
		} catch (NoSuchElementException noElemExc){
			System.out.println("No such element occured");
			try {
				sleep(driver,1000);
			} catch (InterruptedException e) {
				//e.printStackTrace();
				logger.info("InterruptedException: "+e.getMessage());
			}
			explicitWaitVisibleForElement(driver,driver.findElement(By.xpath(widgetElemTemp)));
		}

		driver.findElement(By.xpath(widgetElement.replace("status",status))).click();
	}

	public int getWidgetCount(String status) {
		int count = -1;
		try{
			fluentWaitElementAppearAfterLongTime(driver,widgetElementList);
			Map<String,Integer> widgetList = getWidgetDetails();
			if(widgetList.get(status)!=null) count = widgetList.get(status);
		} catch (Exception exp){
			logger.info("Couldn't find the count: "+exp.getMessage());
			//exp.printStackTrace();
		}
		return count;
	}

	public void validateFilterOption(String status) {
		try {
			checkPageIsReady(driver);
			fluentWaitElementAppear(driver, filterHeader);
			sleep(driver,1000);
			for(int i=0;i<2;i++) {
				if (filterHeader.getText().trim().equals("")){
					sleep(driver,1000);
				}else{
					break;
				}
			}
			System.out.println("filter: "+filterHeader.getText().trim().toLowerCase()+"; Status: "+status.toLowerCase());
			if(filterHeader.getText().trim().toLowerCase().contains(status.toLowerCase())){
				logger.info("Filter is chosen correctly");
			}else{
				Assert.fail("Filter is not set properly. Validation failed.");
			}
		} catch (Exception exp){
			logger.info("Validation could not be completed. Exception occured: "+ exp.getMessage());
			//exp.printStackTrace();
		}
	}

	public int validateThePrintersCount() {
		int tableCount = 0;
		tableCount = printersTableRow.size();
		while(paginationNext.isEnabled()){
			callpaginationNext();
			tableCount = tableCount+printersTableRow.size();
		}
		return tableCount;
	}
}
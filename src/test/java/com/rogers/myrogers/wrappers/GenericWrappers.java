package com.rogers.myrogers.wrappers;


//import org.joda.time.Days;
import java.awt.AWTException;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.ClipboardOwner;
import java.awt.datatransfer.StringSelection;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
//import java.lang.reflect.Array;
import java.net.URL;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
//import java.time.Instant;
import java.util.ArrayList;
//import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Properties;
import java.util.Random;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
//import org.joda.time.Minutes;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDDocumentInformation;
import org.apache.pdfbox.pdmodel.encryption.InvalidPasswordException;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.joda.time.DateTime;
import org.joda.time.Days;
import org.joda.time.Hours;
import org.joda.time.Minutes;
import org.joda.time.Seconds;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;
//import org.joda.time.Period;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Platform;
import org.openqa.selenium.Point;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.interactions.internal.Locatable;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.DriverCommand;
import org.openqa.selenium.remote.RemoteExecuteMethod;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.LocalDate;

import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Recordset;
import com.rogers.myrogers.stepdefinitions.Hooks;
//import com.rogers.myrogers.utilities.DBQueries;
import com.rogers.myrogers.utilities.DB_Statuses_Enum;
//import com.rogers.myrogers.utilities.DatabaseConnectivity;
import com.rogers.myrogers.utilities.ExcelUtilities;
//import com.rogers.myrogers.utilities.PerfectoLabUtils;


//import code_gen_engine.KeywordsCoreFunctions;
//import io.appium.java_client.ios.IOSDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;

import java.time.Duration;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.imageio.ImageIO;

public class GenericWrappers {

	protected String browserName=null;
	protected String scenarioName=null;
	protected String scenarioDescription=null;
	protected String dataSheetName=null;
	Properties prop;
	public String DBUrl;
	public String DBUserName;
	public String DBPassword;
	String device_BackendName="";
	List<String>mappedDevices_BackendNames =new ArrayList<String>();
	String targetString="";
	String toRemove="";
	static Properties props = new Properties();
	static public Properties Perfecto=new Properties();
	public static Logger logger = Logger.getLogger(GenericWrappers.class);
	public GenericWrappers() 
	{
		PropertyConfigurator.configure("log4j.properties");
		System.out.println("inside Generic constructor");
	}
	
	public void quitBrowser(WebDriver driver)
	{
		try{
		
		driver.quit();
		}
		catch(Exception e)
		{
			logger.info("Not able to close the browser"+e.getMessage());
			Assert.fail("Not able to close the browser");
		}
	}
	public void explicitWaitVisibleUsingLocator(WebDriver driver,By var)
	{
		System.out.println("explicit wait visible using locator in case ");
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.until(ExpectedConditions.visibilityOfElementLocated(var));
			System.out.println("jjello");
			
	}
	
	public void explicitWaitInVisibleUsingLocator(WebDriver driver,By var)
	{
		System.out.println("inside invisible");
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.until(ExpectedConditions.invisibilityOf(driver.findElement(var)));
			System.out.println("invisible jjello");
			
	}
	
	public void explicitWaitInVisibleForElement(WebDriver driver,WebElement element)
	{
		System.out.println("inside invisible");
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.until(ExpectedConditions.invisibilityOf(element));
			System.out.println("invisible element jjello");
			
	}
	
	public void explicitWaitClickableUsingLocator(WebDriver driver,By var)
	{
		
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.until(ExpectedConditions.elementToBeClickable(var));
			
			
	}
	
	
		public void explicitWaitVisibleForElement(WebDriver driver,WebElement element)
	{
		
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.ignoring(StaleElementReferenceException.class).until((ExpectedConditions.visibilityOf(element)));
			
			
	}
	
	
	public void explicitWaitVisibleForElementList(WebDriver driver,List<WebElement> element)
	{
		
			WebDriverWait wait=new WebDriverWait(driver,30);
			wait.until(ExpectedConditions.visibilityOfAllElements(element));
			
			
	}
	
	
	public void explicitWaitClickableForElement(WebDriver driver,WebElement element)
	{
		
		WebDriverWait wait=new WebDriverWait(driver,30);
		wait.until(ExpectedConditions.elementToBeClickable(element));

		}
		
	public void scrollAndClickElement(WebDriver driver,WebElement element)
	{		
		
		scrollInToView(driver,element);
		System.out.println("element scrolled");
		explicitWaitClickableForElement(driver,element);
			element.click();
			System.out.println("element clicked");
			
	}
	
	public void clickElement(WebDriver driver,WebElement element)
	{		
		System.out.println("printing element to click"+element);
		explicitWaitVisibleForElement(driver,element);
			explicitWaitClickableForElement(driver,element);
			element.click();
			System.out.println("element clicked");
			
	}
	
	public void scrollAndClickElementUsingJavaScript(WebDriver driver,WebElement element)
	{	
	    Actions actions = new Actions(driver);
		actions.moveToElement(element);
		actions.perform();
		
	/*	scrollInToView(driver,element);
		JavascriptExecutor executor = (JavascriptExecutor)driver;
	executor.executeScript("arguments[0].click();", element);*/
	System.out.println("clickelement");
		
	}	
	
	public void clickElementUsingJavaScript(WebDriver driver,WebElement element)
	{	
		System.out.println("element to be clicked"+element);	
		JavascriptExecutor executor = (JavascriptExecutor)driver;
	executor.executeScript("arguments[0].click();", element);
	System.out.println("clickelement");
		
	}	
	
	
	public void scrollAndClickElementUsingKeys(WebDriver driver,WebElement element)
	{	
		scrollInToView(driver,element);
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript ("element.focus()");
			element.sendKeys(Keys.RETURN);
			System.out.println("element clicked using keys");
			
		
	}	
	public void clickElementUsingKeys(WebDriver driver,WebElement element)
	{		
		explicitWaitVisibleForElement(driver,element);
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript ("element.focus()");
			element.sendKeys(Keys.RETURN);
			System.out.println("element clicked using keys");
			
		
	}	
	
	public void enterElement(WebDriver driver,WebElement element,String textValue) throws InterruptedException
	{       
		System.out.println(driver+"driver");
		scrollInToView(driver,element);
			explicitWaitVisibleForElement(driver,element);
			explicitWaitClickableForElement(driver,element);
			element.clear();
			System.out.println(element+"element");
			element.sendKeys(textValue);
			fluentWaitValueAppear(driver,element,textValue);
			
	}
	
	public void clearInputField(WebDriver driver,WebElement element) throws InterruptedException
	{
			explicitWaitVisibleForElement(driver,element);
			explicitWaitClickableForElement(driver,element);
			element.clear();
			fluentWaitValueAppear(driver,element,"");
			
	}
	
	public void deleteValueInInputField(WebDriver driver,WebElement element) throws InterruptedException
	{
			explicitWaitVisibleForElement(driver,element);
			explicitWaitClickableForElement(driver,element);
			element.sendKeys(Keys.CONTROL,"a");
			element.sendKeys(Keys.DELETE);
				
	}
	
public void fluentWaitElementAppear(WebDriver driver, final List<WebElement> element) throws InterruptedException {
		
		

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withTimeout(Duration.ofSeconds(80));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(StaleElementReferenceException.class);
		//wait.ignoring(TimeoutException.class);
        
		Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
			public Boolean apply(WebDriver arg0) {
				System.out.println("Checking for the element!!"+element.size()+"hi");
				
				//System.out.println(element.getText());
				if (element.size()!=0 )
					{
					System.out.println("Element appeared");
					return true;
				}
				return false;
			}
		};
		wait.until(function);
	
	}


public void fluentWaitElementAppearAfterLongTime(WebDriver driver, final List<WebElement> element) throws InterruptedException
{
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(300));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the element!!"+element.size()+"hi");
			
			//System.out.println(element.getText());
			if (element.size()!=0 )
				{
				System.out.println("Element appeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}
public void fluentWaitElementDisappear(WebDriver driver, final List<WebElement> element) throws InterruptedException {
	
	System.out.println("Checking for the element outside just inside fluent wait!!"+element.size()+"hi");

	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(120));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);
	System.out.println("Checking for the element outside in fluent wait!!"+element.size()+"hi");
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the element!!"+element.size()+"hi");
			System.out.println(element);
			//System.out.println(element.getText());
			if (element.size()==0 )
				{
				System.out.println("Element disappeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}

public void fluentWaitElementDisappearForRelease(WebDriver driver, final List<WebElement> element) throws InterruptedException {
	
	System.out.println("Checking for the element outside just inside fluent wait!!"+element.size()+"hi");

	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(1000));
	wait.withTimeout(Duration.ofSeconds(30));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	System.out.println("Checking for the element outside in fluent wait!!"+element.size()+"hi");
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the element!!"+element.size()+"hi");
			System.out.println(element);
			//System.out.println(element.getText());
			if (element.size()==0 )
				{
				System.out.println("Element disappeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}

public void fluentWaitTextAppear(WebDriver driver, WebElement element, String value) throws InterruptedException {
	explicitWaitVisibleForElement(driver, element);
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(120));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+value+"hi");
			
			System.out.println(element.getText()+element.toString()+"hello verifying");
			if (element.getText().contains(value))
				{
				System.out.println("text appeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}
public void fluentWaitTextAppearForLongTime(WebDriver driver, WebElement element, String value) throws InterruptedException {
	explicitWaitVisibleForElement(driver, element);
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(360));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+value+"hi");
			
			System.out.println(element.getText()+element.toString()+"hello verifying");
			if (element.getText().contains(value))
				{
				System.out.println("text appeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}
public void fluentWaitTextAppearOrElementDisappear(WebDriver driver, By element, String value) throws InterruptedException {
	
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(80));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking not for the text!!"+value+"hi");
			
			System.out.println(driver.findElement(element).getText()+element.toString()+"hello verifying"+"targetElement size"+driver.findElements(element).size());
			
			if (!(driver.findElement(element).getText().contains(value)||driver.findElements(element).size()==0))
				{
				System.out.println("text appeared or element disappeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}


public void fluentWaitTextDisappear(WebDriver driver, WebElement element, String value) throws InterruptedException {
	explicitWaitVisibleForElement(driver, element);
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(80));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking not for the text!!"+value+"hi");
			
			System.out.println(element.getText()+element.toString()+"hello verifying");
			
			if (!element.getText().contains(value))
				{
				System.out.println("successfully uploaded");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}
public void fluentWaitTextAppearWithOptions(WebDriver driver, WebElement element, List<String> values) throws InterruptedException {
	explicitWaitVisibleForElement(driver, element);
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(90));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+values.get(0)+"hi");
			System.out.println("Checking for the text!!"+values.get(1)+"hi");
			System.out.println(element.getText()+element.toString()+"hello verifying");
			if (element.getText().contains(values.get(0))||element.getText().contains(values.get(1)))
				{
				System.out.println("successfully uploaded");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}

//public void fluentWaitElementsDisappearAppear(WebDriver driver, By elementPath1,By elementPath2,String value) throws InterruptedException {
//	
//	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
//	wait.pollingEvery(Duration.ofMillis(500));
//	wait.withTimeout(Duration.ofSeconds(200));
//	wait.ignoring(NoSuchElementException.class);
//	wait.ignoring(StaleElementReferenceException.class);
//    
//	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
//		public Boolean apply(WebDriver arg0) {
//			if (driver.findElements(elementPath1).size()!=1||driver.findElement(elementPath2).getText().contains(value))
//				{
//				System.out.println("elements found"+driver.findElements(elementPath1).size()+"second"+driver.findElement(elementPath2).getText());
//				return true;
//			}
//			return false;
//		}
//	};
//	wait.until(function);
//}

public String compareDateWithCurrentGMTTime(WebDriver driver, WebElement element) throws InterruptedException, ParseException 
{
	SimpleDateFormat df=new SimpleDateFormat("MM/d/YYYY, H:m:s a");
	Date actualTime=df.parse(element.getText());
	Date expectedTime=df.parse(getCurrentGMTTime());
	String diff = "";
    long timeDiff = Math.abs(actualTime.getTime() - expectedTime.getTime());
   long differenceInMinutes=TimeUnit.MILLISECONDS.toMinutes(timeDiff);
   long differenceInSeconds=TimeUnit.MILLISECONDS.toSeconds(timeDiff);
    diff = String.format("%d hour(s) %d min(s)", TimeUnit.MILLISECONDS.toHours(timeDiff),
            TimeUnit.MILLISECONDS.toMinutes(timeDiff) - TimeUnit.HOURS.toMinutes(TimeUnit.MILLISECONDS.toHours(timeDiff)));
    System.out.println("difference"+diff);
    System.out.println("long in minutes"+differenceInMinutes);
    System.out.println("long in seconds"+differenceInSeconds);
    return diff;
}



public void fluentWaitValueAppear(WebDriver driver,final WebElement element, final String textValue) throws InterruptedException {
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(30));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+textValue+"hi");
			
			//System.out.println(element.getText());
			if (element.getAttribute("value").equalsIgnoreCase(textValue))
				{
				System.out.println("successfully entered");
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}

public void fluentWaitValueDisappear(WebDriver driver,final WebElement element, final String textValue) throws InterruptedException {
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(30));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+textValue+"hi");
			
			//System.out.println(element.getText());
			if(! (element.getAttribute("value").equalsIgnoreCase(textValue)))
				{
				System.out.println("successfully entered");
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}

public void fluentWaitAttributeValueAppear(WebDriver driver,final WebElement element,String attribute, final String textValue) throws InterruptedException {
	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(50));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);
    
	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Checking for the text!!"+textValue+"hi");
			
			System.out.println(element.getAttribute(attribute));
			if (element.getAttribute(attribute).contains(textValue))
				{
				System.out.println("successfully fetched"+attribute+"value"+element.getAttribute(attribute));
				return true;
			}
			return false;
		}
	};
	wait.until(function);

}
	public void uploadDocument(String filepath) throws AWTException, InterruptedException
	{
		try
		{
		Thread.sleep(2500);
		StringSelection selection=new StringSelection(filepath);
		System.out.println("filepath"+filepath);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);
		System.out.println("filepath after setContents"+filepath);
		Robot robo=new Robot();
		System.out.println("robo");
		robo.keyPress(KeyEvent.VK_CONTROL);
		System.out.println("robo1");
		robo.keyPress(KeyEvent.VK_V);
		System.out.println("robo2");
		robo.keyRelease(KeyEvent.VK_V);
		System.out.println("robo3");
		robo.keyRelease(KeyEvent.VK_CONTROL);
		System.out.println("robo4");
		robo.keyPress(KeyEvent.VK_ENTER);
		System.out.println("robo5");
		robo.keyRelease(KeyEvent.VK_ENTER);
		System.out.println("robo6");
		}
		catch(Exception e)
		{
			logger.info("Document is not uploaded"+e.getMessage());
			Assert.fail("Document is not uploaded");
		}
	}
	
	public boolean verifyTextDisplayedInGroupOfElements(WebDriver driver,List<WebElement> elements,WebElement e,String text) throws AWTException, InterruptedException
	{System.out.println("inside scroll view");
		scrollInToView(driver, e);
	//explicitWaitVisibleForElementList(driver, elements);
		System.out.println("outside loop");
		for(WebElement element:elements)
		{
			System.out.println("entered loop");
			if(element.getText().equalsIgnoreCase(text))
			{System.out.println("element found");
				return true;
					
			}
				
			}
		return false;
	}
	
	public boolean verifyTextDisplayedForAnElement(WebDriver driver,WebElement element,String text) throws AWTException, InterruptedException
	{
		explicitWaitVisibleForElement(driver, element);
		if(element.getText().equalsIgnoreCase(text))
			{
				return true;
					
			}
		else
			return false;
			
			}
	
	public boolean verifyElementExists(WebDriver driver,List<WebElement> element) throws  InterruptedException
	{
		explicitWaitVisibleForElementList(driver, element);
		if(element.size()!=0)
			{
				return true;
					
			}
		else
			return false;
			
			}
	public int randomNumberGenerator()
	{
		Random rand = new Random(); 
		 int pickedNumber = rand.nextInt(31) + 5;
		 return pickedNumber;
	}
	
	public void checkPageIsReady(WebDriver driver) {

		  JavascriptExecutor js = (JavascriptExecutor)driver;
		  //Initially bellow given if condition will check ready state of page.
		  if (js.executeScript("return document.readyState").toString().equals("complete")){ 
		   System.out.println("Page Is loaded.");
		   return; 
		  } 

		  //This loop will rotate for 25 times to check If page Is ready after every 1 second.
		  //You can replace your value with 25 If you wants to Increase or decrease wait time.
		  for (int i=0; i<25; i++){ 
		   try {
		    Thread.sleep(1000);
		    }catch (InterruptedException e) {} 
		   //To check page ready state.
		   if (js.executeScript("return document.readyState").toString().equals("complete")){ 
		    break; 
		   }   
		  }
		 }
	
	public void scrollInToView(WebDriver driver,WebElement e)
	{
		System.out.println("inside scroll in to view");
		((JavascriptExecutor) driver)
	     .executeScript("arguments[0].scrollIntoView(true);",e);
		System.out.println("scroll till last of page");
		}
	
	public void scrollInToBottomOfPage(WebDriver driver,WebElement e)
	{
		System.out.println("inside scroll in to bottom");
		((JavascriptExecutor) driver)
	     .executeScript("window.scrollTo(0, document.body.scrollHeight)");
		System.out.println("scroll till last of page");
		}
	
	public Boolean verifyTextDisplayedInElement(WebDriver driver,WebElement e,String text) throws InterruptedException
	{
		Boolean textDisplayed=false;
		explicitWaitVisibleForElement(driver, e);
		System.out.println("inside verify after explicit"+textDisplayed);
		if(e.getText().equalsIgnoreCase(text))
		{
			
			textDisplayed=true;
			System.out.println("inside verify if condition"+textDisplayed);
		}
		return textDisplayed;
		
	}
	public Boolean verifyBackGroundColorOfAnElement(WebDriver driver,WebElement e,String color) throws InterruptedException
	{
		Boolean textDisplayed=false;
		explicitWaitVisibleForElement(driver, e);
		System.out.println("inside verify background"+textDisplayed+"actual"+e.getCssValue("background-color"));
		System.out.println("result"+e.getCssValue("background-color").equalsIgnoreCase(color));
		System.out.println("system"+color);
		if(e.getCssValue("background-color").equalsIgnoreCase(color))
		{
			
			textDisplayed=true;
			System.out.println("inside verify if condition"+textDisplayed);
		}
		return textDisplayed;
	}
	
	
	public Point getLocationOfElement(WebDriver driver,WebElement updateMessageInNotification)
	{
		System.out.println(updateMessageInNotification+"Hello inside generic wrappers location");
		return updateMessageInNotification.getLocation();
		
		
	}
	
	public Rectangle getBttomRightOfScreen()
	{GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
    GraphicsDevice defaultScreen = ge.getDefaultScreenDevice();
    Rectangle rect = defaultScreen.getDefaultConfiguration().getBounds();
    int x = (int) rect.getMaxX();
    int y = (int) rect.getMaxY();
    return rect;
		
	}
	public Boolean verifyNonDisplayOfElement(WebDriver driver,List<WebElement> e)
	{
		Boolean flag=false;
		if(e.size()==0)
		{
			flag=true;
		}
		return flag;
	}
	
	public void sleep(WebDriver driver,int time) throws InterruptedException
	{
		Thread.sleep(time);
	}
	
	public void dragAndDropAnElement(WebDriver driver, WebElement sourceElement, WebElement destination)
			throws InterruptedException {
		System.out.println("drag and drop first");
		Actions action = new Actions(driver);
		if (sourceElement.isEnabled() && destination.isEnabled()) {
			action.dragAndDrop(sourceElement, destination).build().perform();
			System.out.println("is enabled");
		}
		System.out.println("drag and drop last");

	}

	public void dragAndDropUsingJavaScript(WebDriver driver,WebElement sourceElement,WebElement destination) throws InterruptedException
	{
		System.out.println("drag and drop first java");
		
		 String xto=Integer.toString(sourceElement.getLocation().x);
		    String yto=Integer.toString(sourceElement.getLocation().y);
		    ((JavascriptExecutor)driver).executeScript("function simulate(f,c,d,e){var b,a=null;for(b in eventMatchers)if(eventMatchers[b].test(c)){a=b;break}if(!a)return!1;document.createEvent?(b=document.createEvent(a),a==\"HTMLEvents\"?b.initEvent(c,!0,!0):b.initMouseEvent(c,!0,!0,document.defaultView,0,d,e,d,e,!1,!1,!1,!1,0,null),f.dispatchEvent(b)):(a=document.createEventObject(),a.detail=0,a.screenX=d,a.screenY=e,a.clientX=d,a.clientY=e,a.ctrlKey=!1,a.altKey=!1,a.shiftKey=!1,a.metaKey=!1,a.button=1,f.fireEvent(\"on\"+c,a));return!0} var eventMatchers={HTMLEvents:/^(?:load|unload|abort|error|select|change|submit|reset|focus|blur|resize|scroll)$/,MouseEvents:/^(?:click|dblclick|mouse(?:down|up|over|move|out))$/}; " +
		    "simulate(arguments[0],\"mousedown\",0,0); simulate(arguments[0],\"mousemove\",arguments[1],arguments[2]); simulate(arguments[0],\"mouseup\",arguments[1],arguments[2]); ",
		    sourceElement,xto,yto);
		
		System.out.println("drag and drop last java");
	}
	
	public void clickAndHoldAnElement(WebDriver driver,WebElement sourceElement,WebElement destination) throws InterruptedException
	{
		System.out.println("drag and drop first");
		
		Actions builder = new Actions(driver);
		builder.moveToElement(sourceElement).clickAndHold(sourceElement).build().perform();
		Thread.sleep(2000);
		//fluentWaitAttributeValueAppear(driver, destination, "class", "moving-active-color");
		builder.moveToElement(destination).release(destination).release(destination).build().perform();
		
		System.out.println("drag and drop last");
	}
	
	/*public void dragAndDropByOffset(WebDriver driver,WebElement sourceElement,WebElement destination) throws InterruptedException
	{
		System.out.println("drag and drop first");
		Point coordinates1 = destination.getLocation();
		Actions builder = new Actions(driver);
		builder.dragAndDropToOffset(sourceElement,coordinates1.getX(),coordinates1.getY()).moveToElement(destination).build().perform();
		Thread.sleep(2000);// add 2 sec wait
		//fluentWaitAttributeValueAppear(driver, destination, "class", "moving-active-color");
		builder.release(destination).build().perform();
		
		System.out.println("drag and drop last");
	}*/
	
	public void dragAndDropUsingRobot(WebDriver driver,WebElement sourceElement,WebElement destinationElement) throws InterruptedException, AWTException
	{
	System.out.println("robot first");
	
Point coordinates1 = sourceElement.getLocation();
	//scrollInToView(driver,destinationElement);
System.out.println(destinationElement.getTagName());
		
		 System.out.println("first"+coordinates1.getX()+"y"+ coordinates1.getY());
		
		Robot robot = new Robot();
		robot.setAutoDelay(1000);
		robot.mouseMove(coordinates1.getX(), coordinates1.getY());
		//builder.moveToElement(sourceElement).perform();
		Thread.sleep(1000);
		robot.mousePress(InputEvent.BUTTON1_MASK);
		Thread.sleep(1000);
		//builder.moveToElement(destinationElement).perform();
		Point coordinates2 = destinationElement.getLocation();
		Thread.sleep(1000);
		robot.mouseMove(coordinates2.getX(), coordinates2.getY());
		 System.out.println("sec"+coordinates2.getX()+"y"+ coordinates2.getY());
	Thread.sleep(1000);
	robot.mouseRelease(InputEvent.BUTTON1_MASK);
		Thread.sleep(2000);
		System.out.println("robot last");
		

  
    }
	
	public void dragAndDropUsingRobotAndMoveElement(WebDriver driver,WebElement sourceElement,WebElement destinationElement) throws InterruptedException, AWTException
	{
	System.out.println("robot first");
	Actions builder = new Actions(driver);
//Point coordinates1 = sourceElement.getLocation();
	//scrollInToView(driver,destinationElement);
//System.out.println(destinationElement.getTagName());
		
		// System.out.println("first"+coordinates1.getX()+"y"+ coordinates1.getY());
		
		Robot robot = new Robot();
		robot.setAutoDelay(1000);
		//robot.mouseMove(coordinates1.getX(), coordinates1.getY());
		builder.moveToElement(sourceElement).perform();
		Thread.sleep(1000);
		robot.mousePress(InputEvent.BUTTON1_MASK);
		Thread.sleep(1000);
		//builder.moveToElement(destinationElement).perform();
		Point coordinates2 = destinationElement.getLocation();
		Thread.sleep(1000);
		robot.mouseMove(coordinates2.getX(), coordinates2.getY());
		 System.out.println("sec"+coordinates2.getX()+"y"+ coordinates2.getY());
	Thread.sleep(1000);
	robot.mouseRelease(InputEvent.BUTTON1_MASK);
		Thread.sleep(2000);
		System.out.println("robot last");
	
    }
	
	public void moveToTargetElement(WebDriver driver,WebElement targetElement)
	{
		System.out.println("moved"+targetElement);
		Actions builder = new Actions(driver);	
		builder.moveToElement(targetElement).perform();
		System.out.println("successfully moved");
//		Thread.sleep(2000);
		
	}
	
	public void dragAndDropUsingLocatable(WebDriver driver,WebElement sourceElement,WebElement destinationElement) throws InterruptedException, AWTException
{	
		Robot robot = new Robot();
        Thread.sleep(2000);
		Locatable sourceLocation=(Locatable)sourceElement;
		Locatable destinationLocation=(Locatable)destinationElement;
		System.out.println("robot first");
		Point coordinates1 = sourceLocation.getCoordinates().inViewPort();
		System.out.println(destinationElement.getTagName());
		System.out.println("first"+coordinates1.getX()+"y"+ coordinates1.getY());
		robot.setAutoDelay(1000);
		robot.mouseMove(coordinates1.getX()+55, coordinates1.getY()+150);
		robot.mousePress(InputEvent.BUTTON1_MASK);
		Point coordinates2 = destinationLocation.getCoordinates().inViewPort();
		robot.mouseMove(coordinates2.getX()+55, coordinates2.getY()+150);
		System.out.println("sec"+coordinates2.getX()+"y"+ coordinates2.getY());
		robot.mouseRelease(InputEvent.BUTTON1_MASK);
		System.out.println("robot last");
		
		 }
	
	public void dragAndDropUsingLocatableAdd(WebDriver driver,WebElement source,WebElement destination) throws InterruptedException, AWTException
	{
	
	sleep(driver,2000);
    Locatable element = (Locatable)source;
    Point p= element.getCoordinates().inViewPort();
    int sourceX=p.getX()+40;
  	int sourceY=p.getY()+80;
    System.out.println("device X"+p.getX());
    System.out.println("device Y"+p.getY());
    Locatable elementTarget = (Locatable)destination;
    Point Target= elementTarget.getCoordinates().inViewPort();
    System.out.println("rule X"+Target.getX());
    System.out.println("rule Y"+Target.getY());
    int targetX=Target.getX()+40;
    int targetY=Target.getY()+80;
//50,0,100 does nothing
    //150-xerox
    //200-HP Laser Jet 2400
  Robot r = new Robot();
  r.mouseMove(sourceX, sourceY);
  Thread.sleep(3000);
   r.mousePress(KeyEvent.BUTTON1_MASK);
   //Thread.sleep(3000);
  System.out.println("mouse move");
  r. mouseMove(sourceX - (sourceX - targetX)/2, sourceY - (sourceY - targetY)/2);
  Thread.sleep(3000);
  System.out.println("second move");
   r.mouseMove(targetX, targetY);
   Thread.sleep(3000);
  System.out.println("Third move");
  r.mouseRelease(KeyEvent.BUTTON1_MASK);
  
  Thread.sleep(2000);
	}
	
	public void dragAndDropUsingLocatableAddForJobRuleMapping(WebDriver driver,WebElement source,WebElement destination) throws InterruptedException, AWTException
	{
	sleep(driver,2000);
    Locatable element = (Locatable)source;
    Point p= element.getCoordinates().inViewPort();
    int sourceX=p.getX()+55;
  	int sourceY=p.getY()+100;
    System.out.println("device X"+p.getX());
    System.out.println("device Y"+p.getY());
    Locatable elementTarget = (Locatable)destination;
    Point Target= elementTarget.getCoordinates().inViewPort();
    System.out.println("rule X"+Target.getX());
    System.out.println("rule Y"+Target.getY());
    int targetX=Target.getX()+75;
    int targetY=Target.getY()+125;
//50,0,100 does nothing
    //150-xerox
    //200-HP Laser Jet 2400
  Robot r = new Robot();
  Thread.sleep(3000);
  r.mouseMove(sourceX, sourceY);
  r.mousePress(KeyEvent.BUTTON1_MASK);
  System.out.println("mouse move");
 
  r. mouseMove(sourceX - (sourceX - targetX)/2, sourceY - (sourceY - targetY)/2);
  System.out.println("second move");
  
  r.mouseMove(targetX, targetY);
  System.out.println("Third move");
  
  r.mouseRelease(KeyEvent.BUTTON1_MASK);
	}
	
	public void dragAndDropUsingLocatableAddForAll(WebDriver driver,WebElement source,WebElement destination) throws InterruptedException, AWTException
	{
System.out.println("inside dragAndDrop");
    Locatable element = (Locatable)source;
    System.out.println("aftern locatable"+element);
    Point p= element.getCoordinates().inViewPort();
    System.out.println("device X"+p.getX());
    System.out.println("device Y"+p.getY());
    int sourceX=p.getX()+55;
    int sourceY=p.getY()+100;
    
    Locatable elementTarget = (Locatable)destination;
    Point Target= elementTarget.getCoordinates().inViewPort();
    System.out.println("rule X"+Target.getX());
    System.out.println("rule Y"+Target.getY());
    int targetX=Target.getX()+55;
    int targetY=Target.getY()+125;
//50,0,100 does nothing
    //150-xerox
    //200-HP Laser Jet 2400
  Robot r = new Robot();
  r.mouseMove(sourceX, sourceY);
  Thread.sleep(2000);
  r.mousePress(KeyEvent.BUTTON1_MASK);
  Thread.sleep(2000);
 r. mouseMove(sourceX - (sourceX - targetX)/2, sourceY - (sourceY - targetY)/2);
  r.mouseMove(targetX, targetY);
  r.mouseRelease(KeyEvent.BUTTON1_MASK);
	}
	
	public void openNewWindow() throws AWTException, InterruptedException
	{
		Thread.sleep(1000);
		System.out.println("Inside robo class");
		Robot robo=new Robot();
		robo.keyPress(KeyEvent.VK_CONTROL);
		System.out.println("CTRL pressed");
		robo.keyPress(KeyEvent.VK_N);
		System.out.println("N pressed");
		robo.keyRelease(KeyEvent.VK_N);
		robo.keyRelease(KeyEvent.VK_CONTROL);
		System.out.println("keys are pressed and released");
	}

	public void openApplicationInAnotherWindow(WebDriver driver) throws InterruptedException, AWTException
	{
	String oldWindowHandle=driver.getWindowHandle();
	java.util.Set<String> windows = driver.getWindowHandles();
	System.out.println("old"+driver.getWindowHandle());
	driver.manage().deleteAllCookies();
	System.out.println("clear cookies");
String a = "window.open('"+Hooks.UIBaseUrl+"', 'MyWindow1', 'toolbar=0,location=0,menubar=0,width=5000,height=5000');";
((JavascriptExecutor)driver).executeScript(a);
	((JavascriptExecutor)driver).executeScript("location.reload(true);");
	Thread.sleep(2000);
	System.out.println("clear cache");
	java.util.Set<String> otherWindow = driver.getWindowHandles();
	otherWindow.removeAll(windows);
	String otherSiteHandle = ((String)otherWindow.toArray()[0]);
System.out.println("new before"+otherSiteHandle);
driver.switchTo().window( otherSiteHandle);
	System.out.println("new"+otherSiteHandle);
	System.out.println("other window handle");
	
System.out.println("url"+Hooks.UIBaseUrl);
	
	 logger.info("Application is opened in another window");
		
	}

public void deleteDirectory(File file)
{
	System.out.println("inside deletedirectory"+file);
	File[] contents = file.listFiles();
    if (contents != null) {
        for (File f : contents) {
        	System.out.println("inside if in deletedirectory"+f);
            deleteDirectory(f);
        }
    }
    file.delete();
    }

	
	public void switchWindowHandles(WebDriver driver) throws InterruptedException
	{
		String parentWindow = driver.getWindowHandle();
		System.out.println("current window handle"+parentWindow);
		java.util.Set<String> handles =  driver.getWindowHandles();
		   for(String windowHandle : handles)
		       {
		       if(!windowHandle.equals(parentWindow))
		          {
		          driver.switchTo().window(windowHandle);
		          System.out.println("new window handle"+driver.getWindowHandle());
		          fluentWaitForSwitchWindow(driver,windowHandle);
		          System.out.println("new window handle after fluent wait for switching"+driver.getWindowHandle());
		          System.out.println("title of new window"+driver.getTitle());
		          }
		       }
		
	}
	
	public void fluentWaitForSwitchWindow(WebDriver driver,String windowHandle) throws InterruptedException {
		
		System.out.println("Checking for the window handle"+windowHandle);

		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withTimeout(Duration.ofSeconds(30));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(StaleElementReferenceException.class);
		//wait.ignoring(TimeoutException.class);
		System.out.println("Checking for the current window handle"+driver.getWindowHandle()+"hi");
	    
		Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
			public Boolean apply(WebDriver arg0) {
				System.out.println("Checking for the handle!!"+driver.getWindowHandle()+"hi");
				System.out.println("expected"+windowHandle);
					if(driver.getWindowHandle().equals(windowHandle))
					{
					System.out.println("Switching is completed");
					return true;
				}
				return false;
			}
		};
		wait.until(function);

	}
	
public void fluentWaitForMultipleWindows(WebDriver driver) throws InterruptedException {
		
		FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
		wait.pollingEvery(Duration.ofMillis(500));
		wait.withTimeout(Duration.ofSeconds(30));
		wait.ignoring(NoSuchElementException.class);
		wait.ignoring(StaleElementReferenceException.class);
		//wait.ignoring(TimeoutException.class);
		System.out.println("Checking for the current window handle size on entry in the fluentWait"+driver.getWindowHandles().size()+"hi");
	    
		Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
			public Boolean apply(WebDriver arg0) {
				System.out.println("Checking for the handles size!!"+driver.getWindowHandles().size()+"hi");
					if(driver.getWindowHandles().size()>1)
					{
					System.out.println("Multiple Windows are loaded");
					return true;
				}
				return false;
			}
		};
		wait.until(function);
	}

public String getContentOfPhysicalPDFFile(String pdfFile) throws InvalidPasswordException, IOException
{
	File f=new File(pdfFile);
	PDDocument document=PDDocument.load(f);
	PDFTextStripper pdfStripper=new PDFTextStripper();
	int count = document.getNumberOfPages();
	 pdfStripper.setStartPage(1);
	 pdfStripper.setEndPage(count);
	String text=pdfStripper.getText(document);
	System.out.println(text);
	 document.close();
	 System.out.println("physical pdf file read");
	 return text;
	
}
public String getContentOfWebPDFFile(WebDriver driver) throws InvalidPasswordException, IOException
{System.out.println("entered web in generic wrapper"+driver.getCurrentUrl());
String urlString=driver.getCurrentUrl();
URL url=new URL(urlString);
	System.out.println("url"+url);
	BufferedInputStream fileToParse =new BufferedInputStream(url.openStream());
	System.out.println("fileToParse"+fileToParse);
	PDDocument document=PDDocument.load(fileToParse);
	PDDocumentInformation info = document.getDocumentInformation();
	String title=info.getTitle();
	System.out.println(document+"PDDocument object");
	PDFTextStripper pdfStripper=new PDFTextStripper();
	System.out.println(document+"PDFTextStripper");
	 String text=pdfStripper.getText(document);
	System.out.println(text+"in web");
	return text;

	}

public String getTitleOfPDFDocument(String pdfFile) throws InvalidPasswordException, IOException
{
	File f=new File(pdfFile);
	PDDocument document=PDDocument.load(f);
	PDDocumentInformation info = document.getDocumentInformation();
	String title=info.getTitle();
	System.out.println(document+"PDDocument object");
	System.out.println("Title"+title);
	return title;
	
}

    public static Integer getNoOfPagesInPDFDocument(String pdfFile) throws InvalidPasswordException, IOException
    {
        File f=new File(pdfFile);
        PDDocument doc = PDDocument.load(f);
        return doc.getNumberOfPages();

    }

public String addMinutesToCurrentGMTTime()
{
	final Date currentTime = new Date();
	final SimpleDateFormat sdf =
	new SimpleDateFormat("MM/d/YYYY, H:m:s a");
	sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
	System.out.println("GMT time in add: " + sdf.format(currentTime));	
	 final long ONE_MINUTE_IN_MILLIS = 60000;
	    long curTimeInMs = currentTime.getTime();
	    Date afterAddingMins = new Date(curTimeInMs + (1 * ONE_MINUTE_IN_MILLIS));
	  sdf.format(afterAddingMins);
	    System.out.println("after adding minutes"+sdf.format(afterAddingMins));
	return sdf.format(afterAddingMins);
}


public String getCurrentGMTTime() throws ParseException
{
	final Date currentTime = new Date();
	final SimpleDateFormat sdf=new SimpleDateFormat("MM/d/YYYY, hh:mm:ss a");
	sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
	System.out.println("GMT time: " + sdf.format(currentTime));	
    System.out.println("before adding minutes"+sdf.format(currentTime));
	return sdf.format(currentTime);
}

    public static String getCurrentUTCDate()
    {
        String convertedDate=null;
        try {
            final Date currentTime = new Date();
            final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            sdf.setTimeZone(TimeZone.getTimeZone("UTC"));
            convertedDate=sdf.format(currentTime);
            System.out.println("UTC time: " + convertedDate);
            logger.info("Able to fetch current date in UTC - "+convertedDate);
        }
        catch(Exception e)
        {
            logger.info("Not able to fetch current date in UTC - "+e.getMessage());
        }

        return convertedDate;
    }

public HashMap<String, Integer> getDateDifference(String expectedStart,String actualStart)
{
	HashMap<String,Integer> differences=new HashMap<String,Integer>();
//	final String dateStart = "01/14/2012 09:29:58 AM";
//	  final String dateStop = "01/15/2012 10:31:48 PM";
	  final DateTimeFormatter format = DateTimeFormat.forPattern("MM/dd/yyyy, hh:mm:ss a");
	 System.out.println("actual start"+actualStart);
	 System.out.println("expected start"+expectedStart);
 final DateTime dt1 = format.parseDateTime(actualStart);
 final DateTime dt2 = format.parseDateTime(expectedStart);
differences.put("days", Days.daysBetween(dt1, dt2).getDays());
differences.put("hours",Hours.hoursBetween(dt1, dt2).getHours());
differences.put("minutes",Minutes.minutesBetween(dt1, dt2).getMinutes());
differences.put("seconds",Seconds.secondsBetween(dt1, dt2).getSeconds());
  System.out.print(Days.daysBetween(dt1, dt2).getDays() + " days, ");
 System.out.print(Hours.hoursBetween(dt1, dt2).getHours() % 24 + " hours, ");
 System.out.print(Minutes.minutesBetween(dt1, dt2).getMinutes() % 60 + " minutes, ");
 System.out.print(Seconds.secondsBetween(dt1, dt2).getSeconds() % 60 + " seconds.");
return differences;  	

}


public static String listSortingConvertingtoString(String[] arry){
	List<String> list = new ArrayList<String>();
	String value=null;
	 for (int i=0;i<arry.length;i++){
		  list.add(arry[i]);
	  }
	  Collections.sort(list);
	//value =list.toString().substring(1, list.toString().length()-1).replaceAll(" ","");		
	value =list.toString().substring(1, list.toString().length()-1);
	return value;
	
}

public List<String> gettingdevice_BackendCombinations(List<List<String>> devicesBackends)
{
try
{
for(List<String> deviceBackendList:devicesBackends)
{
	System.out.println("devices in List"+deviceBackendList);
	
	for(String listItem:deviceBackendList)
	{
		device_BackendName=device_BackendName+listItem+"|";
		System.out.println("device backend combination"+device_BackendName);
	}
	toRemove="|";
	device_BackendName=removeLastOccurenceOfAString(device_BackendName,toRemove);
	mappedDevices_BackendNames.add(device_BackendName);
	device_BackendName="";
}
mappedDevices_BackendNames.remove(0);
System.out.println("Backend Name"+mappedDevices_BackendNames+"size"+mappedDevices_BackendNames.size());
logger.info("Device and backend combinations -"+mappedDevices_BackendNames+" are fetched ");
}
catch(Exception e)
{
	logger.info("Device and backend combinations - are not fetched "+e.getMessage());
	Assert.fail("Device and backend combinations - are not fetched "+e.getMessage());
}
return mappedDevices_BackendNames;

}

public static String removeLastOccurenceOfAString(String targetString,String toRemove)
{String targetStringNew=null;
	 int idx = targetString.lastIndexOf(toRemove);
	 targetStringNew = targetString.substring(0, idx) + targetString.substring(idx+ toRemove.length());
     return targetStringNew;
}


public static String removeLastOccurenceOfAStringUsingStringBuild(String finalQuery,String toRemove)
{
	String targetString=null;
	StringBuilder strb=new StringBuilder(finalQuery);    
      int index= strb.lastIndexOf(toRemove);
   strb.replace(index,finalQuery.length()+index,"");    
targetString= strb.toString();
System.out.println("target string"+targetString);
     return targetString;
}
public void refreshBrowser(WebDriver driver) throws InterruptedException
{
	driver.navigate().refresh();
	sleep(driver,3000);
}

public String getJobNo(String jobIDInJobView)
{
	String jobNo=null;
	String[] parts = jobIDInJobView.split("-");
	jobNo=parts[1];	

	return jobNo;
}

public void fluentWaitElementAppear(WebDriver driver, final WebElement element) throws InterruptedException {



	FluentWait<WebDriver> wait = new FluentWait<WebDriver>(driver);
	wait.pollingEvery(Duration.ofMillis(500));
	wait.withTimeout(Duration.ofSeconds(80));
	wait.ignoring(NoSuchElementException.class);
	wait.ignoring(StaleElementReferenceException.class);
	//wait.ignoring(TimeoutException.class);

	Function<WebDriver, Boolean> function = new Function<WebDriver, Boolean>() {
		public Boolean apply(WebDriver arg0) {
			System.out.println("Fluent Wait checking for the object!!");
			if (element!=null )
			{
				System.out.println("Element appeared");
				return true;
			}
			return false;
		}
	};
	wait.until(function);
}

public static String dateFormatConversion(String Date) throws ParseException{
	    DateFormat originalFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
		DateFormat targetFormat = new SimpleDateFormat("MM/dd/yyyy HH:mm:ss");
		Date date = originalFormat.parse(Date);
		String formattedDate = targetFormat.format(date);
		System.out.println(formattedDate);	 		    
	    return formattedDate;
}


    public static String convertCurrentDateToAFormatAndAddDays(String days) throws ParseException{
        Date date = new Date();
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.add(Calendar.DATE, Integer.valueOf(days));
        date = c.getTime();
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.sss");
        System.out.println("Current Time in post is: " + dateFormat.format(date));
        return dateFormat.format(date);
    }
    public static Boolean verifyStringContainsAlphabetOrNot(String str) {
        Pattern pattern = Pattern.compile(".*[a-zA-Z]+.*");


        Matcher matcher = pattern.matcher(str);

        return matcher.matches();
    }


public LinkedHashMap<String,List<String>> deepCopyOfMaps(HashMap<String,List<String>> inputMap)
{
	LinkedHashMap<String,List<String>> newHashMap=new LinkedHashMap<String,List<String>>();
	for(Map.Entry<String,List<String>> entry:inputMap.entrySet())
	{
		newHashMap.put(entry.getKey(),entry.getValue());
	
	}
	System.out.println("output of deep copy"+newHashMap);
	return newHashMap;
	
}

	 public static Object deepClone(Object object) 
	 {
	     try {
	       ByteArrayOutputStream baos = new ByteArrayOutputStream();
	  
	       ObjectOutputStream oos = new ObjectOutputStream(baos);
	       oos.writeObject(object);
	       ObjectInputStream ois = new ObjectInputStream(new ByteArrayInputStream(baos.toByteArray()));
	       return ois.readObject();
	     }
	     catch (Exception e) {
	       	e.printStackTrace();
	         return null;
	    }
	 }
	 
	 
	 
	 public static  String verifyDisplayOfElement(WebDriver driver,WebElement element)
     {      
        
	  try {
		  return String.valueOf(element.isDisplayed());
	  }catch (Exception e) {
          return String.valueOf(false);
        }
     }
	 
	 
	 public static void selectElementFromList(WebDriver driver, WebElement element,String Value){
		
		 List<WebElement> values =element.findElements(By.tagName("li"));
		 System.out.println("size is"+values.size());
		 for (int i=0;i<values.size();i++){
			 String actualvalue = values.get(i).getText();
			 if (actualvalue.equalsIgnoreCase(Value)){
				 System.out.println("values is matched");
				 values.get(i).click();
				 break;
			 }
		 }
            
      }
	 
	 public void openNewTab(WebDriver driver) {
		
			driver.findElement(By.cssSelector("body")).sendKeys(Keys.CONTROL +"t");
			ArrayList<String> tabs = new ArrayList<String> (driver.getWindowHandles());
			driver.switchTo().window(tabs.get(0));
			}
	 
	 public void openNewBrowserWindowUsingJavaScript(WebDriver driver)
	 {
		 System.out.println("before Java script executor"+driver);
		 if (driver instanceof JavascriptExecutor) {
		        ((JavascriptExecutor)driver).executeScript("window.open();");
		        }
		 System.out.println("Java script executor"+driver);
	 }
	 
	 /*********************************SNMP*******************************************/
	 
	 public static void excelToNotepad(String FileName,String SheetName,String Tcid) throws FilloException, IOException{
			ExcelUtilities.getConnection(FileName);
			String query = ExcelUtilities.gettingQuery("rowset");
			query = query.replace("{sheetname}",SheetName).replace("{testcaseid}",Tcid);		
			List<String> simulatorip =ExcelUtilities.retrievingValues(query,"SimulatorIP");				
			System.out.println(simulatorip);
			for (int i=0;i<simulatorip.size();i++){
			String query1 = ExcelUtilities.gettingQuery("simulatorip");
			query1 = query1.replace("{sheetname}",SheetName).replace("{testcaseid}",Tcid).replace("{simulatorip}",simulatorip.get(i));
			Recordset recordset =ExcelUtilities.retrievingData(query1);
			FileWriter fileWriter = new FileWriter("\\\\"+simulatorip.get(i)+"\\SNMPData\\public.snmprec");
			BufferedWriter bufferedWriter = new BufferedWriter(fileWriter);
				//bufferedWriter.flush(); 	
	         while(recordset.next()){
				String Data =recordset.getField("PrinterOIDs").trim()+"|4|"+recordset.getField("BitData").trim();
				//System.out.println(Data);
				bufferedWriter.write(Data);
	            bufferedWriter.newLine();
			}
			
			bufferedWriter.close();
			
			}
			
		}
	 
	 /**
	   * SNMP Printer Updates	 
	   */
		 
		 public static List<String> snmpPrinterUpdation(List<String> Values){
			
			 String Model= Values.get(0);
			 String SNMPDeviceStatus =Values.get(1);
			 String SNMPPrinterStatus =Values.get(2);
			 String errorstatevalue =Values.get(3);
			 String expectedbit ="";
			 String state = null;		 
			 String hasalert = String.valueOf(false);
			 String haswarn = String.valueOf(false);
			 List<String> alertflag = new ArrayList<String>();
			 List<String> warnflag = new ArrayList<String>();
			 List<String> SNMPValues = new ArrayList<String>();

			 String alertflagdetails =null;
			 String warnflagdetails =null;

			

			 
			 if (SNMPDeviceStatus.equals("1") & SNMPPrinterStatus==""){
				  state = "3";
				  hasalert = String.valueOf(true);
				 			 
			 }else if(SNMPDeviceStatus.equals("2")){
				 if (SNMPPrinterStatus.matches("1|2|3|5")){
					 state = "1";			 
				 } else if(SNMPPrinterStatus.contains("4")) {
					 state = "4";
				 }		 
				 
			 }else if(SNMPDeviceStatus.equals("3")){
				 if (SNMPPrinterStatus.matches("1|2|3|5")){
					 state = "1";			 
				 } else if(SNMPPrinterStatus.contains("4")) {
					 state = "4";
				 }			
				 haswarn = String.valueOf(true);
						 
			 }else if(SNMPDeviceStatus.equals("4")& SNMPPrinterStatus==""){
				 state = "3";
				 hasalert = String.valueOf(true);
				 		 
			 }else if(SNMPDeviceStatus.equals("5")& SNMPPrinterStatus==""){
				 state = "3";			
					String[] bitvalues =errorstatevalue.split(":");
					for (int i=0; i<bitvalues.length;i++){
					String bit =Integer.toBinaryString(Integer.parseInt(bitvalues[i]));	
					while (bit.length() < 8) {
						bit = "0" + bit;
				     }	
					expectedbit = expectedbit + bit;
					System.out.println("bit after padding" + expectedbit);
					}				
					 for (int j=expectedbit.length()-1;j>=0;j--){					 
						 if (expectedbit.charAt(j)=='1'){						 
							 if (j==1 || j==3 || j==4 || j==5 || j==6 || j==7 || j==15){
								 hasalert = String.valueOf(true);						 
                        String data =DB_Statuses_Enum.getError(String.valueOf(j));
							alertflag.add(data);
							 
							 }else if (j==0 || j==2 || j==8 || j==9 || j==10 || j==11 || j==12 || j==13 || j==14){
								 haswarn = String.valueOf(true);
                        String data =DB_Statuses_Enum.getError(String.valueOf(j));
								 warnflag.add(data);
								 
							 } 
						 }
						
						 } 
					 if (hasalert.equalsIgnoreCase(String.valueOf(true))){
					 alertflagdetails=alertflag.toString(); 
					 }
					 if (haswarn.equalsIgnoreCase(String.valueOf(true))){
					 warnflagdetails = warnflag.toString();
					 }	 
					 			 
			 }			 
			 SNMPValues.add(Model);
			 SNMPValues.add(state);
			 SNMPValues.add(hasalert);
			 SNMPValues.add(alertflagdetails);
			 SNMPValues.add(haswarn);
			 SNMPValues.add(warnflagdetails);
			 //hasSystem.out.println("SNMP Updation expected List" + SNMPValues);
			return SNMPValues;
			 
		 }
	public static String dateConversion(String date) throws ParseException
	{
		try
		{
			if (!date.contains(".")){
				date = date +".000";
			}

			String[] dateArray=date.split("\\.");
			while(dateArray[1].length()<3)
			{
				dateArray[1]=dateArray[1].concat("0");
			}
			date=dateArray[0]+"."+dateArray[1];
			logger.info("Zeroes have been appended with the date - "+date);
		}
		catch(Exception e)
		{
			logger.info("Zeroes have not been appended with the date - "+date);
			Assert.fail("Zeroes have not been appended with the date - "+date);
		}
		return date;
	}


	public String getCurrentUTCTime() throws ParseException
	{
		final Date currentDateTime = new Date();
		final SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-mm-dd hh:mm:ss.SSS");
		dateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
		System.out.println("GMT time: " + dateFormat.format(currentDateTime));
		return dateFormat.format(currentDateTime);
	}
	//My Methods
	public void slidebar(WebDriver driver) throws InterruptedException {
		
		Thread.sleep(2000);
	     WebElement slider = driver.findElement(By.xpath(".//span[@class='ui-slider-handle ui-state-default ui-corner-all']"));
		
	     System.out.println("elemnt"+ slider);
	     Actions action = new Actions(driver);
		action.click().dragAndDropBy(slider, 300, 0).build().perform();
}
	
	public  void captureScreenShot(WebDriver driver) throws Exception {

	    String screenshot_name = System.currentTimeMillis() + ".png";
	    Screenshot fpScreenshot = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver);
	    ImageIO.write(fpScreenshot.getImage(),"PNG",new File("C://D-Drive/ScreenShots/"+screenshot_name));
	    
	    
	}


	public  void writeDocument() throws Exception {
		XWPFDocument docx = new XWPFDocument();
        XWPFRun run = docx.createParagraph().createRun();
        FileOutputStream out = new FileOutputStream("C://D-Drive/ScreenShots/doc.docx");
        File[] listOfFiles = new File("C://D-Drive/ScreenShots/").listFiles();
        System.out.println("length"+listOfFiles.length);
        for (int i=0;i<listOfFiles.length;i++) {
        System.out.println("filename"+"C://D-Drive/ScreenShots/"+listOfFiles[i].getName());
        InputStream pic = new FileInputStream("C://D-Drive/ScreenShots/"+listOfFiles[i].getName());
        run.addBreak();
        run.addPicture(pic, XWPFDocument.PICTURE_TYPE_PNG,"image"+i , Units.toEMU(350), Units.toEMU(350));
        pic.close();
        //listOfFiles[i].delete();
        }
         

        docx.write(out);
        out.flush();
        out.close();
        docx.close();
       
    } 
	
	
	/***
	 * 
	 * Mobile
	 */
	
/*	public static boolean CleanAndInvokeApplication(WebDriver driver,String platform, String applicationName) throws Exception {


		if (!(platform.equalsIgnoreCase("iOS"))) { 

			Map<String, Object> params1 = new HashMap<>();
			((JavascriptExecutor) driver).executeScript("mobile:handset:ready", params1);

			try{
				Map<String, Object> params2 = new HashMap<>();
				params2.put("name", applicationName);

				((RemoteWebDriver)driver).executeScript("mobile:application:clean", params2);

				Thread.sleep(2000);

				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);
				((RemoteWebDriver)driver).executeScript("mobile:application:open", params3);

				Thread.sleep(5000);
				switchToContext("NATIVE_APP",driver);	
				Thread.sleep(5000);

				WebElement preDefEnvWebElmnt = driver.findElement(By.xpath("//*[@text='Pick an env from list']"));			
				if (preDefEnvWebElmnt.isDisplayed()) {
					//takescreenshot(element, "");
					preDefEnvWebElmnt.click();
					Thread.sleep(1000);
					driver.findElement(By.xpath("//android.widget.CheckedTextView[@text = 'ITSQA5']")).click();	
					Thread.sleep(2000);
					keySequence(element,"BACK");			
					Thread.sleep(1000);				
				}
				takescreenshot(element, "");
				driver.findElement(By.xpath("//android.widget.TextView[@text='Skip']")).click();
				return true;

			}
			catch(Exception e)
			{
				System.out.println(e);
				return false;
			}
		} else {
			if (applicationName.equalsIgnoreCase("MyRogers")) {

				//clearCache_iOS (element, applicationName);
				Thread.sleep(2000);

				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);

				((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);
				Thread.sleep(2000);
				((RemoteWebDriver)driver).executeScript("mobile:application:open", params3);

				Thread.sleep(5000);
				
					driver.findElement(By.xpath("//*[@label='OK']")).click();
					Thread.sleep(1000);

				driver.findElement(By.xpath("//*[@label='-ITSQA5']")).click();
				scrollToFindText_iOS (element, "Prod");
				driver.findElement(By.xpath("//*[@value='Prod']")).click();
				//takescreenshot(element, "");
				driver.findElement(By.xpath("//*[@label='GO!']")).click();
				//driver.findElement(By.xpath("//*[@label='Skip']")).click();

			} else if (applicationName.equalsIgnoreCase("My Account[WOW]")) {
				String sce=GetRunTimedata("Scenario_Name");
				//clearCache_iOS (element, applicationName);
				if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {
				if (sce.equalsIgnoreCase("WoW.Facebook.login")) {
					clearSafariCache(element, applicationName);
				}
				Thread.sleep(2000);

				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);

				try{((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);}
				catch(Exception e){
					System.out.println("");
				}
				Thread.sleep(2000);
				((RemoteWebDriver)driver).executeScript("mobile:application:open", params3);

				Thread.sleep(5000);
				//scrollToFindText_iOS (element, "Prod");
				//driver.findElement(By.xpath("//*[@label='-ITSQA5']")).click();
				driver.findElement(By.name("-ITSQA5")).click();
				//takescreenshot(element, "");
				driver.findElement(By.xpath("//*[@label='GO!']")).click();
				//driver.findElement(By.xpath("//*[@label='Close']")).click();				

			}else if (applicationName.equalsIgnoreCase("My Account")) {
				String sce=GetRunTimedata("Scenario_Name");
				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);
				//clearCache_iOS (element, applicationName);
				//((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);
				switchToContext("NATIVE_APP",driver);
				if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {
				if (sce.equalsIgnoreCase("WoW.Facebook.login")) {
					clearSafariCache(driver, applicationName);
				}
				Thread.sleep(2000);

				params3 = new HashMap<>();

				params3.put("name", applicationName);

				try{((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);}
				catch(Exception e)
				{System.out.println();}
				//Thread.sleep(2000);
				((RemoteWebDriver)driver).executeScript("mobile:application:open", params3);
			}
			
			else if (applicationName.equalsIgnoreCase("Mon compte")) {
				String sce=GetRunTimedata("Scenario_Name");
				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);
				//clearCache_iOS (element, applicationName);
				//((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);
				switchToContext("NATIVE_APP",driver);
				if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {
				if (sce.equalsIgnoreCase("WoW.Facebook.login")) {
					clearSafariCache(driver, applicationName);
				}
				Thread.sleep(2000);

				params3 = new HashMap<>();

				params3.put("name", applicationName);

				try{
					((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);}
				catch(Exception e)
				{
					System.out.println();}
				//Thread.sleep(2000);
				((RemoteWebDriver)driver).executeScript("mobile:application:open", params3);
			}


		}
		return true;


	}
*/
	
/*	public static boolean clearSafariCache(WebDriver driver,String data) throws InterruptedException{

		try{
			
			HashMap<String, Object> params = new HashMap();
			String osVer;
			switchToContext("NATIVE_APP",driver);
			//get os version:
			params.put("property", "osVersion");
			osVer = (String) ((JavascriptExecutor) driver).executeScript("mobile:handset:info", params);
			//Launch Settings Application on it's main page
			params.clear();
			params.put("name", "Settings");
			try {
				((JavascriptExecutor) driver).executeScript("mobile:application:close", params);
			} catch (Exception e) {}
			((JavascriptExecutor) driver).executeScript("mobile:application:open", params);
			Thread.sleep(1000);
			//Scroll to Top
			params.clear();
			Perfecto.load(new FileInputStream(new File(System
					.getProperty("user.dir")
					+ "//PerfectoProperties.properties")));
			
			String model = Perfecto.getProperty("model").trim().toLowerCase();
			
			if (model.trim().contains("ipad"))
			{
				Map<String, Object> params5 = new HashMap<>();
				params5.put("location", "440,204");
				params5.put("operation", "down");
			 ((JavascriptExecutor) driver).executeScript("mobile:touch:tap", params5);
				
				Map<String, Object> params6 = new HashMap<>();
				List<String> coordinates6 = new ArrayList<>();
				coordinates6.add("436,404");
				coordinates6.add("436,684");
				params6.put("location", coordinates6);
				params6.put("auxiliary", "notap");
				 ((JavascriptExecutor) driver).executeScript("mobile:touch:drag", params6);
				
				Map<String, Object> params7 = new HashMap<>();
				List<String> coordinates7 = new ArrayList<>();
				coordinates7.add("468,862");
				params7.put("location", coordinates7);
				params7.put("auxiliary", "notap");
				((JavascriptExecutor) driver).executeScript("mobile:touch:drag", params7);
				
				Map<String, Object> params8 = new HashMap<>();
				params8.put("location", "468,862");
				params8.put("operation", "up");
			((JavascriptExecutor) driver).executeScript("mobile:touch:tap", params8);
			}
			else
				
			{
				params.put("location", "45%,1%");
			
			((JavascriptExecutor) driver).executeScript("mobile:touch:tap", params);
				
			}
			
			Thread.sleep(1000);
			
		
			Thread.sleep(1000);
			//click Safari:
			params.clear();

			driver.findElement(By.xpath("//UIASearchBar")).clear();
			driver.findElement(By.xpath("//UIASearchBar")).sendKeys("Safari");
			
			driver.findElement(By.xpath(" //*[@label='Safari Suggestions']")).click();
			//swipe to bottom:
			params.clear();
			if (model.trim().contains("ipad"))
			{
				
				driver.findElement(By.xpath("//*[@label=\"Hide keyboard\"]")).click();
				scrollToFindText(By.xpath("//*[@value='Clear History and Website Data']"),"Clear History and Website Data");
				
				Thread.sleep(1000);
				driver.findElement(By.xpath("//*[@value='Clear History and Website Data']")).isDisplayed();
				driver.findElement(By.xpath("//*[@value='Clear History and Website Data']")).click();
	 			Thread.sleep(1000);
				driver.findElement(By.xpath("//*[@label='Clear']")).click();
				Thread.sleep(1000);
				driver.findElement(By.xpath("//*[@label='Settings']")).click();
				

			}
			else{
				
			params.put("start", "50%,90%");
			params.put("end", "50%,10%");
			for (int i=0;i<3;i++){
				((JavascriptExecutor) driver).executeScript("mobile:touch:swipe", params);
			}
			
			//clear Cache
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@value='Clear History and Website Data']")).isDisplayed();
			driver.findElement(By.xpath("//*[@value='Clear History and Website Data']")).click();
 			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@label='Clear History and Website Data']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@label='Settings']")).click();
			}
			switchToContext("WEBVIEW",driver);
			return true;
		} catch (Exception e) {
			try {

				driver.findElement(By.xpath("//*[@label='Settings']")).click();
				switchToContext("WEBVIEW",driver);
				return true;
			}catch (Exception e1 ) {  return false;}}

	}*/


	
	public static void switchToContext (String context,WebDriver driver) {
		RemoteExecuteMethod executeMethod = new RemoteExecuteMethod((RemoteWebDriver)driver);
		Map<String,String> params = new HashMap<String,String>();
		params.put("name", context);
		executeMethod.execute(DriverCommand.SWITCH_TO_CONTEXT, params);
	}


/*	public static boolean DevicesetUp(WebDriver driver, String data) throws Exception

	{   
		try{
			Perfecto.load(new FileInputStream(new File(System.getProperty("user.dir")+"//PerfectoProperties.properties")));
			String browserName="mobileOS";
			DesiredCapabilities capabilities = new DesiredCapabilities(browserName, "", Platform.ANY);
			System.setProperty("os", Perfecto.getProperty("OS"));
			System.setProperty("os_version", Perfecto.getProperty("os_version")); 
			System.setProperty("manufacturer", Perfecto.getProperty("manufacturer"));
			System.setProperty("model",Perfecto.getProperty("model"));  
			System.setProperty("perfectoUserName", Perfecto.getProperty("perfectoUserName"));
			System.setProperty("perfectoPassword", Perfecto.getProperty("perfectoPassword"));
			System.setProperty("deviceName", Perfecto.getProperty("DeviceName"));

			capabilities.setCapability("user", Perfecto.getProperty("perfectoUserName"));
			capabilities.setCapability("password",  Perfecto.getProperty("perfectoPassword") );

			capabilities.setCapability("platformVersion", Perfecto.getProperty("os_version"));
			capabilities.setCapability("manufacturer",Perfecto.getProperty("manufacturer"));
			capabilities.setCapability("model",Perfecto.getProperty("model"));
			capabilities.setCapability("deviceName", Perfecto.getProperty("DeviceName"));			
			capabilities.setCapability("platformName", Perfecto.getProperty("OS"));
			String host=Perfecto.getProperty("host");
			// Call this method if you want the script to share the devices with the Perfecto Lab plugin.
			PerfectoLabUtils.setExecutionIdCapability(capabilities, host);

			capabilities.setCapability("user", Perfecto.getProperty("perfectoUserName"));
			capabilities.setCapability("password",  Perfecto.getProperty("perfectoPassword") );			

			// Call this method if you want the script to share the devices with the Perfecto Lab plugin.
			PerfectoLabUtils.setExecutionIdCapability(capabilities, host);

			//driver = new RemoteWebDriver(new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);
			androidDriver = new AndroidDriver(new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);
			driver = androidDriver;
			driver = new IOSDriver (new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);


			driver.manage().timeouts().implicitlyWait(90, TimeUnit.SECONDS);
			driver.get(data);			

			//to assign folder for screenshots
			try
			{
				loadPropertyFile(System.getProperty("user.dir") + File.separator + "PerfectoProperties.properties");        

			} catch (FileNotFoundException realCause)
			{
				Assert.fail("Unable to load file!", realCause);
			} catch (IOException realCause)
			{
				Assert.fail("Unable to load file!", realCause);
			}
//			String sce=GetRunTimedata("Scenario_Name");
//			Date now = new Date(); 
//			String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
//			AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+Perfecto.getProperty("OS")+"_"+"_"+curTime+"/");
//			AddRunTimeData("PDFFolderName",props.getProperty("PDFLocation")+"\\"+sce+"\\");

			String applicationName = data;

			CleanAndInvokeApplication (driver,props.getProperty("OS"), applicationName);

			return true;
		}
		catch(Exception e)
		{
			System.out.println(e);
			return false;
		}
	}*/
	

	
}

		
	 
 	
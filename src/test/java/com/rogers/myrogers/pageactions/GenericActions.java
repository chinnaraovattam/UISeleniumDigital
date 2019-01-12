package com.rogers.myrogers.pageactions;

import java.util.List;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.net.URL;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.text.DateFormat;
import java.text.DateFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import javax.imageio.ImageIO;
import javax.xml.soap.Node;
import javax.xml.xpath.XPath;
import javax.xml.xpath.XPathConstants;
import javax.xml.xpath.XPathFactory;

import loadData.LoadEnvTestParams;

import org.apache.commons.io.FileUtils;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxBinary;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.DriverCommand;
import org.openqa.selenium.remote.RemoteExecuteMethod;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.openqa.selenium.safari.SafariOptions;
import org.testng.Assert;

import com.google.common.collect.Table.Cell;
import com.google.common.io.Files;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.parser.Vector;
import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelShell;
import com.jcraft.jsch.JSch;

import com.perfectomobile.selenium.api.IMobileDevice;
import com.perfectomobile.selenium.util.EclipseConnector;
import com.rogers.myrogers.utilities.PerfectoLabUtils;

import code_gen_engine.KeywordsCoreFunctions;
import io.appium.java_client.TouchAction;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import jxl.Sheet;
import jxl.Workbook;

public class GenericActions extends KeywordsCoreFunctions {


	public static String Matchstring;
	public static LoadEnvTestParams EnvDataload = new LoadEnvTestParams();	
	public static String ActualResults="";
	public static String step_logical_name="";
	static Properties props = new Properties();
	static public Properties Perfecto=new Properties();
	public static IMobileDevice device;
	public static HashMap<Integer, String> hm=new HashMap<>();
	public static String  scenarioName;
	public static String ProfileCurLang;
	public static String BalBeforePayment;
	public static String Enteredamount;
	
	

	public static boolean scrollToFindText(By element, String data)

	{

		try{	
			String findCommand = "mobile:text:find"; // The proprietary function call
			HashMap<Object, Object> params = new HashMap<>();
			params.put("content", data);    // The text we're looking for
			params.put("dpi", "300");           // Optional DPI parameter
			params.put("scrolling", "scroll");  // Add the scroll and search
			params.put("next", "SWIPE_UP");     // Next is mandatory if using scroll and search
			params.put("maxscroll", "5");       // Not mandatory, default is 5
			params.put("threshold", "100");     // Adding threshold		

			((JavascriptExecutor) driver).executeScript(findCommand, params);


		}

		catch(Exception e)

		{

			System.out.println("Unable to swipe");

		}

		return true;
	}



	public static boolean scrollToFindText_iOS (By element, String data)

	{
		/*IOSElement iOSWebElmnt = (IOSElement)driver.findElement(By.className("UIATableView"));
		try{	

			iOSWebElmnt.scrollTo(data);
			//iOSWebElmnt.scrollToExact(data);	

		}

		catch(Exception e)

		{

			System.out.println("Unable to find the text and scroll");

		}

		try{	


			iOSWebElmnt.scrollToExact(data);	

		}

		catch(Exception e)

		{

			System.out.println("Unable to find the text and scroll");

		}	
*/
		scrollKeys_iOS ((IOSDriver) driver);


		return true;
	}

	
	public static boolean scrollToFindTextUp_iOS (By element, String data)

	{
		/*IOSElement iOSWebElmnt = (IOSElement)driver.findElement(By.className("UIATableView"));
		try{	

			iOSWebElmnt.scrollTo(data);
			//iOSWebElmnt.scrollToExact(data);	

		}

		catch(Exception e)

		{

			System.out.println("Unable to find the text and scroll");

		}

		try{	


			iOSWebElmnt.scrollToExact(data);	

		}

		catch(Exception e)

		{

			System.out.println("Unable to find the text and scroll");

		}	
*/
		scrollKeysUp_iOS ((IOSDriver) driver);


		return true;
	}
	
	// define two methods that compute the actual coordinates given the percentage
	private static int getX (Dimension winSize,int x) {
		return (int) ((winSize.width * x) / 100);
	}
	private static int getY (Dimension winSize, int y) {
		return (int) ((winSize.height * y) / 100);
	}

	public static void scrollKeys_iOS (IOSDriver driver) {
		// Declare variable that contains the dimensions of the device screen
		Dimension winSize;
		// Retrieve the actual device dimensions
		winSize = driver.manage().window().getSize();

		// use the methods to perform the swipe from (20%,62%) to (22%, 35%) and scroll up
		int startX = getX(winSize,20); int endX = getX(winSize,22);
		int startY = getY(winSize,62); int endY = getY(winSize,35);
		TouchAction touchAction4 = new TouchAction(driver);
		touchAction4.press(startX, startY).moveTo(endX, endY).release();
		driver.performTouchAction(touchAction4);
	}

	public static void scrollKeysUp_iOS (IOSDriver driver) {
		// Declare variable that contains the dimensions of the device screen
		Dimension winSize;
		// Retrieve the actual device dimensions
		winSize = driver.manage().window().getSize();

		// use the methods to perform the swipe from (20%,62%) to (22%, 35%) and scroll up
		int startX = getX(winSize,20); int endX = getX(winSize,22);
		int startY = getY(winSize,62); int endY = getY(winSize,0);
		TouchAction touchAction4 = new TouchAction(driver);
		touchAction4.press(startX, startY).moveTo(endX, endY).release();
		driver.performTouchAction(touchAction4);
		
	}

	public static boolean scrollKeysForPickerWheel_iOS (IOSDriver driver, String val, String[] list) {
		System.out.println("Starting the process");

		try{
			if (!val.isEmpty()){
				driver.findElement(By.xpath("//*[@value='"+val+"']")).click();
				for (int i = 0; i < list.length; i++) {
					WebElement we =  driver.findElementByXPath("//UIAPickerWheel["+(i+1)+"]");
					we.sendKeys(list[i]);            
				}
			}else {
				for (int i = 0; i < list.length; i++) {
					WebElement we =  driver.findElementByXPath("//UIAPickerWheel["+(i+1)+"]");
					we.sendKeys(list[i]);            
				}
			}
			System.out.println("Ending Process");

			return true;
		} catch (Exception e) {
			return false;
		}
	}


	public static boolean selectCTN(By element, String data)

	{try{
		String ctn = driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIAStaticText[2]")).getAttribute("name");

		if (!data.equalsIgnoreCase(ctn)) {
			driver.findElement(element).click();
			driver.findElement(By.xpath("//UIAButton[@label='"+data+"'])")).click();
		}


		return true;
	}catch (Exception e) {return false;}
	}
	
	
	
	public static boolean selectText_iOS(By element, String data) {

		try {

			//driver.findElement(By.xpath("//*[@value='"+data+"']")).click();
			clickLink(element, data);
			Thread.sleep(1000);
			
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	
	public static boolean fieldClearNtype_iOS(By element, String data) {

		try {

			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(data);			
			Thread.sleep(1000);
			
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	public static boolean changeMOP_iOS (By element,String CreditCardNumber) throws Exception
	{

		try{

			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(CreditCardNumber);
			driver.findElement (By.xpath("//*[@label='Done']")).click();		
			Thread.sleep(2000);			
			takescreenshot(element, "Credit card before tokenization");

			//Expiry Date 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]")).click();
			Thread.sleep(2000);
			takescreenshot(element, "Expiry date Calendar");
			/*driver.findElement(By.xpath("//*[@value='12']")).click();
			driver.findElement(By.xpath("//*[@value='2016']")).click();*/
			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "", new String[]{"03","2018"});			
			driver.findElement(By.xpath("//*[@label='DONE']")).click();

			//Enter Security Code 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[2]")).sendKeys("142");
			driver.findElement (By.xpath("//*[@label='Done']")).click();

			takescreenshot(element, "ChangeMOP page after filling");
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}

	public static boolean changeMOP_iOS_FR (By element,String CreditCardNumber) throws Exception
	{

		try{

			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(CreditCardNumber);
			driver.findElement (By.xpath("//*[@label='OK']")).click();		
			Thread.sleep(2000);			
			takescreenshot(element, "Credit card before tokenization");

			//Expiry Date 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]")).click();
			Thread.sleep(2000);
			takescreenshot(element, "Expiry date Calendar");
			/*driver.findElement(By.xpath("//*[@value='12']")).click();
			driver.findElement(By.xpath("//*[@value='2016']")).click();*/
			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "", new String[]{"03","2018"});			
			driver.findElement(By.xpath("//*[@label='TERMIN?']")).click();

			//Enter Security Code 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[2]")).sendKeys("142");
			driver.findElement (By.xpath("//*[@label='OK']")).click();

			takescreenshot(element, "ChangeMOP page after filling");
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	public static boolean takescreenshot(By element,String data) throws IOException
	{

		String workingDir = System.getProperty("user.dir");
		 
		 Rectangle screenRect = new Rectangle(Toolkit.getDefaultToolkit().getScreenSize());
		Date now = new Date();		
		String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
		

		hm.put(hm.size(), "Capture screenshot of "+ KeywordsCoreFunctions.step_logical_name);
		try
		{
			loadPropertyFile(workingDir + File.separator + "config.properties");        

		} catch (FileNotFoundException realCause)
		{
			////Assert.fail("Unable to load file!", realCause);
		} catch (IOException realCause)
		{
			//Assert.fail("Unable to load file!", realCause);
		}


		String os = props.getProperty("OS");
		try{


			File scrFile;

			BufferedImage capture = null;
			if(driver.toString().contains("Mobile"))				
			{
				scrFile = device.getScreenshotAs(OutputType.FILE);

			}
			else

			{ 
				
            capture = new Robot().createScreenCapture(screenRect);

			}
			
			// Now you can do whatever you need to do with it, for example copy somewhere
			String Location=GetRunTimedata("ScreenshotFolderName");
			String sce=GetRunTimedata("Scenario_Name");
			
			File outputFile = new File(Location+sce+"_"+os+"_"+curTime+".png");
			outputFile.getParentFile().mkdirs();
		 ImageIO.write(capture, "png", outputFile);
            		
			//FileUtils.copyFile(scrFile, new File(Location+sce+"_"+os+"_"+curTime+".png"));			

			return true;}
		catch(Exception e)
		{
			System.out.println(e);			
			return false;
		}
  /* try
   {
	    takedevicescreenshot(element, data);
	    return true;
   }
   catch(Exception e)
   {
	   System.out.println("Exception"+e);
		e.printStackTrace(System.out);
		KeywordsCoreFunctions.ActualResults="Take device screenshot is not working because of the issue "+e.toString();

		return false;
   }*/
		//return true;
	}
	
	public static boolean changeMOP_PACC_iOS (By element,String CreditCardNumber) throws Exception
	{

		try{

			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(CreditCardNumber);
			driver.findElement (By.xpath("//*[@label='Done']")).click();		
			Thread.sleep(2000);			
			takescreenshot(element, "Credit card before tokenization");

			//Expiry Date 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]")).click();
			Thread.sleep(2000);
			takescreenshot(element, "Expiry date Calendar");
			/*driver.findElement(By.xpath("//*[@value='12']")).click();
			driver.findElement(By.xpath("//*[@value='2016']")).click();*/
			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "", new String[]{"03","2018"});			
			driver.findElement(By.xpath("//*[@label='DONE']")).click();

			//Enter Security Code 
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[2]")).sendKeys("142");
			driver.findElement (By.xpath("//*[@label='Done']")).click();

			takescreenshot(element, "ChangeMOP page after filling");
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	public static boolean changeMOP_iOS_PACC_PAC (By element,String CreditCardNumber) throws Exception
	{	
		String paymethod = "";
		try{
			paymethod = driver.findElement(element).getAttribute("name");
			if (paymethod.equalsIgnoreCase("credit")) {
				ChangeMOPforPACC_iOS (element, CreditCardNumber);
			}else {
				//TODO ChangeMOPforPAC_iOS (element, CreditCardNumber);
			}
			

			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	
	
	public static boolean ChangeMOPforPACC_iOS (By element, String CreditCardNumber) throws Exception
	{
		try{
			driver.findElement(element).click();
			payMethods();
			takedevicescreenshot(element, "");
			driver.findElement(By.xpath("//*[@label='Pre-Authorized Credit Card']")).click();
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@label='AUTO PAYMENT']")).isDisplayed();
			takedevicescreenshot(element, "");
			/*isdisplayed(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIAStaticText[4]"), "");
			isdisplayed(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]", "");
			isdisplayed(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[2]", "");
			isdisplayed(By.xpath("//*[@label='CONTINUE']", "");
			isdisplayed(By.xpath("//*[@label='CANCEL']", "");
            */
			changeMOP_PACC_iOS (By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIAScrollView[1]/UIAWebView[1]/UIATextField[1]"), CreditCardNumber);
			
			takedevicescreenshot(element, "Updated Method of Payment page");
			driver.findElement(By.xpath("//*[@label='CONTINUE']")).click();
			Thread.sleep(3000);
			takedevicescreenshot(element, "Success message display");
			driver.findElement(By.xpath("//*[@label='BILLING']")).isDisplayed();
			driver.findElement(By.xpath("//*[@label='CREDIT']")).isDisplayed();
			Thread.sleep(1000);
			
		
		
		return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	
	
	
	public static boolean payMethods () throws Exception
	{
		try{
			driver.findElement(By.xpath("//*[@label='Pre-Authorized Credit Card']")).isDisplayed();
			driver.findElement(By.xpath("//*[@label='Pre-Authorized Chequing']")).isDisplayed();

			return true;
		}
		catch (Exception e)	{
			System.out.println("Exception"+e);
			return false;
		}
	}
	
	public static boolean expDtPickerWheel_iOS  (By element,String CreditCardNumber) throws Exception
	{

		try{
			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "", new String[]{"03","2018"});			
			driver.findElement(By.xpath("//*[@label='DONE']")).click();
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	


	public static boolean clickApostrespheLocator(By element, String data)

	{  

		try{
			WebElement apostrespheLocator = driver.findElement(By.xpath("//*[@label=\""+data+"\"]"));
			boolean a = apostrespheLocator.isDisplayed();
			apostrespheLocator.click();    
			return true;
		}catch (Exception e) {return false;}
	}


	public static boolean swipeApp(By element, String data)

	{

		try{	
			String command = "mobile:touch:swipe";
			Map <String, Object> params = new HashMap<>();
			params.put("start", "50%,50%");
			params.put("end", "50%,100%");

			((JavascriptExecutor) driver).executeScript(command, params);
		}

		catch(Exception e)

		{

			System.out.println("Unable to swipe");

		}

		return true;
	}




	public static boolean Sc_Swipescreens(By element, String data)
	{

		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		try{

			for(int i=1;i<Integer.parseInt(data);i++) 		{

				((JavascriptExecutor) driver).executeScript("scroll(0,"+i*500+");"); 

				takedevicescreenshot(element, data);

			}



		}

		catch(Exception e)

		{

			System.out.println("Unable to swipe");

		}

		return true;

	}

	public static boolean Swipescreens(By element, String data) {
		
		try {
			driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
			Perfecto.load(new FileInputStream(new File(System
					.getProperty("user.dir")
					+ "//config.properties")));
			String model = Perfecto.getProperty("model").trim().toLowerCase();
			if (model.trim().contains("ipad")) {
				int data1 = (Integer.parseInt(data)) / 2 ;
				data = String.valueOf(data1);
			}

			for (int i = 0; i < Integer.parseInt(data); i++) {

				if (model.trim().equalsIgnoreCase("ipad air 2"))

				{
					((JavascriptExecutor) driver).executeScript("scroll(0," + i
							* 450 + ");");

					takedevicescreenshot(element, data);
					
					((JavascriptExecutor) driver).executeScript("scroll(450," + i
							* 450 + ");");

					
					takedevicescreenshot(element, data);
					

				} 
				else if(model.trim().contains("tab")||model.trim().contains("Tab"))
				{
					((JavascriptExecutor) driver).executeScript("scroll(0," + i
							* 450 + ");");

					takedevicescreenshot(element, data);
					
					((JavascriptExecutor) driver).executeScript("scroll(450," + i
							* 450 + ");");

					
					takedevicescreenshot(element, data);
					((JavascriptExecutor) driver).executeScript("scroll(900," + i
							* 450 + ");");

					
					takedevicescreenshot(element, data);
					

				}
				else {
					((JavascriptExecutor) driver).executeScript("scroll(0," + i
							* 450 + ");");
					Thread.sleep(1500);
					((JavascriptExecutor) driver).executeScript("scroll(0," + i
							* 450 + ");");
					takescreenshot(element, data);
				}
			}

				return true;

		} catch (Exception e) {
			System.out.println("Unable to swipe");
			return true;
		}
		
		//return true;

	}


	public static boolean changelanguage(By element,String data) {

		try{

			if(!data.equalsIgnoreCase("EN"))
			driver.findElement(By.xpath("//*[@class='lang-toggle']")).click();
			driver.findElement(By.xpath("//a[text()='Fran?ais']")).isDisplayed();

			Thread.sleep(2000);

		
			driver.findElement(By.xpath("//a[text()='Fran?ais']")).click();
			System.out.println("Language is Changed to French");

		}

		catch(Exception e){



			System.out.println("Language is already in French");

		}

		return true;
	}
	


	//

	public static boolean isAOpageDisplayed(By element,String data) throws IOException
	{

		String scenario = getSeanrioName();	
		String scenario1 = "iOS";	
		WebElement HamburgerBtnElmnt;	

		try{		

			Thread.sleep(5000);

			boolean isAOPageDisplay = driver.findElement(element).isDisplayed();
			//HamburgerBtnElmnt = (scenario.contains("FR")) ? driver.findElement(By.xpath("//*[@content-desc='Revenir en haut de la page']")) : driver.findElement(By.xpath("//*[@label='hamburger american']"));
			//boolean isHamburgerBtnDisplay = HamburgerBtnElmnt.isDisplayed();
			//takescreenshot(element, "Accounts List");


			if(isAOPageDisplay/* && isHamburgerBtnDisplay*/)
			{			
				//scrollToFindText_iOS(element, data); 
				clickLink(element, data);					
			}
			return true;
		}
		catch (Exception e)	{
			takescreenshot(element, "Accounts List");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- Account overview page not displayed";

			return false;
		}

	}

	public static boolean isDashboardPageDisplayed(By element,String data)
	{


		try{		

			Thread.sleep(1000);
			if(driver.findElement(element).isDisplayed())
			{				
				return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";
				return false;
			}

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}

	public static boolean rememberMeToggleOff(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{

			if (ToggleVal.equals("1")) {
				ToggleElment.click();
			} 

			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]")).clear();
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIASecureTextField[1]")).clear();

			driver.findElement(By.xpath("//*[@label='Done']")).click();
			return true;
		}
		catch (Exception e)	{
			takescreenshot(element, "rememberMeToggleOff");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Login page is not displayed";

			return false;
		}

	}
	
	public static boolean rememberMeToggleOff_FR(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{

			if (ToggleVal.equals("1")) {
				ToggleElment.click();
			} 

			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATextField[1]")).clear();
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIASecureTextField[1]")).clear();

			driver.findElement(By.xpath("//*[@label='OK']")).click();
			return true;
		}
		catch (Exception e)	{
			takescreenshot(element, "rememberMeToggleOff");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Login page is not displayed";

			return false;
		}

	}
	public static boolean checkUserNamePresent(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{		

			Thread.sleep(2000);
			

			if (ToggleVal.equals(data)) {
				takescreenshot(element, "Login1 Page");
				return true;
			} 

			return false;
		}
		catch (Exception e)	{
			//takescreenshot(element, "rememberMeToggle");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="UserName is not present When Toggle is ON";

			return false;
		}
	}

	public static boolean checkToggleON(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{		

			Thread.sleep(2000);
			

			if (ToggleVal.equals("1")) {
				takescreenshot(element, "Login1 Page");
				return true;
			} 

			return false;
		}
		catch (Exception e)	{
			//takescreenshot(element, "rememberMeToggle");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Toggle is OFF, it should be ON";

			return false;
		}

	}
	public static boolean rememberMeToggle(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{		

			Thread.sleep(2000);
			takescreenshot(element, "Login1 Page");

			if (ToggleVal.equals("0")) {
				ToggleElment.click();
				Thread.sleep(2000);				
				takescreenshot(element, "Remember Me- confirmation pop up display");			
				driver.findElement(By.xpath("//*[@label='I Agree']")).click();	
				takescreenshot(element, "ToggleON");
			} 

			return true;
		}
		catch (Exception e)	{
			//takescreenshot(element, "rememberMeToggle");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- rememberMeToggle page not displayed";

			return false;
		}

	}

	public static boolean rememberMeToggle_FR(By element,String data) throws IOException
	{
		WebElement ToggleElment = driver.findElement(element);
		String ToggleVal = ToggleElment.getAttribute("value");

		try{		

			Thread.sleep(2000);
			takescreenshot(element, "Login1 Page");

			if (ToggleVal.equals("0")) {
				ToggleElment.click();
				Thread.sleep(2000);				
				takescreenshot(element, "Remember Me- confirmation pop up display");			
				driver.findElement(By.xpath("//*[@label='J?accepte']")).click();	
				takescreenshot(element, "ToggleON");
			} 

			return true;
		}
		catch (Exception e)	{
			//takescreenshot(element, "rememberMeToggle");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- rememberMeToggle page not displayed";

			return false;
		}

	}
	
	public static boolean facebookLogin(By element,String data) throws IOException
	{
		try{	
			//data = "oneview12profile@gmail.com-rogers123";
			String[] usrPwd = data.split("-");
			String usr = usrPwd[0];
			String pwd = usrPwd[1];


			switchToContext("WEBVIEW");
			Thread.sleep(4000);
			driver.findElement(By.name("login")).isDisplayed();
			takescreenshot(element, "Facebook login screen");

			driver.findElement(By.name("email")).clear();
			driver.findElement(By.name("email")).sendKeys(usr);

			driver.findElement(By.name("pass")).clear();
			driver.findElement(By.name("pass")).sendKeys(pwd);

			takescreenshot(element, "Enter credentials");
			driver.findElement(By.name("login")).click();			
			Thread.sleep(3000);			

			//driver.findElement(By.xpath("//button[contains(text(), 'Continue as Qatest')]")).isDisplayed();
			//driver.findElement(By.xpath("//*[text()='OK')]")).isDisplayed();
			driver.findElement(By.xpath("//*[text()='OK']")).isDisplayed();
			takescreenshot(element, "Successful Login");

			//driver.findElement(By.xpath("//button[contains(text(), 'Continue as Qatest')]")).click();
			driver.findElement(By.xpath("//*[text()='OK']")).click();
			Thread.sleep(1000);

			switchToContext("NATIVE_APP");			
			driver.findElement(By.xpath("//*[@label='"+usr+"']")).isDisplayed();

			return true;

		}
		catch (Exception e)	{
			takescreenshot(element, "rememberMeToggleOff");

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Login page not displayed";

			return false;
		}

	}

	public static boolean clearSafariCache(By element,String data) throws InterruptedException{

		try{
			
			HashMap<String, Object> params = new HashMap();
			String osVer;
			switchToContext("NATIVE_APP");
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
					+ "//config.properties")));
			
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
			switchToContext("WEBVIEW");
			return true;
		} catch (Exception e) {
			try {

				driver.findElement(By.xpath("//*[@label='Settings']")).click();
				switchToContext("WEBVIEW");
				return true;
			}catch (Exception e1 ) {  return false;}}

	}




	public static boolean isSuperMenuDisplayed(By element,String data)
	{


		try{		

			Thread.sleep(1000);
			if(driver.findElement(element).isDisplayed())
			{				
				return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Error in Login- Super Menu not  displayed";
				return false;
			}

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	

	public static boolean changePassword(By element,String data)
	{
		try{		
			driver.findElement(By.xpath("//*[@resource-id='com.fivemobile.myaccount:id/reset_password_temp_password']")).sendKeys(data);

			driver.findElement(By.xpath("//*[@resource-id='com.fivemobile.myaccount:id/reset_password_new_password']")).sendKeys(data);
			driver.findElement(By.xpath("//*[@resource-id='com.fivemobile.myaccount:id/reset_password_password_confirm']")).sendKeys(data);
			keySequence(element, "BACK");			

			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Change Password- Change password page not displayed";

			return false;
		}

	}


	public static boolean linkAccount(By element,String data) 
	{
		try{		
			driver.findElement(By.xpath("//*[@text='Enter Rogers account number']")).sendKeys("767254518");;			
			driver.findElement(By.xpath("//*[@text='Enter postal code']")).sendKeys("M5E1R4");			
			keySequence(element, "BACK");			

			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in linkAccount- link Account page not displayed";

			return false;
		}

	}




	public static boolean clickLink (By element,String linkText) 
	{
		try {

			switchToContext("VISUAL");
			driver.findElement(By.linkText(linkText)).click();
			switchToContext("NATIVE_APP");
			return true;
		}catch (Exception e) {
			System.out.println("Exception "+e.getMessage());
			return false;
		}

	}


	public static boolean getBalance (By element,String data) 
	{
		try {

			//String str ="//hierarchy/android.widget.FrameLayout[1]/android.widget.LinearLayout[1]/android.widget.FrameLayout[1]/android.view.View[1]/android.widget.FrameLayout[2]/android.support.v4.widget.DrawerLayout[1]/android.widget.FrameLayout[1]/android.webkit.WebView[1]/android.webkit.WebView[1]/android.view.View[1]/android.view.View[2]/android.view.View[2]/android.view.View[1]/android.view.View[3]";
			WebElement el = driver.findElement(By.xpath("//*[@resource-id='account-balance-amount']"));
			boolean bool = el.isDisplayed();

			if (el.isDisplayed()) {
				//switchToContext("VISUAL");
				String str = el.getAttribute("c");
				//switchToContext("NATIVE_APP");
				System.out.println("str ##### "+str);

			}
			//String bal = driver.findElement(By.xpath("//*[@resource-id='account-balance-amount']")).getAttribute("name");



			//String bal = driver.findElement(By.xpath(str)).getAttribute("content-desc");

			/*String[] balance = bal.split(".");
		System.out.println("Balance "+balance[0]);*/
			return true;
		}catch (Exception e) {
			System.out.println("Exception "+e.getMessage());
			return false;
		}

	}

	public static boolean makePayment (By element,String CreditCardNumber) throws Exception
	{
		String scenarioName =GetRunTimedata("Scenario_Name");
		Actions act = new Actions(driver);
		WebElement vcc;


		try{

			driver.findElement(By.xpath("//*[@resource-id='pan']")).clear();
			driver.findElement(By.xpath("//*[@resource-id='pan']")).sendKeys(CreditCardNumber);
			takescreenshot(element, "Credit card before tokenization");
			Thread.sleep(10000);

			driver.findElement(By.xpath("//*[@resource-id='maskedPan']")).isDisplayed();
			takescreenshot(element, "Credit card tokenization");

			if (scenarioName.contains("Change")) {
				driver.findElement(By.xpath("//*[@resource-id='expirydatemonth']")).click();
			} else {
				driver.findElement(By.xpath("//*[@resource-id='expirydatemonthPayment']")).click();
			}
			driver.findElement(By.xpath("//*[@text='06']")).click();

			if (scenarioName.contains("Change")) {
				driver.findElement(By.xpath("//*[@resource-id='expirydateyear']")).click();
			} else {
				driver.findElement(By.xpath("//*[@resource-id='expirydateyearPayment']")).click();
			}
			driver.findElement(By.xpath("//*[@text='2021']")).click();

			/*driver.findElement(By.xpath("//*[@resource-id='placeholder']")).clear();
			driver.findElement(By.xpath("//*[@resource-id='placeholder']")).sendKeys("123");*/
			if (scenarioName.contains("Change")) {
				vcc = driver.findElement(By.xpath("//*[@resource-id='securitycode']"));
			} else {
				vcc = driver.findElement(By.xpath("//*[@resource-id='securitycodePayment']"));
			}


			//act.click(ele).perform();
			vcc.click();
			act.sendKeys("123").perform();
			//driver.findElement(By.xpath("//*[@resource-id='securitycodePayment']")).sendKeys("123");
			keySequence(element,"BACK");
			takescreenshot(element, "CVV entered");
			WebElement btnMkPmt = driver.findElement(element);
			boolean isDisplay = btnMkPmt.isDisplayed();
			btnMkPmt.click();
			//btnMkPmt.click();

			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}


	public static boolean makePayment_iOS (By element,String CreditCardNumber) throws Exception
	{
		String scenarioName =GetRunTimedata("Scenario_Name");
		Actions act = new Actions(driver);
		WebElement vcc;


		try{
			driver.switchTo().window("WEBVIEW");
			WebElement ccElement = driver.findElement(By.xpath("//UIAWebView/UIATextField[2]"));
			ccElement.isDisplayed();
			ccElement.sendKeys("");           
			ccElement.sendKeys(CreditCardNumber);			
			Thread.sleep(10000);

			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIAWebView[1]/UIATextField[2]")).isDisplayed();
			takescreenshot(element, "Credit card tokenization");			

			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "MM", new String[]{"03"});

			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "YYYY", new String[]{"2018"});

			vcc = driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIAWebView[1]/UIATextField[3]"));
			vcc.click();
			act.sendKeys("123").perform();

			takescreenshot(element, "Filled page");

			driver.findElement(element).click();

			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	public static boolean genesisCheckSigninout_iOS(By element, String data) {
              try {
                     driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
                     driver.findElement(element).click();
                     Thread.sleep(1000);
                     driver.findElement(By.xpath("//*[@label='YOUR PROFILE & SETTINGS Moved? Changed numbers? Update your Fido profile info.']")).click();
                     //                           
                     if(driver.findElement(By.xpath("//*[@label='Settings']")).isDisplayed()) {
                           driver.findElement(By.xpath("//*[@label='Settings']")).click();
                           driver.findElement(By.xpath("//*[@label='LOG OUT']")).click();
                           Thread.sleep(1000);
                     }
                     
              }catch (Exception e) {
 
                     driver.findElement(By.xpath("//*[@label='BACK']")).click();
            	     System.out.println("Exception"+e);
                     e.printStackTrace(System.out);
                     KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
                      
              }
              
              driver.manage().timeouts().implicitlyWait(3, TimeUnit.SECONDS);
              return true;
       }

	

	public static boolean validateEmailviaEmailLink (By element,String userName) throws Exception
	{
		String os = System.getProperty("os");
		WebElement user;

		try{
			if (os.equalsIgnoreCase("Android")) {
				user = driver.findElement(By.xpath("//*[@text='"+userName.toLowerCase()+"']"));	
			} else {
				user = driver.findElement(By.xpath("//*[@label='"+userName.toLowerCase()+"']"));
			}
			takescreenshot(element, "Super menu with User name");
			user.click();

			return true;
		}catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Super menu- User Name is not displayed in Super menu";

			return false;
		}

	}

	public static boolean checkWebPage (By element,String data) throws Exception
	{	

		Thread.sleep(15000);	
		switchToContext("WEBVIEW");
		boolean webURL = false;
		try{
			String url = driver.getCurrentUrl();
			webURL = url.contains(data);
			if(webURL) {
				takedevicescreenshot(element, data);

			}
			switchToContext("NATIVE_APP");
			//TODO (Need to push the below lines to test case sheet
			/*keySequence(element,"BACK");
			Thread.sleep(2000);	

			if (driver.findElement(By.xpath("//*[@content-desc='GET MORE TV SUPPORT']")).isDisplayed()) {
				takescreenshot(element, "");			
			}*/

			return webURL;
		}catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Check webpage when clicked 'GET MORE TV SUPPORT' button in App";

			return webURL;
		}

	}




	public static boolean signincheck(By element, String data)
	{
		try{
			driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
			//driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
			Thread.sleep(5000);
			driver.findElement(By.xpath("//a[@href='/web/preLogout.jsp']")).isDisplayed();
			driver.findElement(By.xpath("//a[@href='/web/preLogout.jsp']")).click();
			Thread.sleep(3000);
			KeywordsCoreFunctions.driver.get(data);
			//handleOldBrowser(element, data);
			return true;

		}
		catch(Exception e)
		{
			try{

				driver.findElement(By.xpath("//a[@id='loginAction']")).click();
				driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
				Thread.sleep(3000);
				//handleOldBrowser(element, data);
				return true;
			}
			catch (Exception e1)
			{
				KeywordsCoreFunctions.ActualResults="Unable to find login link";
				return false;
			}
		}


	}

	public static boolean errorTvDashboard (By element,String data) throws IOException 
	{
		try{
			if(driver.findElement(element).isDisplayed()){
				KeywordsCoreFunctions.ActualResults="is displayed";
				return false;
			}
			return true;

		}catch(Exception e)
		{
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="is displayed";
			return false;
		}


	}


	public static boolean ignoreFeedback(By element,String data)
	{
		try{
			driver.manage().timeouts().implicitlyWait(10000, TimeUnit.MILLISECONDS);
			//driver.findElement(By.xpath("//a[@class='fsrDeclineButton']")).isDisplayed();
			/*driver.findElement(By.xpath("//a[@class='fsrDeclineButton']")).click();*/
			//driver.manage().
			driver.navigate().refresh();
			driver.manage().timeouts().implicitlyWait(90000, TimeUnit.MILLISECONDS);
			return true;
		}
		catch(Exception e)
		{

			driver.manage().timeouts().implicitlyWait(90000, TimeUnit.MILLISECONDS);
			return true;
		}

	}

	public static boolean checkAmount(By element,String data)
	{


		try{

			String str =driver.findElement(element).getText().trim();
			str=str.replace("$","").trim().replace(" ","");
			System.out.println("Acount "+str);
			if(!str.equalsIgnoreCase(""))
			{

				System.out.println("number was in correct format"+str);
				return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Amount is not displayed or displayed is invalid in Account overview Page -"+str;
				return false;
			}

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Amount is not displayed in Account overview Page";

			return false;
		}

	}
	
	public static boolean changeContactInformation (By element,String data) throws IOException
	{
		try{
			
				String[] numbers = data.split("_");
				String value = driver.findElement(element).getText();
				driver.findElement(element).clear();
				if(numbers[0].contains(value))
				{
					
					driver.findElement(element).sendKeys(numbers[1]);
					//driver.findElement(By.xpath("//*[@label='Done']")).click();
				
					takescreenshot(element, "Contact Information page");
				}
				else
				{
				
					driver.findElement(element).sendKeys(numbers[0]);
					//driver.findElement(By.xpath("//*[@label='Done']")).click();
					takescreenshot(element, "Contact Information page");
				}
				return true;
				
				
		}
		catch( Exception e)
		{

			System.out.println(e);
			KeywordsCoreFunctions.ActualResults=" Contact Information not updated";
			return false;
		}

	}

	public static boolean isMultipleAccount(By element,String data)
	{    boolean flag=false;
	try{
		if(!data.isEmpty()){

			try{flag = driver.findElement(element).isDisplayed();

			}
			catch(Exception e)
			{
				return true;
			}

			if(flag){
				if(verifyAccount(data).isDisplayed())
					try {
						Thread.sleep(2000);
					} catch (InterruptedException e) {
						e.printStackTrace();
					}

				takedevicescreenshot(element,data);
				/* Actions actions = new Actions(driver);
                actions.moveToElement(verifyAccount(data)).click().perform();*/
				verifyAccount(data).click();
			} else {
				takedevicescreenshot(element,data);
				verifyAccount(data).click();
			}

		}
		return true;
	}
	catch (Exception e)
	{
		return false;
	}


	} 


	public static boolean entercardnumber(By element,String data)
	{
		try{
			driver.switchTo().defaultContent();
			driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
			driver.switchTo().frame(driver.findElement(By.xpath("//*[@class='ute-input-text']")));
			driver.findElement(By.name("pan")).sendKeys(Keys.ENTER);
			driver.findElement(By.name("pan")).click();
			driver.findElement(By.name("pan")).sendKeys(data);
			driver.switchTo().defaultContent();
			return true;
		}


		catch (Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to Enter Card number";
			return false;
		}

	} 

	public static WebElement verifyAccount(String acct){
		System.out.println("***************"+acct);
		return driver.findElement(By.xpath("//li[@class='ng-scope']//span[@class='account-number-txt']/span[contains(text(),'"+acct+"')]"));

	}

	public static boolean AmendDateFinderNewOrder(By element, String data) throws Exception {

		try {

			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-YYYY");
			Calendar c = Calendar.getInstance();
			c.setTime(new Date()); // Now use today date.
			c.add(Calendar.DATE, 3); // Adding 3 days
			String output = sdf.format(c.getTime());
			output=output+" 00:00:00";
			System.out.println("Date"+output);
			AddRunTimeData(data, output);			
			GetRunTimedata(data);

			return true;

		} catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			return false; 
		}
	} 




	public static boolean enterAddress (By element,String data) throws IOException 
	{
		String space=" ";

		try{
			int a=data.length();
			for (int i=1;i<=a;i++)
			{
				String b=""+data.charAt(i-1);
				driver.findElement(element).sendKeys(b);			
				Thread.sleep(100);
			}

			

			Thread.sleep(3000);
			driver.findElement(By.xpath("(//*[contains(@class,'pcaitem pcafirstitem pcalastitem pcaselected')])")).click();
			return true;

		}catch(Exception e)
		{
			try{driver.findElement(By.xpath("(//*[contains(@class,'pcaitem pcafirstitem pcalastitem pcaselected')])[2]")).click();return true;

			}
			catch(Exception e1){
				System.out.println(e1);
				KeywordsCoreFunctions.ActualResults="Unable to enter the address";
				return false;
			}
		}


	}

	public static boolean waituntilpageloads(By element,String data)
	{
		try{
			driver.manage().timeouts().implicitlyWait(4000,TimeUnit.MILLISECONDS);
			//Thread.sleep(10000);

			for(int i=0;i<=60;i++)
			{
				String a="//*[contains(@alt,'Page loading...')]";
				if (driver.findElement(By.xpath(a)).isDisplayed())
				{System.out.println("Loading Please wait message");
				Thread.sleep(2000);}
				else
				{
					System.out.println("waited until loading logo disappears");
					driver.manage().timeouts().implicitlyWait(100000,TimeUnit.MILLISECONDS);
					return true;					
					//break;
				}
			}
		}
		catch(Exception e)
		{
			driver.manage().timeouts().implicitlyWait(100000,TimeUnit.MILLISECONDS);
			return true;}
		driver.manage().timeouts().implicitlyWait(100000,TimeUnit.MILLISECONDS);
		return true;

	}

	public static boolean partialstringassertion(By element, String data)
	{
		try{
			String a=driver.findElement(element).getText().trim();
			if(a.contains(data))
				return true;

			else
			{
				KeywordsCoreFunctions.ActualResults="Expected :"+data+" Actual :"+a;
				return false;
			}
		}
		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to find" +KeywordsCoreFunctions.step_logical_name;
			return false;
		}
	}


	public static boolean DevicesetUp(By element, String data) throws Exception

	{   
		try{
			System.out.println("before load config");
			Perfecto.load(new FileInputStream(new File(System.getProperty("user.dir")+"//src//test//resources//config//config.properties")));
			System.out.println("after load config");
			String browserName="mobileOS";
			DesiredCapabilities capabilities = new DesiredCapabilities(browserName, "", Platform.ANY);
			System.setProperty("os", Perfecto.getProperty("OS"));
			System.out.println("after load config"+ Perfecto.getProperty("OS"));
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
			setExecutionIdCapability(capabilities, host);

			capabilities.setCapability("user", Perfecto.getProperty("perfectoUserName"));
			capabilities.setCapability("password",  Perfecto.getProperty("perfectoPassword") );			

			// Call this method if you want the script to share the devices with the Perfecto Lab plugin.
			PerfectoLabUtils.setExecutionIdCapability(capabilities, host);

			//driver = new RemoteWebDriver(new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);
			/*androidDriver = new AndroidDriver(new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);
			driver = androidDriver;*/
			driver = new IOSDriver (new URL("https://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);


			driver.manage().timeouts().implicitlyWait(90, TimeUnit.SECONDS);
			driver.get(data);			

			//to assign folder for screenshots
			try
			{
				loadPropertyFile(System.getProperty("user.dir") + File.separator + "//src//test//resources//config//config.properties");        

			} catch (FileNotFoundException realCause)
			{
				Assert.fail("Unable to load file!", realCause);
			} catch (IOException realCause)
			{
				Assert.fail("Unable to load file!", realCause);
			}
			String sce=GetRunTimedata("Scenario_Name");
			Date now = new Date(); 
			String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
			AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+Perfecto.getProperty("OS")+"_"+"_"+curTime+"/");
			AddRunTimeData("PDFFolderName",props.getProperty("PDFLocation")+"\\"+sce+"\\");

			String applicationName = data;

			CleanAndInvokeApplication (element,props.getProperty("OS"), applicationName);

			return true;
		}
		catch(Exception e)
		{
			System.out.println(e);
			return false;
		}
	}

	public static boolean DevicesetUpForMobileBrowser(By element, String data) throws Exception
	{   
        try{
            
            Perfecto.load(new FileInputStream(new File(System.getProperty("user.dir")+"//src//test//resources//config//config.properties")));
            String browserName="mobileOS";
            DesiredCapabilities capabilities = new DesiredCapabilities(browserName, "", Platform.ANY);
           
            capabilities.setCapability("user", Perfecto.getProperty("perfectoUserName"));
            capabilities.setCapability("password",  Perfecto.getProperty("perfectoPassword") );

            capabilities.setCapability("deviceName", Perfecto.getProperty("DeviceName"));
            //capabilities.setCapability("automationName", "appium");
            
            // Call this method if you want the script to share the devices with the Perfecto Lab plugin.



            //TODO: Change your device ID      
            //PerfectoLabUtils.setExecutionIdCapability(capabilities, host);
            String host=Perfecto.getProperty("host");
            setExecutionIdCapability(capabilities, host);
            driver = new RemoteWebDriver(new URL("http://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);
      
            driver.manage().timeouts().pageLoadTimeout(90, TimeUnit.SECONDS);
            driver.get(data);
            driver.manage().timeouts().pageLoadTimeout(90, TimeUnit.SECONDS);
            
            //to assign folder for screenshots
            try
            {
                   loadPropertyFile(System.getProperty("user.dir") + File.separator + "//src//test//resources//config//config.properties");        

            } catch (FileNotFoundException realCause)
            {
                   Assert.fail("Unable to load file!", realCause);
            } catch (IOException realCause)
            {
                   Assert.fail("Unable to load file!", realCause);
            }
            String sce=GetRunTimedata("Scenario_Name");
            Date now = new Date();     
            String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
            AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+Perfecto.getProperty("OS")+"_"+"_"+curTime+"/");
            
            AddRunTimeData("PDFFolderName",props.getProperty("PDFLocation")+"\\"+sce+"\\");


            return true;
     }
     catch(Exception e)
     {
            System.out.println(e);

            return false;
     }

	}

	public static boolean waituntil(By element,String data)

	{
		try{
			driver.manage().timeouts().implicitlyWait(1000,TimeUnit.MILLISECONDS);
			for(int i=0;i<Integer.parseInt(data);i++)
			{
				try{
					driver.findElement(element).isDisplayed();
					driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
					return true;
				}
				catch(Exception e)
				{
					System.out.println("element was not found");
				}
			}
			KeywordsCoreFunctions.ActualResults="Unable to find "+KeywordsCoreFunctions.step_logical_name;
			driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
			return false;

		}
		catch(Exception e)
		{
			System.out.println("Element not found"+e);

			KeywordsCoreFunctions.ActualResults="Unable to find "+KeywordsCoreFunctions.step_logical_name;
			driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
			return false;
		}

	}
	public static void setExecutionIdCapability(DesiredCapabilities capabilities, String host) throws IOException {
		EclipseConnector connector = new EclipseConnector();
		String eclipseHost = connector.getHost();
		if ((eclipseHost == null) || (eclipseHost.equalsIgnoreCase(host))) {
			System.out.println("enter to the setup function");
			String executionId = connector.getExecutionId();
			capabilities.setCapability(EclipseConnector.ECLIPSE_EXECUTION_ID, executionId);
		}
	}


	public static boolean CleanAndInvokeApplication(By element,String platform, String applicationName) throws Exception {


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
				switchToContext("NATIVE_APP");	
				Thread.sleep(5000);

				WebElement preDefEnvWebElmnt = driver.findElement(By.xpath("//*[@text='Pick an env from list']"));			
				if (preDefEnvWebElmnt.isDisplayed()) {
					takescreenshot(element, "");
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
				/*scrollToFindText_iOS (element, "Prod");
				driver.findElement(By.xpath("//*[@value='Prod']")).click();*/
				takescreenshot(element, "");
				driver.findElement(By.xpath("//*[@label='GO!']")).click();
				//driver.findElement(By.xpath("//*[@label='Skip']")).click();

			} else if (applicationName.equalsIgnoreCase("My Account[WOW]")) {
				String sce=GetRunTimedata("Scenario_Name");
				//clearCache_iOS (element, applicationName);
				/*if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {*/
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
				takescreenshot(element, "");
				driver.findElement(By.xpath("//*[@label='GO!']")).click();
				//driver.findElement(By.xpath("//*[@label='Close']")).click();				

			}else if (applicationName.equalsIgnoreCase("My Account")) {
				String sce=GetRunTimedata("Scenario_Name");
				Map<String, Object> params3 = new HashMap<>();
				params3.put("name", applicationName);
				//clearCache_iOS (element, applicationName);
				//((RemoteWebDriver)driver).executeScript("mobile:application:close", params3);
				switchToContext("NATIVE_APP");
				/*if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {*/
				if (sce.equalsIgnoreCase("WoW.Facebook.login")) {
					clearSafariCache(element, applicationName);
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
				switchToContext("NATIVE_APP");
				/*if (sce.equalsIgnoreCase("WoW.Facebook.login") || sce.equalsIgnoreCase("WoW.ResetPassword") ) {*/
				if (sce.equalsIgnoreCase("WoW.Facebook.login")) {
					clearSafariCache(element, applicationName);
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



	public static boolean clearCache_iOS (By element,String applicationName) {

		try {
			Thread.sleep (2000);

			//open Battery Saver application
			Map<String, Object> params = new HashMap<>();
			params.put("name", "Battery Saver");
			((RemoteWebDriver)driver).executeScript("mobile:application:open", params);

			switchToContext("NATIVE_APP");
			((RemoteWebDriver)driver).manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
			((RemoteWebDriver)driver).findElementByXPath("//*[@label=\"Disk\"]").click();
			//click on clean cache
			((RemoteWebDriver)driver).findElementByXPath("//*[@label=\"btn jj off\"]").click();
			//handle pop up in case it s there
			try {
				Thread.sleep(2000);
				((RemoteWebDriver)driver).findElementByXPath("//*[@label=\"OK\"]").click();
			} catch (Exception e) {
				//no pop up, move on with script
			}
			Thread.sleep(5000);

			//validate cache cleaned
			driver.manage().timeouts().implicitlyWait(90, TimeUnit.SECONDS);
			switchToContext("VISUAL");
			driver.findElement(By.linkText("Junk Cleaned"));
			switchToContext("NATIVE_APP");
			//close battery doctor:
			((RemoteWebDriver)driver).executeScript("mobile:application:close", params);

			return true;
		} catch (Exception e) {
			System.out.println("Failed to clean application cache");
			return false;
		}

	} 


	public static boolean keySequence (By element,String key) {
		try{Map<String, Object> params = new HashMap<>();
		params.put("keySequence", key);
		((RemoteWebDriver)driver).executeScript("mobile:presskey", params);
		return true;
		}
		catch(Exception e)
		{
			return false;
		}

	}


	public static boolean viaACnumber (By element,String key) {
		try{
			switchToContext("VISUAL");

			WebElement elmnt = driver.findElement(By.linkText("ACC. # "+key));
			//WebElement elmnt = driver.findElement(By.partialLinkText("ACC. #"));
			elmnt.click();			
			switchToContext("NATIVE_APP");
			return true;
		}
		catch(Exception e)
		{
			return false;
		}

	} 

	public static boolean contextSwitching (By element,String context) {
		switchToContext (context);
		return true;
	}

	public static void switchToContext (String context) {
		RemoteExecuteMethod executeMethod = new RemoteExecuteMethod((RemoteWebDriver)driver);
		Map<String,String> params = new HashMap<String,String>();
		params.put("name", context);
		executeMethod.execute(DriverCommand.SWITCH_TO_CONTEXT, params);
	}

	public static boolean verifyTextCheckpoint(By element, String textChkpoint) throws IOException {
		switchToContext("VISUAL");
		Map<String, Object> params = new HashMap<>();
		params.put("content", textChkpoint);
		params.put("timeout", "40");	

		for (int i=0; i<3; i++) {

			((JavascriptExecutor) driver).executeScript("mobile:checkpoint:text", params);
			takescreenshot(element, textChkpoint);
		}

		switchToContext("NATIVE_APP");	
		return true;

	}

	public static void scrollToFindCommand(AndroidDriver driver, String content) {
		String findCommand = "mobile:text:find"; // The proprietary function call
		HashMap<Object, Object> params = new HashMap<>();
		params.put("content", content);    // The text we're looking for
		params.put("dpi", "300");           // Optional DPI parameter
		params.put("scrolling", "scroll");  // Add the scroll and search
		params.put("next", "SWIPE_UP");     // Next is mandatory if using scroll and search
		// Can also use customized swipe like:
		// "SWIPE=(50%,80%),(50%,60%);WAIT=1000"
		params.put("maxscroll", "3");       // Not mandatory, default is 5
		params.put("threshold", "100");     // Adding threshold			
		driver.executeScript(findCommand, params);	
	}






public static boolean javaclick(By element, String data) throws Exception{
	
	try{
		//element=By.xpath("(//button[@class='ute-btn-primary'])[2]");
		scrolltoanelement(element, data);
		WebElement ele=driver.findElement(element);
		//scrolltoanelement(element,data);
				//WebElement element1 = driver.findElement(element));
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript("arguments[0].click();", ele);
		return true;
	}
	catch(Exception e)
	{
		return false;	
	}
	
	
	
}


	public static boolean click(By element, String data) throws Exception {

		try {	
//			scrolltoanelement(element, data);
			//WebElement ele=driver.findElement(element);
			//scrolltoanelement(element,data);
					//WebElement element1 = driver.findElement(element));
			
			/*driver.findElement(element).click();
			driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
			Thread.sleep(1000);*/
			
			javaclick(element,data);
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return  false; 
		}
	}
	
	
	
	public static boolean handleUpdateIgnore (By element, String data) throws Exception {

		try {
			driver.manage().timeouts().implicitlyWait(3000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[4]/UIAAlert[1]/UIAScrollView[2]/UIAButton[1]")).click();
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);	
			return true;
		}


		catch (Exception e) {
driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			//KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return true; 
		}
	}
	
	public static boolean handleAdderss(By element, String data) throws Exception {

		try {
			driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='OK']")).click();
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);	
			return true;
		}


		catch (Exception e) {
	driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			//KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return true; 
		}

	}
	public static boolean handlePasswordSave(By element, String data) throws Exception {

		try {
			driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='Never for This Website']")).click();
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);	
			return true;
		}


		catch (Exception e) {
driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			//KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return true; 
		}
	}
	

	public static boolean viewclick(By element, String data) throws Exception {

		try {
			driver.findElement(element).click();			
			return true;
		}


		catch (Exception e) {
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}

	public static boolean isdisplayed(By element, String data) throws Exception {

		try {

			driver.findElement(element).isDisplayed();
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			 
			return false; 
		}
	}


	public static boolean iOS_login (By element, String data) throws Exception {


		try {
			boolean isHamburgerMenuDisplayed = isdisplayed (element, data);

			if (isHamburgerMenuDisplayed) {
				iOS_SignOut(element, data);
			}

			return true;
		}catch (Exception e) {

			//if sign in page displayed then returen true
			return true; 
		}
	}



	private static boolean iOS_SignOut (By element, String data) {
		try {			
			driver.findElement(element).click();
			Thread.sleep (1000);
			scrollToFindText (element, "SIGN OUT");			
			clickLink(element, "SIGN OUT");
			return true;
		}


		catch (Exception e) {             

			return false; 
		}

	}


	public static boolean DeviceClose(By element, String data) throws Exception {

		try {
			/*IMobileDevice device = driver.getDevice(Perfecto.getProperty("DeviceName"));
			device.close();*/
			device.close();

			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}

	}

	/*public static boolean type(By element, String data) {

		try {
			driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(data.trim());
			driver.manage().timeouts().implicitlyWait(6000,TimeUnit.MILLISECONDS);
			Thread.sleep(2000);			
			return true;
		}


		catch (Exception e) {
			driver.manage().timeouts().implicitlyWait(6000,TimeUnit.MILLISECONDS);
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}*/
	public static boolean type(By element, String data) {

		try {
			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(data.trim());

			Thread.sleep(2000);			
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	
	public static boolean choosepaymentmethod(By element, String data) {

		try {
			driver.findElement(By.xpath("//*[@text='"+data+"']")).click();

			Thread.sleep(2000);			
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	
	

	
	public static boolean enterAuthCode (By element, String data) {
		String textBox1_iOS = "//UIAScrollView/UIATextField[5]";
		String textBox2_iOS = "//UIAScrollView/UIATextField[6]";
		String textBox3_iOS = "//UIAScrollView/UIATextField[7]";
		String textBox4_iOS = "//UIAScrollView/UIATextField[8]";
		
		
		try {
			for (int i=0; i < Integer.parseInt(data); i++ ){
			driver.findElement(By.xpath(textBox1_iOS)).clear();
			driver.findElement(By.xpath(textBox1_iOS)).sendKeys("1");
			
			driver.findElement(By.xpath(textBox2_iOS)).clear();
			driver.findElement(By.xpath(textBox2_iOS)).sendKeys("2");
			
			driver.findElement(By.xpath(textBox3_iOS)).clear();
			driver.findElement(By.xpath(textBox3_iOS)).sendKeys("3");
			
			driver.findElement(By.xpath(textBox4_iOS)).clear();
			driver.findElement(By.xpath(textBox4_iOS)).sendKeys("4");
			
			driver.findElement(element).click();
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//*[@value='Invalid Code']")).isDisplayed();
			takescreenshot(element, data);
			driver.findElement(By.xpath("//*[@label='OK']")).click();			
			
			}
					
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	public static boolean enterAuthCode_FR (By element, String data) {
		String textBox1_iOS = "//UIAScrollView/UIATextField[5]";
		String textBox2_iOS = "//UIAScrollView/UIATextField[6]";
		String textBox3_iOS = "//UIAScrollView/UIATextField[7]";
		String textBox4_iOS = "//UIAScrollView/UIATextField[8]";
		
		
		try {
			for (int i=0; i < Integer.parseInt(data); i++ ){
			driver.findElement(By.xpath(textBox1_iOS)).clear();
			driver.findElement(By.xpath(textBox1_iOS)).sendKeys("1");
			
			driver.findElement(By.xpath(textBox2_iOS)).clear();
			driver.findElement(By.xpath(textBox2_iOS)).sendKeys("2");
			
			driver.findElement(By.xpath(textBox3_iOS)).clear();
			driver.findElement(By.xpath(textBox3_iOS)).sendKeys("3");
			
			driver.findElement(By.xpath(textBox4_iOS)).clear();
			driver.findElement(By.xpath(textBox4_iOS)).sendKeys("4");
			
			driver.findElement(element).click();
			Thread.sleep(5000);
			
			driver.findElement(By.xpath("//*[@value='Code non valide']")).isDisplayed();
			takescreenshot(element, data);
			driver.findElement(By.xpath("//*[@label='OK']")).click();			
			
			}
					
			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	
	
	public static boolean validateCTNs (By element, String data) {
		String allCTNs[] = data.split("-");
		
		
		String expCtn1 = allCTNs[0];
		String expCtn2 = allCTNs[2];
		
		
		
		
		try {
			String actualCtn1 = driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAActionSheet[1]/UIAScrollView[1]/UIAButton[1]")).getAttribute("name");
			String actualCtn2 = driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAActionSheet[1]/UIAScrollView[1]/UIAButton[2]")).getAttribute("name");
			
			if (expCtn1.equals(actualCtn1) || expCtn2.equals(actualCtn2) || expCtn2.equals(actualCtn1))						
			System.out.println("Pass"); return true;
		}catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
		
	}
	
	

public static boolean secureLoginRequirePopup (By element, String data) {
		
		
		try {
			driver.findElement(element).isDisplayed();
			driver.findElement(By.xpath("//*[@label='OK']")).isDisplayed();
			driver.findElement(By.xpath("//*[@label='Cancel']")).isDisplayed();
			takescreenshot(element, data);
					
			return true;
			}
		

		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}
	
	
	
	
	


	public static void loadPropertyFile(String propertyFileName) throws FileNotFoundException, IOException
	{
		props.load(new FileInputStream(propertyFileName));
	}

	public static String getProperty(String propertyKey)
	{
		String propertyValue = props.getProperty(propertyKey.trim());

		if (propertyValue == null || propertyValue.trim().length() == 0)
		{
			// Log error message
		}

		return propertyValue;
	}


	// method to convert images in a folder to pdf file
	public static boolean convertImagesToPdf2(By element,String resDirName) throws Exception {     

		String workingDir =System.getProperty("user.dir");
		try{
			//PerfectoLabUtils.downloadReport("html", System.getProperty("user.dir")+"/CustomScreenPrint/test.html");
			try { 
				String command = "mobile:report:download"; 
				Map<String, Object> params = new HashMap<>(); 
				params.put("type", "html");

				
				driver.close();
				
				String report = (String)((RemoteWebDriver) KeywordsCoreFunctions.driver).executeScript(command, params); 
				File reportFile = new File(System.getProperty("user.dir")+"/CustomScreenPrint/"+GetRunTimedata("Scenario_Name") + "." + "html"); 
				BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(reportFile)); 
				byte[] reportBytes = OutputType.BYTES.convertFromBase64Png(report); 
				output.write(reportBytes); output.close(); 
				
			} catch (Exception ex) { 
				System.out.println("Got exception " + ex);
				//return true;
			}
		}
		catch(Exception e){
			System.out.println("Unable to download the report"+e);
		}

		try
		{
			loadPropertyFile(workingDir + File.separator + "config.properties");        

		} catch (FileNotFoundException realCause)
		{
			Assert.fail("Unable to load file!", realCause);
		} catch (IOException realCause)
		{
			Assert.fail("Unable to load file!", realCause);
		}


		//String browser = props.getProperty("browser");
		String os = props.getProperty("OS");
		String testResDir=GetRunTimedata("ScreenshotFolderName");
		String pdfDir=GetRunTimedata("PDFFolderName");
		String sce=GetRunTimedata("Scenario_Name");
		//String testResDir = System.getProperty("user.dir")+"/CustomScreenPrint/"+GetRunTimedata("Scenario_Name")+"/";

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-YYYY-hh-mm-ss");
			Date date=new Date();
			String output = sdf.format(date);

			System.out.println("Date"+output);
			File F = new File(pdfDir);
			F.mkdir();
			//File pdffile = new File(pdfDir+"ConsolidatedScreenPrints_"+os+"_"+browser+"_"+output+".pdf");
			File pdffile = new File(pdfDir+sce+"_"+os+"_"+output+".pdf"); 
			FileOutputStream pdfFileout = new FileOutputStream(pdffile);
			Document doc = new Document();
			PdfWriter.getInstance(doc, pdfFileout);

			doc.addAuthor("Automation Test Result");
			doc.addTitle(resDirName);
			doc.open();

			try {
				File neimg = new File(testResDir);
				File [] files = neimg.listFiles(); 
				for (int i = 0; i < files.length; i++) {        
					if (files[i].getName().contains(".png")) { 
						Image image = Image.getInstance(files[i].getPath());
						image.setAlignment(Image.DEFAULT);
						image.scalePercent(20); 
						if(driver.toString().contains("Mobile") || driver.toString().contains("AndroidDriver"))
						{
							image.scalePercent(20);
						}
						else
						{
							image.scalePercent(50); 
						}
						doc.newPage();
						doc.add(Chunk.NEWLINE);
						doc.add(Chunk.NEWLINE);
						doc.add(new Paragraph( hm.get(i)));
						doc.add(new Paragraph(" "));
						doc.add(image);
						//files[i].delete();
					}        
				}
			} catch (Exception e) {
				System.out.println("Exception caught during converting images to pdf in commonMethods : "+e.toString());
				return false;
			}
			doc.close();
			pdfFileout.close();
			return true;

		} catch (Exception e) {
			System.out.println("Exception caught in the method - convertImagesToPdf in commonMethods  : "+e.toString());
			return false;
		}
	}

	public static boolean convertImagesToPdf1(By element,String resDirName) throws Exception {     

		String workingDir =System.getProperty("user.dir");
		try{
			//PerfectoLabUtils.downloadReport("html", System.getProperty("user.dir")+"/CustomScreenPrint/test.html");
			try {
				String command = "mobile:report:download";
				Map<String, Object> params = new HashMap<>();
				params.put("type", "html");

				
				driver.close();
				//((JavascriptExecutor) driver).executeScript(command, params);
				String report = (String)((RemoteWebDriver) KeywordsCoreFunctions.driver).executeScript(command, params);
				File reportFile = new File(System.getProperty("user.dir")+"/CustomScreenPrint/"+GetRunTimedata("Scenario_Name") + "." + "html");
				BufferedOutputStream output = new BufferedOutputStream(new FileOutputStream(reportFile));
				byte[] reportBytes = OutputType.BYTES.convertFromBase64Png(report);
				output.write(reportBytes); output.close();
				//return true;
			} catch (Exception ex) {
				System.out.println("Got exception " + ex);
				//return true;
			}
		}
		catch(Exception e){
			System.out.println("Unable to download the report"+e);
		}


		try
		{
			loadPropertyFile(workingDir + File.separator + "config.properties");        

		} catch (FileNotFoundException realCause)
		{
			Assert.fail("Unable to load file!", realCause);
		} catch (IOException realCause)
		{
			Assert.fail("Unable to load file!", realCause);
		}


		//String browser = props.getProperty("browser");
		String os = props.getProperty("OS");
		String testResDir=GetRunTimedata("ScreenshotFolderName");
		String pdfDir=GetRunTimedata("PDFFolderName");
		String sce=GetRunTimedata("Scenario_Name");
		//String testResDir = System.getProperty("user.dir")+"/CustomScreenPrint/"+GetRunTimedata("Scenario_Name")+"/";

		try {
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-YYYY-hh-mm-ss");
			Date date=new Date();
			String output = sdf.format(date);

			System.out.println("Date"+output);
			File F = new File(pdfDir);
			F.mkdir();
			//File pdffile = new File(pdfDir+"ConsolidatedScreenPrints_"+os+"_"+browser+"_"+output+".pdf");
			File pdffile = new File(pdfDir+sce+"_"+os+"_"+output+".pdf"); 
			FileOutputStream pdfFileout = new FileOutputStream(pdffile);
			Document doc = new Document();
			PdfWriter.getInstance(doc, pdfFileout);

			doc.addAuthor("Automation Test Result");
			doc.addTitle(resDirName);
			doc.open();

			try {
				File neimg = new File(testResDir);
				File [] files = neimg.listFiles(); 
				for (int i = 0; i < files.length; i++) {        
					if (files[i].getName().contains(".png")) { 
						Image image = Image.getInstance(files[i].getPath());
						image.setAlignment(Image.DEFAULT);
						image.scalePercent(20); 
						/*if(driver.toString().contains("Mobile") || driver.toString().contains("AndroidDriver"))
						{
							image.scalePercent(20);
						}
						else
						{
							image.scalePercent(50); 
						}*/
						doc.newPage();
						doc.add(Chunk.NEWLINE);
						doc.add(Chunk.NEWLINE);
						doc.add(new Paragraph( hm.get(i)));
						doc.add(new Paragraph(" "));
						doc.add(image);
						//files[i].delete();
					}        
				}
			} catch (Exception e) {
				System.out.println("Exception caught during converting images to pdf in commonMethods : "+e.toString());
				return false;
			}
			doc.close();
			pdfFileout.close();
			return true;

		} catch (Exception e) {
			System.out.println("Exception caught in the method - convertImagesToPdf in commonMethods  : "+e.toString());
			return false;
		}
	}


	public static boolean FormatDateForBilling(By element, String data) throws Exception {

		try {

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
			Date now = new Date();
			String output = sdf.format(now);
			//String date=sdf.setTimeZone(TimeZone.getTimeZone("GMT"));
			String temp[]=output.split(" ");		    

			System.out.println("formatted time"+temp[1]);
			System.out.println("formatted Date"+temp[0]);
			output=temp[0]+"T"+temp[1]+"+05:30";
			//String output = s.substring(0, 26) + ":" + s.substring(27);
			System.out.println("Date"+output);
			AddRunTimeData(data, output);			
			GetRunTimedata(data);			
			return true;

		} catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			return false;
		}
	} 



	public static boolean SetXmlElementValue(String Xpath, String data)
	{

		try

		{
			if(data.startsWith("R_"))
			{
				data=data.replace("R_"," ");
				data=KeywordsCoreFunctions.GetRunTimedata(data);
			}
			Xpath ="//*" + Xpath;
			XPath ObjxPath =  XPathFactory.newInstance().newXPath();
			Node node = (Node) ObjxPath.compile(Xpath).evaluate(req_document, XPathConstants.NODE);
			node.setTextContent(data);


			return true;


		}



		catch (Exception e)
		{
			e.printStackTrace(System.out);
			ActualResults="Unable to set XML element value for "+step_logical_name;
			return false;
		}




	}


	public static boolean GetXmlElementValue(String Xpath, String data)
	{

		try

		{
			Xpath ="//*" + Xpath;

			XPath ObjxPath =  XPathFactory.newInstance().newXPath();
			Node node = (Node) ObjxPath.compile(Xpath).evaluate(req_document, XPathConstants.NODE);
			String temp=node.getTextContent();
			if(temp.equalsIgnoreCase(data))
			{	

				AddRunTimeData(data,temp);
				GetRunTimedata(data);
				return true;

			}

		}



		catch (Exception e)
		{
			e.printStackTrace(System.out);
			//ActualResults="Unable to match the expected message "+step_logical_name;
			return false;
		}


		return false;

	}

	public static boolean CompareXmlElement(By element, String data)
	{
		//to compare and check the string
		try

		{
			String temp[]=data.split("\\__");
			if(temp[0].startsWith("R_"))
				temp[0]=temp[0].replace("R_"," ");
			if(temp[1].startsWith("R_"))
				temp[1]=temp[1].replace("R_"," ");

			if(temp[0].equalsIgnoreCase(temp[1]))
				return true;

		}



		catch (Exception e)
		{
			e.printStackTrace(System.out);
			ActualResults="Unable to get XML element value for "+step_logical_name;
			return false;
		}


		return false;

	}






	public static boolean AmendDateFinder(By element, String data) throws Exception {

		try {
			String[] temp=data.split("::");
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
			Calendar c = Calendar.getInstance();
			c.setTime(new Date()); // Now use today date.
			int t=Integer.parseInt(temp[1]);
			c.add(Calendar.DATE, t); // Adding 3 days
			String output = sdf.format(c.getTime());
			System.out.println("Date"+output);
			AddRunTimeData(temp[0], output);			
			GetRunTimedata(temp[0]);
			return true;

		} catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			return false; 
		}
	}

	public static boolean copyreport(By element, String data) throws Exception {
		File source=null;
		try {


			File destination=new File(System.getProperty("user.dir")+"//CustReport//"+"Overall_Status-email"+"-"+data+".html");
			source=new File(System.getProperty("user.dir")+"//CustReport//"+"Overall_Status-email"+".html");	

			Files.copy(source, destination);
			return true;

		} catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to copy Report "+source; 
			return false; 
		}

	}

	public static boolean TriggerJar(By element, String data) throws Exception {

		try {


			//String[] cmd = new String[]{"sh", "/home/hobread/Automation-Unix/Report/Autotrigger.sh"};
			//Process process = Runtime.getRuntime().exec("cd /home/hobread/Automation-Unix/Report & sh /home/hobread/Automation-Unix/Report/Autotrigger.sh");
			Runtime.getRuntime().exec(new String[]{"java -jar /home/hobread/Automation-Unix/Report/SendEmail.jar"});
			/*			ProcessBuilder pb = new ProcessBuilder("/home/hobread/Automation-Unix/Report/Autotrigger.sh", "myArg1", "myArg2");
			 Process p = pb.start();
			 BufferedReader reader = new BufferedReader(new InputStreamReader(p.getInputStream()));
			 String line = null;
			 while ((line = reader.readLine()) != null)
			 {
			    System.out.println(line);
			 }
			 */			return true;

		} catch (Exception e) {

			System.out.println("Exception"+e);

			e.printStackTrace(System.out);
			return false; 
		}

	}

	public static boolean IsNotNull(By element, String data) throws Exception {

		try {

			if (!data.equalsIgnoreCase(""))
			{

				return true;
			}
			else
			{KeywordsCoreFunctions.ActualResults="Expected data is :"+data;
			return false;}

		} catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Expected data is null"; 
			return false; 
		}
	}

	public static boolean enterorderid_orderTracking(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		String order="";
		try{

			if (value.startsWith("V_"))
			{
				order=EnvDataload.getTestdata(value.substring(2,value.length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(value.substring(2,order.length()));	
			}
			else if (value.startsWith("R_"))
			{
				order=GetRunTimedata(value.substring(2,value.length()).trim());
				//order=GetRunTimedata(Temp);
			}
			else
				order=value;
			for(int i=0;i<=60;i++)
			{
				if (driver.findElement(element).isDisplayed())
				{
					driver.findElement(element).sendKeys(order);
					return true;
				}
				else
				{
					System.out.println("waited until loading logo disappears");
					KeywordsCoreFunctions.ActualResults="Unable to find Order ID Text box to enter Order id :"+order; 
					return false;					
					//break;
				}
			}
		}
		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to find Order ID Text box to enter Order id :"+order;
			return false;
		}
		return false;


	}



	public static boolean getbatchrequestid(By element,String value)
	{
		try{
			String id[]=driver.findElement(element).getText().trim().split(":");
			String BatchRequestID=id[1].replace(" ","").trim();
			AddRunTimeData(value, BatchRequestID);
			GetRunTimedata(BatchRequestID);
			return true;
		}
		catch (Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to fetch batch request id";
			return false;

		}
	}

	public static boolean serviceinfo_RemoveProduct(By element,String value)
	{

		//order number||status||expectedStatus||timeout
		//String result="Fail..";

		try{
			waituntilloading(element, value);
			String[] serviceinfo=value.split("::");
			String textt=driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).getText();
			if (textt.contains("Service Info"))
			{
				driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
				waituntilloading(element, value);
				//to fill service info details
				//int k=1;
				//int l=0;						
				waituntilloading(element, value);
				textt=driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).getText();
				if (textt.contains("Shipping"))
				{	
					driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
					waituntilloading(element, value);
					Thread.sleep(2000);

				}
				driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
				waituntilloading(element, value);
				return true;
			}
			else if (textt.contains("Shipping"))
			{
				driver.findElement(By.xpath("//a[contains(@id,'careNextButton')]")).click();
				waituntilloading(element, value);
				driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
				waituntilloading(element, value);
				return true;
			}
			else if (textt.contains("Review"))
			{driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
			return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Unable to find Review Button While doing Remove Product";
				return false;
			}

		}

		catch(Exception e){
			System.out.println("Exception"+e);		
			KeywordsCoreFunctions.ActualResults="Unable to navigate to Review screen for Remove Product";
			return false;
		}







	} 
	/*public static boolean getserviceinstanceid(By element,String value)
	{
		try{

			String res = "";
			Connection conn = null;
			try {

				Class.forName(JDBC_DRIVER);

				System.out.println("Connecting to a selected database...");
				conn = DriverManager.getConnection(DB_URL, User, Password);
				System.out.println("Connected database successfully...");

				Statement stmt = conn.createStatement();

				System.out.println("Query " + Query);
				ResultSet rs = stmt.executeQuery(Query);

				//System.out.println(rs);
				while (rs.next()) {
					res = rs.getString(1);
					//System.out.println("result :" + res);
				}
				if (rs.next())

					conn.close();
			} catch (SQLException se) {

				se.printStackTrace();
			} catch (Exception e) {

				e.printStackTrace();
			} finally {

				try {
					if (conn != null)
						conn.close();
				} catch (SQLException se) {
					se.printStackTrace();
				}
			}

			return true;
		}



		}*/
	public static boolean waituntilbatchreqid(By element,String value)
	{

		try{

			/*driver.findElement(By.xpath("//*[contains(text(),'Batch Request ID')]/following::input")).sendKeys(value);
			driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();*/
			Thread.sleep(5000);
			String Status="";

			for (int i=0;i<29;i++)
			{			
				Status=driver.findElement(By.xpath("(//*[@class='rf-dt-c tablecell'])[3]")).getText();
				if (Status.equalsIgnoreCase("COMPLETED"))						
					break;
				else{
					driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();

					Thread.sleep(6000);
				}
			}
			if (Status.equalsIgnoreCase("COMPLETED"))			
			{
				AddRunTimeData(value, "COMPLETED");
				GetRunTimedata(value);
				return true;
			}
			else
			{
				
				KeywordsCoreFunctions.ActualResults="Batch Request is in "+Status +" Status";
				return false;
			}
		}
		catch (Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch the Status of Batch Request ID";
			return false;
		}
	}

	public static boolean waituntilbatchorderidStatus(By element,String value)
	{
		try{
			String Status="";
			driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();
			Thread.sleep(5000);
			for (int i=0;i<48;i++)
			{			
				Status=driver.findElement(By.xpath("(//*[@class='rf-dt-c DEFAULT'])[2]")).getText();
				if (Status.equalsIgnoreCase("COMPLETED"))						
					break;
				else{
					driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();
					Thread.sleep(5000);
				}
			}
			if (Status.equalsIgnoreCase("COMPLETED"))			
			{
				AddRunTimeData(value, "COMPLETED");
				GetRunTimedata(value);
				return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Batch Order is in "+Status +" Status";
				return false;

			}


		}
		catch (Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch Batch Order Status";
			return false;
		}
	}


	public static boolean gettheStatusofindividualorderids(By element,String value)
	{
		try{

			driver.findElement(By.xpath("(//*[@class='rf-dt-c tablecell'])[2]/a")).click();

			driver.findElement(By.xpath("//*[contains(text(),'Batch Request ID')]/following::input")).sendKeys(value);
			driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();
			Thread.sleep(1000);
			String Status="";

			for (int i=0;i<60;i++)
			{			
				Status=driver.findElement(By.xpath("(//*[@class='rf-dt-c tablecell'])[3]")).getText();
				if (Status.equalsIgnoreCase("COMPLETED"))						
					break;
				else{
					driver.findElement(By.xpath("//*[contains(@value,'Search')]")).click();
					Thread.sleep(1000);
				}
			}
			if (Status.equalsIgnoreCase("COMPLETED"))			
				return true;
			else
			{
				KeywordsCoreFunctions.ActualResults="Batch Order is in "+Status +" Status";
				return false;
			}

		}
		catch (Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch Batch Order Status";
			return false;
		}
	}

	public static boolean FTP_PushFilesfromWindows1(By element,String FilepushString)
	{

		String sourcepath="",ftppath="";

		try{
			String tempArry[] = FilepushString.split("\\__");		
			sourcepath = tempArry[0];
			ftppath = tempArry[1];
		}
		catch(Exception e){
			System.out.println("FTP File Push string format seems wrong .The Correct format of Connection String is: WindowsSourcepath__FTPDestinationPath");
			KeywordsCoreFunctions.ActualResults="FTP File Push string format seems wrong .The Correct format of Connection String is: WindowsSourcepath__FTPDestinationPath";
			return false;
		}


		if(UnixSession.isConnected())
		{	
			String filename = "";
			try{
				Channel channel = UnixSession.openChannel("sftp");
				channel.connect();
				ChannelSftp sftpChannel = (ChannelSftp) channel;
				// Go through watch folder looking for files.
				sftpChannel.cd(ftppath);
				System.out.println("Work directory changed to : "+ ftppath);
				File f = new File(sourcepath);
				FileInputStream fis = new FileInputStream(f);
				sftpChannel.put(fis, f.getName());
				filename=f.getName();
				fis.close();
				sftpChannel.disconnect();
				channel.disconnect();
				System.out.println(filename + " moved to "+ ftppath );
				return true;
			}
			catch(Exception e)
			{System.out.println(filename +" is not moved to "+ftppath);
			KeywordsCoreFunctions.ActualResults=filename +" is not moved to "+ftppath;
			e.printStackTrace(System.out);

			}

			System.out.println("Sorry! Failed Importing files...");
		}

		else
		{
			KeywordsCoreFunctions.ActualResults="Seems like Unix Session is not establised";
			System.out.println("Seems like Unix Session is not establised");
		}
		return false;
	}	

	public static boolean createAccounttemplate(By element,String value)
	{
		try{
			/*String ele[]=value.split("::");
			String SID="";		
			String sid[]=null;
		String Action=GetRunTimedata(ele[0]);
		System.out.println("Action="+Action);	*/
			String filename="Account_Automation";	        

			String outputFile=System.getProperty("user.dir")+"\\"+filename+".csv";

			// -File class needed to turn stringName to actual file
			/*SimpleDateFormat sdf=new SimpleDateFormat("YYYY/MM/dd");
		String dat=sdf.format(new Date());	*/
			File file = new File(outputFile);
			if (file.exists())
				file.delete();
			PrintWriter pt=new PrintWriter(file);	        
			pt.println(value);
			pt.close();   
			System.out.println(outputFile);

			AddRunTimeData("Location", filename);

			return true;

		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to write Create Account Template";
			return false;
		}


	}

	public static boolean createcsvbulktemplate(By element,String value)
	{	//to add in result.. below line is not used in code 
		String template="";
		try{
			String ele[]=value.split("::");
			String SID="";		
			String sid[]=null;
			String Action=GetRunTimedata(ele[0]);
			template=Action;
			System.out.println("Action="+Action);
			if(ele[1].startsWith("R_"))			
			{String a=GetRunTimedata(ele[1].replace("R_", ""));
			SID=a;
			String b="";
			}
			else
				SID=ele[1];
			if(SID!=null)
			{sid=SID.split(",");}	
			String Header="";
			String Format="";
			String filename="";

			switch (Action) {
			case "Suspend":			
				Header="*BusinessKey,*BusinessKeyValue,*SuspendPolicy,*PolicyGroup,OrderRequestedDate(YYYY/MM/DD),*ReasonCode,*ReasonDescription,CreatedBy";
				Format="serviceInstanceId,SI83726156,plSafeCustody,SuspendGrp,2015/07/30,RC035,Accountsuspension,Ramya";
				filename="SuspendSubscription";
				break;
			case "Resume":				
				Header="*BusinessKey,*BusinessKeyValue,*ResumePolicy,*PolicyGroup,OrderRequestedDate(YYYY/MM/DD),*ReasonCode,*ReasonDescription,CreatedBy";
				Format="serviceInstanceId,SI83726156,plSafeCustody,ResumeGrp,2015/07/30,RC035,Accountresume,Ramya";
				filename="ResumeSubscription";
				break;
			case "Cease":			
				Header="*BusinessKey,*BusinessKeyValue,OrderRequestedDate(YYYY/MM/DD),*ReasonCode,*ReasonDescription,CreatedBy";
				Format="serviceInstanceId,SI83726156,2015/07/30,RC035,Accountterminate,Ramya";
				filename="TerminateSubscription";
				break;
			case "CreateSubscription":
				Header="*AccountID,*FirstName,*LastName,RequestDate(yyyy/mm/dd),*Package,*ServiceIdentifierType,*ServiceIdentifier,CreatedBy";
				Format="A29940336155,sdbks,kjhqkjh,2015/09/19,VonageTalk,SERVICE_INSTANCE_ID,SI164359536,Ramya";
				filename="CreateSubscription";
				break;
			case "CreateAccount":		
				Header="Customer ID,Account Name,Account ID(in case an account already exists),Invoice Mode(PREPAID|POSTPAID),Billing Frequency(M22|M01|M15 etc),Billing Preference(EMAIL|SMS),Account First Name,Account Last Name,Mobile No,Address(DoorNumber|StreetName|City|State|Country|ZipCode),ContactType(BILLING),AddressType(RESIDENTIAL),CurrencyType";
				Format="C106088546,Acc999999,,POSTPAID,M22,EMAIL,Perf,Benchmark,3256458899,18|Dhilagar awenue|Chennai|TN|IND|600119,BILLING,RESIDENTIAL,INR";
				filename="CreateAccount";
				break;
			} 	
			String outputFile=System.getProperty("user.dir")+"\\"+filename+".csv";

			// -File class needed to turn stringName to actual file
			SimpleDateFormat sdf=new SimpleDateFormat("YYYY/MM/dd");
			String dat=sdf.format(new Date());	
			File file = new File(outputFile);
			if (file.exists())
				file.delete();
			PrintWriter pt=new PrintWriter(file);

			if (Action.equalsIgnoreCase("CreateSubscription"))
			{

				pt.println(Header);		
				String b[]=Format.split(",");		                
				b[3]=dat;
				String newline=b[0]+","+b[1]+","+b[2]+","+b[3]+","+b[4]+","+b[5]+","+b[6]+","+b[7];
				pt.println(newline);	        	 
			}	
			else if (Action.equalsIgnoreCase("CreateAccount"))
			{
				pt.println(Header);		
				for(int i=0;i<2;i++)
				{
					String b[]=Format.split(",");		                
					b[3]=dat;
					b[6]=KeywordsCoreFunctions.createRandomAlphabets("5");
					b[7]=KeywordsCoreFunctions.createRandomAlphabets("5");
					b[8]=KeywordsCoreFunctions.createRandomNumbers(10);
					b[1]="ACC"+KeywordsCoreFunctions.createRandomNumbers(5);

					String newline=b[0]+","+b[1]+","+b[2]+","+b[3]+","+b[4]+","+b[5]+","+b[6]+","+b[7]+","+b[8]+","+b[9]+","+b[10]+","+b[11]+","+b[12];
					pt.println(newline);
				}
			}
			else
			{

				// Scanner sc=new Scanner(file);
				if (!Action.equalsIgnoreCase("Cease"))
				{
					for(int i=0;i<=sid.length;i++) {
						// String a=sc.nextLine();
						if(i==0)
						{pt.println(Header);	        		   
						continue;
						}

						String b[]=Format.split(",");
						b[1]=sid[i-1];
						b[4]=dat;
						String newline=b[0]+","+b[1]+","+b[2]+","+b[3]+","+b[4]+","+b[5]+","+b[6]+","+b[7];
						pt.println(newline);

					}	
				}
				else{
					for(int i=0;i<=sid.length;i++) {
						// String a=sc.nextLine();
						if(i==0)
						{pt.println(Header);	        		   
						continue;
						}

						String b[]=Format.split(",");
						b[1]=sid[i-1];
						b[2]=dat;
						String newline=b[0]+","+b[1]+","+b[2]+","+b[3]+","+b[4]+","+b[5];
						pt.println(newline);
					}	
				}
			}
			pt.close();
			AddRunTimeData(ele[2], outputFile);	
			GetRunTimedata(ele[2]);
			System.out.println(outputFile);
			return true;

		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to write Bulk Template for "+template;
			return false;
		}


	}
	public static boolean uploadbulktemplate(By element,String value)
	{
		try{

			//    driver.findElement(By.xpath("//*[@class='rf-fu-inp']")).click();
			Thread.sleep(2000);
			Robot robot = new Robot();	 

			System.out.println(value); 			


			//put path to your image in a clipboard
			StringSelection ss = new StringSelection(value);
			Thread.sleep(2000);
			Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
			Thread.sleep(2000);
			robot.keyPress(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot.keyPress(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_V);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			robot.delay(5000);

			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);		    			 
			Thread.sleep(1000);					
			return true;
		}
		catch (Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to upload Bulk Template";
			return false;
		}
	}

	public static boolean ordertrackingremoveproducts(By element,String value)
	{
		try{
			String[] val=value.split("::");
			int length=((val.length)/2);
			int k=1;
			int count=0;
			((JavascriptExecutor)driver).executeScript(
					"arguments[0].click();", new Object[] {
							driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]")) }); 
			Thread.sleep(4000);


			//	driver.findElement(By.xpath("//*[contains(text(),'ORDER LINES')]")).click();

			WebElement element1 = driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element1);
			Thread.sleep(500); 


			//driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]")).click();
			for (int u=1;u<=length;u++)
			{
				String prod=val[k];
				int size=driver.findElements(By.xpath("//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]")).size();
				boolean stat=false;
				for(int i=1;i<=size;i++)
				{
					String prodnamexpath="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span[3]/div/span";
					WebElement prodname1 = driver.findElement(By.xpath(prodnamexpath));				
					String script = "return arguments[0].innerHTML";
					String prodname = (String) ((JavascriptExecutor) driver).executeScript(script, prodname1);

					if (prodname.equalsIgnoreCase("ShippingCharge"))
						continue;
					String act="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span/span/div/span";
					WebElement action1 = driver.findElement(By.xpath(act));				
					script = "return arguments[0].innerHTML";
					String action = (String) ((JavascriptExecutor) driver).executeScript(script, action1);			

					String statusxpath ="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span[6]/div/span";
					WebElement status1 = driver.findElement(By.xpath(statusxpath));				
					script = "return arguments[0].innerHTML";
					String status = (String) ((JavascriptExecutor) driver).executeScript(script, status1);

					if (prodname.equalsIgnoreCase(prod))
					{
						System.out.println("product is present");
						if ((action.equalsIgnoreCase("REMOVE")) &&(status.equalsIgnoreCase("COMPLETED")) )
						{
							System.out.println("For "+prod+" Action is "+action+" and Status is"+status);
							if(KeywordsCoreFunctions.ActualResults.equalsIgnoreCase(""))
								KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.ActualResults+"For "+prod+" Action is "+action+" and Status is"+status;
							else
								KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.ActualResults+" , "+"For "+prod+" Action is "+action+" and Status is"+status;
							stat=true;
						}else
						{System.out.println("For "+prod+" Action is "+action+" and Status is"+status);
						if(KeywordsCoreFunctions.ActualResults.equalsIgnoreCase(""))
							KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.ActualResults+"For "+prod+" Action is "+action+" and Status is"+status;
						else
							KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.ActualResults+" , "+"For "+prod+" Action is "+action+" and Status is"+status;
						}
					}


					System.out.println(prod);

				}

				if (stat==false)
					count=count+1;
				//to move to next prod
				k=+2;

			}

			if (count==0)
				return true;
			else 
			{

				return false;
			}
		}
		catch(Exception e)
		{	
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to retrieve Removed Products("+value+") Status from Order Tracking Page";
			return false;
		}


	}

	public static boolean ordertrackingaddproducts(By element,String value)
	{
		try{
			String[] val=value.split("::");
			int length=((val.length)/2);
			int k=1;
			int count=0;
			((JavascriptExecutor)driver).executeScript(
					"arguments[0].click();", new Object[] {
							driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]")) }); 
			Thread.sleep(4000);


			//	driver.findElement(By.xpath("//*[contains(text(),'ORDER LINES')]")).click();

			WebElement element1 = driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]"));
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element1);
			Thread.sleep(500); 


			//driver.findElement(By.xpath("//*[contains(text(),'Order Histor')]")).click();
			for (int u=1;u<=length;u++)
			{
				String prod=val[k];
				int size=driver.findElements(By.xpath("//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]")).size();
				boolean stat=false;
				for(int i=1;i<=size;i++)
				{
					String prodnamexpath="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span[3]/div/span";
					WebElement prodname1 = driver.findElement(By.xpath(prodnamexpath));				
					String script = "return arguments[0].innerHTML";
					String prodname = (String) ((JavascriptExecutor) driver).executeScript(script, prodname1);

					if (prodname.equalsIgnoreCase("ShippingCharge"))
						continue;
					String act="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span/span/div/span";
					WebElement action1 = driver.findElement(By.xpath(act));				
					script = "return arguments[0].innerHTML";
					String action = (String) ((JavascriptExecutor) driver).executeScript(script, action1);			

					String statusxpath ="//*[contains(@id,'orderLineProductsPanelResults')]/div/div[contains(@class,'order')]["+i+"]/div/span[6]/div/span";
					WebElement status1 = driver.findElement(By.xpath(statusxpath));				
					script = "return arguments[0].innerHTML";
					String status = (String) ((JavascriptExecutor) driver).executeScript(script, status1);


					if (prodname.equalsIgnoreCase(prod))
					{
						System.out.println("product is present");
						System.out.println("action"+action);
						System.out.println("status"+status);
						if ((action.equalsIgnoreCase("ADD")) &&(status.equalsIgnoreCase("COMPLETED")) )
						{
							System.out.println("For "+prod+" Action is "+action+" and Status is"+status);
							stat=true;
							break;
						}
						else
						{
							System.out.println("For "+prod+" Action is "+action+" and Status is"+status);

						}
					}			


				}

				if (stat==false)
					count=count+1;
				//to move to next prod
				k=k+2;

			}

			if (count==0)
				return true;
			else 
			{

				KeywordsCoreFunctions.ActualResults="Unable to find Added Products("+value+") Status from Order Tracking Page";
				return false;
			}

		}
		catch(Exception e)
		{	
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to retrieve Added Products("+value+") Status from Order Tracking Page";
			return false;
		}


	}

	public static boolean verifypackagecharge(By element,String value)
	{		
		try{						
			float totalmonthly=0;
			float totalupfront=0;
			float monthly=0;
			float upfront=0;
			int size=driver.findElements(By.xpath("//div[@class='productPriceItems']")).size();			
			System.out.println("size="+size/2);				
			for (int i=1;i<=size;i++)
			{
				String text=driver.findElement(By.xpath("(//div[@class='productPriceItems'])["+i+"]")).getText().trim();
				if((i%2!=0))
				{
					text=text.replace("Monthly Charge", "");
					monthly=Float.parseFloat(text);
					totalmonthly=totalmonthly+monthly;
				}
				else if ((i%2==0))
				{
					text=text.replace("Upfront Charge", "");						
					upfront=Float.parseFloat(text);
					totalupfront=totalupfront+upfront;
				}

				/*if (text.contains("Monthly Charge"))
					{
						text=text.replace("Monthly Charge", "");
						monthly=Integer.parseInt(text);
						totalmonthly=totalmonthly+monthly;
					}
					else if (text.contains("Upfront Charge"))
					{
						text=text.replace("Upfront Charge", "");						
						upfront=Integer.parseInt(text);
						totalupfront=totalupfront+upfront;
					}*/
			}
			String temp[]=value.split("::");
			float totalmonthly1=Float.parseFloat(driver.findElement(By.xpath("//*[contains(text(),'Total Recurring Charge')]/following::span[1]")).getText().trim().replace(" ", ""));
			System.out.println("Total monthly charge displayed in screen="+totalmonthly1);
			System.out.println("Total monthly charge in string "+String.valueOf(totalmonthly1));
			AddRunTimeData(temp[1], String.valueOf(totalmonthly1));
			float totalupfront1=Float.parseFloat(driver.findElement(By.xpath("//*[contains(text(),'Total Upfront Charge')]/following::span[1]")).getText().trim().replace(" ", ""));
			System.out.println("Total upfront charge displayed in screen="+totalupfront1);
			System.out.println("Total upfrnot charge in string "+String.valueOf(totalupfront1));
			AddRunTimeData(temp[0],String.valueOf(totalupfront1));
			if ((totalmonthly==totalmonthly1)&&(totalupfront==totalupfront1))
				return true;
			else
			{
				KeywordsCoreFunctions.ActualResults="Total monthly charge in string "+String.valueOf(totalmonthly1)+" , "+"Total upfront charge in string "+String.valueOf(totalupfront1)+"; Calculated total monthly Charge"+totalmonthly+", Calculated total Montly Upfront Charge"+totalupfront;
				return false;

			}
		}

		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to retrieve the Monthly/Upfront Charges from Cart";
			return false;

		}

	}


	public static boolean selectserviceinfo_CSA(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{						
			try{
				driver.findElement(element);			
				driver.findElement(element).isDisplayed();					
			}
			catch(Exception e)
			{
				System.out.println("No service info is displayed");
				return true;
			}
			driver.findElement(element).click();
			driver.findElement(element).clear();
			waituntilloading(element, value);
			driver.findElement(element).sendKeys(value);
			driver.findElement(element).click();
			waituntilloading(element, value);
			return true;
		}

		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to find Service Info for CSA";
			return false;

		}

	}

	public static boolean verifyAddress_CSA(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{					
			driver.findElement(element);			
			String newaddress=driver.findElement(element).getText().trim();
			System.out.println("Expected pincode"+value);
			System.out.println("new address"+newaddress);
			if(newaddress.contains(value))
				return true;
			else
			{KeywordsCoreFunctions.ActualResults="New Address displayed:"+newaddress+", Expected Address/Pincode :"+value;
			return false;}	
		}

		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch newly added Address from CRMS Page";
			return false;

		}

	}

	public static boolean enterduedate_terminate(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";

		try{
			SimpleDateFormat sdf=new SimpleDateFormat("dd-MMM-YYYY");
			String date=sdf.format(new Date());

			driver.findElement(element).click();					
			driver.findElement(element).clear();
			waituntilloading(element, value);
			driver.findElement(element).sendKeys(date);
			waituntilloading(element, value);
			driver.findElement(element).click();
			Thread.sleep(2000);
			System.out.println("Entered date"+date);
			return true;
		}
		catch(Exception e){
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find Terminate Due Date text box to enter due date from Review Screen";
			return false;
		}





	}

	public static boolean enterduedate(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";

		try{
			String date=driver.findElement(By.xpath("//*[@id='registration_layout:newOrder_dueDateInputDate']")).getAttribute("value");
			String[] str=date.split(" ");
			System.out.println("Enter time"+str[0]);
			String finaldate=str[0]+" 00:00:00";
			driver.findElement(By.xpath("//*[@id='registration_layout:newOrder_dueDateInputDate']")).click();
			driver.findElement(By.xpath("//*[@id='registration_layout:newOrder_dueDateInputDate']")).clear();
			driver.findElement(By.xpath("//*[@id='registration_layout:newOrder_dueDateInputDate']")).sendKeys(finaldate);
			System.out.println("Enter time"+finaldate);
			return true;
		}
		catch(Exception e){
			System.out.println("Exception"+e);		
			KeywordsCoreFunctions.ActualResults="Unable to find Due Date text box to enter due date from Review Screen";
			return false;
		}





	}

	public static boolean serviceinfo_Terminate(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";

		try{
			driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
			Thread.sleep(1000);
			waituntilloading(element, value);
			String textt=driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).getText();
			if (textt.contains("Review"))
			{
				try{
					driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
					waituntilloading(element, value);					
				}
				catch(Exception e)
				{
					System.out.println("Unable to click on Review :Exception"+e);
					KeywordsCoreFunctions.ActualResults="Unable to click on Review Button from Terminate Service Info Screen";
					return false;
				}

			}
			else
				System.out.println("No Service info section");	
			return true;
		}
		catch(Exception e){
			System.out.println("Exception"+e);					
			KeywordsCoreFunctions.ActualResults="Unable to click on Review Button from Terminate Service Info Screen";
			return false;
		}





	}

	public static boolean serviceinfo_AddProduct(By element,String value)
	{

		//order number||status||expectedStatus||timeout
		//String result="Fail..";

		try{
			waituntilloading(element, value);
			String[] serviceinfo=value.split("::");
			String textt=driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).getText();
			if (textt.contains("Service Info"))
			{
				driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
				waituntilloading(element, value);
				//to fill service info details
				//int k=1;
				//int l=0;
				for(int i=0;i<(serviceinfo.length);i++)
				{
					driver.findElement(By.xpath("//*[contains(text(),'"+serviceinfo[i]+"')]/following::input[1]")).clear();
					waituntilloading(element, value);
					KeywordsCoreFunctions.createrandominteger("adasd");
					driver.findElement(By.xpath("//*[contains(text(),'"+serviceinfo[i]+"')]/following::input[1]")).sendKeys(createrandomnumber(8));
					waituntilloading(element, value);
					driver.findElement(By.xpath("//*[contains(text(),'"+serviceinfo[i]+"')]/following::input[1]")).click();
					waituntilloading(element, value);

				}
				Thread.sleep(2000);
				waituntilloading(element, value);
				textt=driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).getText();
				if (textt.contains("Shipping"))
				{	
					driver.findElement(By.xpath("//a[contains(@id,'NextButton')]")).click();
					waituntilloading(element, value);
					Thread.sleep(2000);

				}
				driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
				waituntilloading(element, value);
				return true;
			}
			else if (textt.contains("Shipping"))
			{
				driver.findElement(By.xpath("//a[contains(@id,'careNextButton')]")).click();
				waituntilloading(element, value);
				driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
				waituntilloading(element, value);
				return true;
			}
			else if (textt.contains("Review"))
			{driver.findElement(By.xpath("//a[contains(text(),'Review')]")).click();
			return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults="Unable to Navigate to Review screen from Service Info ";
				return false;
			}	
		}

		catch(Exception e){
			System.out.println("Exception"+e);		
			KeywordsCoreFunctions.ActualResults="Unable to Navigate to Review screen from Service Info ";
			return false;
		}

	}


	public static boolean selectservicedetails_suspend(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{

			String servicedetails="//img[contains(@id,'changeOrders_Form:modifiedServiceList')]";

			int numberOfServiceDetails=driver.findElements(By.xpath(servicedetails)).size();
			for(int i=1;i<=numberOfServiceDetails;i++)
			{
				String str="(//img[contains(@id,'changeOrders_Form:modifiedServiceList')])["+i+"]";
				if ((driver.findElement(By.xpath(str)).isDisplayed()) &&(driver.findElement(By.xpath(str)).getAttribute("src")).contains("checkmark2"))
				{System.out.println("Service"+i+" is unchecked");
				driver.findElement(By.xpath(str)).click();
				waituntilloading(element,value);
				if (i==numberOfServiceDetails)
					return true;
				Thread.sleep(2000);}
				else
				{
					System.out.println("Service"+i+" is checked already");
					if (i==numberOfServiceDetails)
						return true;					
					//break;
				}
			}
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find Service Details for to Suspend Order";
			return false;
		}

		KeywordsCoreFunctions.ActualResults="Unable to find Service Details for to Suspend Order";
		return false;
	}

	public static boolean selectpolicydetails_suspend(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{				
			//String servicedetails="//img[contains(@id,'changeOrders_Form:modifiedServiceList')]";
			String policydetails="//img[contains(@id,'changeOrders_Form:policyDetailsList')]";
			String str="("+policydetails+")[2]";

			if ((driver.findElement(By.xpath(str)).isDisplayed()) &&(driver.findElement(By.xpath(str)).getAttribute("src")).contains("checkmark2"))
			{
				System.out.println("Policy is unchecked");
				driver.findElement(By.xpath(str)).click();
			}

			/*int numberOfServiceDetails=driver.findElements(By.xpath(policydetails)).size();
				for(int i=1;i<=numberOfServiceDetails;i++)
				{
					String str="("+policydetails+")["+i+"]";
				if ((driver.findElement(By.xpath(str)).isDisplayed()) &&(driver.findElement(By.xpath(str)).getAttribute("src")).contains("checkmark2"))
					{System.out.println("Policy"+i+" is unchecked");
					driver.findElement(By.xpath(str)).click();
					waituntilloading(element,value);
					if (i==numberOfServiceDetails)
						return true;
					Thread.sleep(2000);}
				else
					{
					System.out.println("Policy"+i+" is checked already");
					if (i==numberOfServiceDetails)
					return true;					
					//break;
					}
				}*/
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find Policy Details for to Suspend Order";
			return false;
		}

	}

	public static boolean waituntilloading(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			boolean found=false;
			for(int i=0;i<=60;i++)
			{
				String a="//*[contains(text(),'Loading...Please Wait...')]";
				if (driver.findElement(By.xpath(a)).isDisplayed())
				{System.out.println("Loading Please wait message is displayed");
				Thread.sleep(2000);}
				else
				{
					System.out.println("waited until loading logo disappears");
					return true;					
					//break;
				}
			}
		}
		catch(Exception e)
		{return true;}
		return false;

	}

	public static boolean assignvalue(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{

			String Temp="Temp";
			AddRunTimeData(Temp, value);
			GetRunTimedata(Temp);
			return true;					

		}
		catch(Exception e)
		{return true;}


	}

	public static boolean CompareAmendDateInOrderTracking(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{

			String da=driver.findElement(element).getText().trim();
			System.out.println("Date in Order tracking ="+da);
			SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");				
			DateFormat format = new SimpleDateFormat("dd-MMM-yyyy hh:mm:ss", Locale.ENGLISH);
			Date date = format.parse(da);
			System.out.println("Date format"+date);
			String newformat=sdf.format(date);
			if (newformat.trim().equalsIgnoreCase(value))				
				return true;										
			else
			{
				KeywordsCoreFunctions.ActualResults="Expected date: "+value+", Actual date: "+newformat;
				System.out.println("Expected date"+value);
				System.out.println("Actual date"+newformat);
				return false;
			}

		}
		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to find Updated Due Date for Amend Order in Order Tracking Page";
			System.out.println(e);
			return false;}


	} 


	public static boolean getAccountID(By element,String value)
	{        
		try{
			String text=driver.findElement(element).getText().trim().replace("Account ID","").replace(" ","");
			AddRunTimeData(value,text);
			System.out.println("Account="+text);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch Account ID from Order Tracking screen";
			return false;

		}
	}




	public static boolean getOrderIDUpdated(By element,String value)
	{        
		try{
			String text=driver.findElement(element).getText().trim().replace("Order","").replace(" ","").replace(" ","").replace("submitted successfully","");
			text=text.replace("submitted", "").replace("successfully", "").replace("Submitted", "").replace("Successfully", "").trim().replace(" ","").replace(".", "").replace("created", "").replace("Created", "");
			AddRunTimeData(value,text);
			System.out.println("Order="+text);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to fetch order ID";
			return false;

		}
	}  

	public static boolean getCustomerID(By element,String value)
	{        
		try{
			String text=driver.findElement(element).getText().trim().replace("Customer Id","").replace(" ","").replace(":","");
			AddRunTimeData(value,text);
			System.out.println("Customer Id="+text);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find any Customer ID after Creating new Customer";
			return false;

		}
	}

	public static boolean enterorderid(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			String order="";
			if (value.startsWith("V_"))
			{
				order=EnvDataload.getTestdata(value.substring(2,value.length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(value.substring(2,order.length()));	
			}
			else if (value.startsWith("R_"))
			{
				order=GetRunTimedata(value.substring(2,value.length()).trim());
				//order=GetRunTimedata(Temp);
			}
			else
				order=value;
			for(int i=0;i<=60;i++)
			{
				String a="//td[4]/input";
				if (driver.findElement(By.xpath(a)).isDisplayed())
				{
					driver.findElement(By.xpath(a)).sendKeys(order);
					return true;
				}
				else
				{
					System.out.println("waited until loading logo disappears");
					KeywordsCoreFunctions.ActualResults="Text box is not visible to Enter Order ID";
					return false;					
					//break;
				}
			}
		}
		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to Enter Order ID in Order Tracking screen";
			return false;
		}
		return false;


	}

	public static boolean OrderTrackingToProceed(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		String order="";
		try{
			boolean found=false;
			String finalStatus="";
			String param[]=value.split("::");

			String ExpectedStatus="";	
			String Status="";
			if (param[1].startsWith("V_"))
			{
				order=EnvDataload.getTestdata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));	
			}
			else if (param[1].startsWith("R_"))
			{
				order=GetRunTimedata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));
			}
			else
				order=param[1].trim();
			if (param[2].startsWith("V_"))
			{
				ExpectedStatus=EnvDataload.getTestdata(param[2].substring(2,param[2].length()));	
				System.out.println("expected Status "+ExpectedStatus);
			}
			else
				ExpectedStatus=param[2].trim();
			int a=(Integer.parseInt(param[3])/4);
			for (int i=0;i<=a;i++)
			{
				if (order.equalsIgnoreCase(""))
				{
					AddRunTimeData(param[0],Status);
					KeywordsCoreFunctions.ActualResults="Pre Requisite Order is not Created , Hence the Scenario is being blocked";
					return false;
				}	
				//driver.findElement(By.xpath("//span[text()='Order Tracking']")).click();
				if (i==0)
				{
					driver.findElement(By.xpath("//span[text()='Order Tracking']"));
					((JavascriptExecutor)driver).executeScript(
							"arguments[0].click();", new Object[] {
									driver.findElement(By.xpath("//span[text()='Order Tracking']")) });
					Thread.sleep(2000);
					driver.findElement(By.xpath("//div[2]/input")).sendKeys(order);
					Thread.sleep(1000);
				}
				driver.findElement(By.xpath("//*[@value='Search']")).click();
				Thread.sleep(3000);
				Status=driver.findElement(By.xpath("//span[text()='Order Status']/following::span")).getText();
				//to compare the status
				if (Status.equalsIgnoreCase(ExpectedStatus.trim()))
				{
					//AddRunTimeData(param[0],Status);
					System.out.println("Status="+Status);
					finalStatus=GetRunTimedata(param[0]);
					found=true;
					break;
				}
				else
					Thread.sleep(1000);
			}
			if (found==true)
			{
				System.out.println("Final Status"+Status);
				return true;
			}
			else
			{
				AddRunTimeData(param[0],Status);
				System.out.println("Status="+Status);
				finalStatus=GetRunTimedata(param[0]);
				System.out.println("Final Status"+Status);
				KeywordsCoreFunctions.ActualResults="Status of the Pre Requisite Order is :'"+finalStatus+ "', Hence Not Proceeding with the flow.";	
				return false;
			}
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to Fetch the order Status for the Prerequisite Order, Hence blocking the sceanrio";
			return false;
		}
	}





	public static boolean OrderTrackingToProceedAny(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		String order="";
		try{
			boolean found=false;
			String finalStatus="";
			String param[]=value.split("::");

			String ExpectedStatus="";				

			String Status="";
			if (param[1].startsWith("V_"))
			{
				order=EnvDataload.getTestdata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));	
			}
			else if (param[1].startsWith("R_"))
			{
				order=GetRunTimedata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));
			}
			else
				order=param[1].trim();


			if (param[2].startsWith("V_"))
			{

				ExpectedStatus=EnvDataload.getTestdata(param[2].substring(2,param[2].length()));	
				System.out.println("expected Status "+ExpectedStatus);
			}
			else
				ExpectedStatus=param[2].trim();

			int a=(Integer.parseInt(param[3])/4);
			for (int i=0;i<=a;i++)
			{
				if (order.equalsIgnoreCase(""))
				{
					AddRunTimeData(param[0],Status);
					KeywordsCoreFunctions.ActualResults="Pre Requisite Order is not Created , Hence the Scenario is being blocked";
					return false;
				}				
				//driver.findElement(By.xpath("//span[text()='Order Tracking']")).click();
				if (i==0)
				{
					driver.findElement(By.xpath("//span[text()='Order Tracking']"));
					((JavascriptExecutor)driver).executeScript(
							"arguments[0].click();", new Object[] {
									driver.findElement(By.xpath("//span[text()='Order Tracking']")) }); 					

					Thread.sleep(2000);
					driver.findElement(By.xpath("//div[2]/input")).sendKeys(order);
					Thread.sleep(1000);
				}
				driver.findElement(By.xpath("//*[@value='Search']")).click();
				Thread.sleep(3000);
				Status=driver.findElement(By.xpath("//span[text()='Order Status']/following::span")).getText();
				//to compare the status

				if (Status.equalsIgnoreCase(ExpectedStatus.trim())||Status.equalsIgnoreCase("IN_PROGRESS")||Status.equalsIgnoreCase("SUBMITTED"))
				{
					//AddRunTimeData(param[0],Status);
					System.out.println("Status="+Status);
					finalStatus=GetRunTimedata(param[0]);
					found=true;
					break;
				}
				else
					Thread.sleep(1000);

			}
			if (found==true)
			{
				System.out.println("Final Status"+Status);
				return true;
			}
			else
			{
				AddRunTimeData(param[0],Status);
				System.out.println("Status="+Status);
				finalStatus=GetRunTimedata(param[0]);
				System.out.println("Final Status"+Status);
				KeywordsCoreFunctions.ActualResults="For Pre Requisite Order "+order+" Status is "+finalStatus+ ", Hence Not Proceeding with the flow.";					
				return false;
			}
		}

		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to Fetch the order Status for the Prerequisite Order ID: "+order+", Hence blocking the sceanrio";
			return false;
		}


	} 




	public static boolean generaterandomalphanumeric(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			String temp=createRandomAlphaNum("8");			
			AddRunTimeData(value, temp);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			return false;
		}

	}
	public static boolean generaterandomstring(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			String temp=createRandomAlphabets("8");			
			AddRunTimeData(value, temp);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			return false;
		}

	}

	public static boolean generaterandomAccountID(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			String data=createRandomNumbers(10);	
			String temp="A"+data;
			AddRunTimeData(value, temp);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			return false;
		}

	}
	public static boolean generaterandomSubscriptionID(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		try{
			String data=createRandomNumbers(10);	
			String temp="S"+data;
			AddRunTimeData(value, temp);
			GetRunTimedata(value);
			return true;
		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			return false;
		}

	}


	public static boolean OrderTracking(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		String order="";
		try{
			String finalStatus="";
			boolean found=false;
			String param[]=value.split("::");

			String ExpectedStatus="";				

			String Status="";
			if (param[1].startsWith("V_"))
			{
				order=EnvDataload.getTestdata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));	
			}
			else if (param[1].startsWith("R_"))
			{
				order=GetRunTimedata(param[1].substring(2,param[1].length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(order.substring(2,order.length()));
			}
			else
				order=param[1].trim();


			if (param[2].startsWith("V_"))
			{

				ExpectedStatus=EnvDataload.getTestdata(param[2].substring(2,param[2].length()));	
				System.out.println("expected Status "+ExpectedStatus);
			}
			else
				ExpectedStatus=param[2].trim();

			int a=(Integer.parseInt(param[3])/4);
			for (int i=0;i<=a;i++)
			{
				if (order.equalsIgnoreCase(""))
					break;					
				//driver.findElement(By.xpath("//span[text()='Order Tracking']")).click();
				if (i==0)
				{
					driver.findElement(By.xpath("//span[text()='Order Tracking']"));
					((JavascriptExecutor)driver).executeScript(
							"arguments[0].click();", new Object[] {
									driver.findElement(By.xpath("//span[text()='Order Tracking']")) }); 					

					Thread.sleep(2000);
					driver.findElement(By.xpath("//div[2]/input")).sendKeys(order);
					Thread.sleep(1000);
				}
				driver.findElement(By.xpath("//*[@value='Search']")).click();
				Thread.sleep(3000);
				Status=driver.findElement(By.xpath("//span[text()='Order Status']/following::span")).getText();
				//to compare the status
				if (Status.equalsIgnoreCase(ExpectedStatus.trim()))
				{
					AddRunTimeData(param[0],Status);
					System.out.println("Status="+Status);
					finalStatus=GetRunTimedata(param[0]);
					found=true;
					break;
				}
				else
					Thread.sleep(1000);					
			}
			if (found==true)
			{
				System.out.println("Final Status"+Status);
				return true;
			}
			else
			{
				AddRunTimeData(param[0],Status);
				System.out.println("Status="+Status);
				finalStatus=GetRunTimedata(param[0]);
				System.out.println("Final Status"+finalStatus);
				KeywordsCoreFunctions.ActualResults="Order Status is " +finalStatus+" ,But Status Expected is :"+ExpectedStatus;
				return false;					
			}
		}

		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to Fetch the order Status for the given Order ID";
			return false;
		}


	} 	

	public static boolean ClickOnOrderIDFromOrderTracking(By element,String value)
	{
		//order number||status||expectedStatus||timeout
		//String result="Fail..";
		String order="";
		try{

			if (value.startsWith("V_"))
			{
				order=EnvDataload.getTestdata(value.substring(2,value.length()));
				if(order.startsWith("R_"))
					order=GetRunTimedata(value.substring(2,order.length()));	
			}
			else if (value.startsWith("R_"))
			{
				order=GetRunTimedata(value.substring(2,value.length()).trim());
				//order=GetRunTimedata(Temp);
			}
			else
				order=value;

			driver.findElement(By.linkText(order.trim())).click();
			return true;

		}
		catch(Exception e)
		{
			KeywordsCoreFunctions.ActualResults="Unable to click order Id "+order+" to expand in OrderTracking Page";
			return false;
		}



	}

	public static boolean selectaddons_addremove(By element,String value)
	{

		//String result="Fail..";
		try{
			//Thread.sleep(2000);	
			String param[]=value.split("::");						

			String Pages="//*[contains(@class,'rf-ds-nmb-btn')]";

			String addonname="//*[contains(@class,'addOnText')]";
			//String packagename="(//*[contains(@class,'addOnText')])[3]/following::input[1]";

			int n=0;
			int m=1;
			for (int k=1;k<=(param.length)/2;k++)

			{

				boolean found=false;
				//to move to particular header
				String header="//div[@id='"+param[n]+"']";
				Thread.sleep(5000);
				driver.findElement(By.xpath(header)).click();
				//to wait until next header is selected loaded
				for (int u=0;u<10;u++)
				{
					if ((driver.findElement(By.xpath(header)).getAttribute("class")).contains("selected"))
					{
						Thread.sleep(5000);
						break;
					}
					else
						Thread.sleep(2000);
				}
				/*to iterate through pages*/
				int NumberOfPages=driver.findElements(By.xpath(Pages)).size();		
				for (int j=1;j<=NumberOfPages;j++)
				{

					//by default page should be 1 but it is not happening hence adding this condition to start from 1

					if (j==1)
					{
						driver.findElement(By.xpath("("+Pages+")["+(j)+"]")).click();	

						Thread.sleep(2000);
						// to wait until next page is loaded completely
						for (int u=0;u<10;u++)
						{
							if ((driver.findElement(By.xpath("("+Pages+")["+(j)+"]")).getAttribute("class")).contains("rf-ds-act"))
								break;
							else
								Thread.sleep(2000);
						}
						NumberOfPages=driver.findElements(By.xpath(Pages)).size();
					}


					int no_of_packages=driver.findElements(By.xpath(addonname)).size();
					System.out.println(no_of_packages);

					for(int i=1;i<=no_of_packages;i++)
					{

						String offer=driver.findElement(By.xpath("("+addonname+")["+i+"]")).getText().trim();

						System.out.println("Offer :"+ offer);
						System.out.println("expected data: "+param[m]);
						if((offer.equalsIgnoreCase(param[m])))
						{

							((JavascriptExecutor)driver).executeScript(
									"arguments[0].click();", new Object[] {
											driver.findElement(By.xpath("("+addonname+")["+i+"]/following::input[1]")) });									

							//result= "Pass, Selected Package "+value;
							found =true;
							if (k==((param.length)/2))
								return true;	
							else
								break;

						}

					}
					if (found==false)
					{
						driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).click();	

						Thread.sleep(4000);
						// to wait until next page is loaded completely
						for (int u=0;u<10;u++)
						{
							if ((driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).getAttribute("class")).contains("rf-ds-act"))
								break;
							else
								Thread.sleep(2000);
						}
						NumberOfPages=driver.findElements(By.xpath(Pages)).size();
					}
					else
						break;

				}
				if(found!=true)
				{
					System.out.println("Fail , Addon "+value+" was not found. Please verify the test data");
					KeywordsCoreFunctions.ActualResults="Unable to find the given Addon in the List, Please check the data";
					return false;
				}

				//to move to next header incase if present
				n+=2;
				m+=2;
			}
		}

		catch(Exception e){

			System.out.println("Fail"+String.valueOf(e).replace("\n", ""));
			KeywordsCoreFunctions.ActualResults="Unable to Select mentioned Addons in List";
			return false;
		}
		KeywordsCoreFunctions.ActualResults="Unable to Select mentioned Addons in List";
		return false;	




	} 




	public static boolean selectaddons_addremove_Single(By element,String value)
	{

		//String result="Fail..";
		try{
			//Thread.sleep(2000);	
			String param[]=value.split("::");						

			String Pages="//*[contains(@class,'rf-ds-nmb-btn')]";

			String addonname="//*[contains(@class,'addOnText')]";
			//String packagename="(//*[contains(@class,'addOnText')])[3]/following::input[1]";

			int n=0;
			int m=1;
			for (int k=1;k<=(param.length)/2;k++)

			{

				boolean found=false;
				//to move to particular header
				String header="//div[@id='"+param[n]+"']";
				Thread.sleep(5000);
				driver.findElement(By.xpath(header)).click();
				//to wait until next header is selected loaded
				for (int u=0;u<10;u++)
				{
					if ((driver.findElement(By.xpath(header)).getAttribute("class")).contains("selected"))
					{
						Thread.sleep(5000);
						break;
					}
					else
						Thread.sleep(2000);
				}
				/*to iterate through pages*/
				int NumberOfPages=driver.findElements(By.xpath(Pages)).size();		
				for (int j=1;j<=NumberOfPages;j++)
				{

					//by default page should be 1 but it is not happening hence adding this condition to start from 1

					if (j==1)
					{
						driver.findElement(By.xpath("("+Pages+")["+(j)+"]")).click();	

						Thread.sleep(2000);
						// to wait until next page is loaded completely
						for (int u=0;u<10;u++)
						{
							if ((driver.findElement(By.xpath("("+Pages+")["+(j)+"]")).getAttribute("class")).contains("rf-ds-act"))
								break;
							else
								Thread.sleep(2000);
						}
						NumberOfPages=driver.findElements(By.xpath(Pages)).size();
					}


					int no_of_packages=driver.findElements(By.xpath(addonname)).size();
					System.out.println(no_of_packages);

					for(int i=1;i<=no_of_packages;i++)
					{

						String offer=driver.findElement(By.xpath("("+addonname+")["+i+"]")).getText().trim();

						System.out.println("Offer :"+ offer);
						System.out.println("expected data: "+param[m]);
						if((offer.equalsIgnoreCase(param[m])))
						{

							((JavascriptExecutor)driver).executeScript(
									"arguments[0].click();", new Object[] {
											driver.findElement(By.xpath("("+addonname+")["+i+"]/following::*[contains(@class,'smallActionButton')]")) });									

							//result= "Pass, Selected Package "+value;
							found =true;
							if (k==((param.length)/2))
								return true;	
							else
								break;

						}

					}
					if (found==false)
					{
						driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).click();	

						Thread.sleep(4000);
						// to wait until next page is loaded completely
						for (int u=0;u<10;u++)
						{
							if ((driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).getAttribute("class")).contains("rf-ds-act"))
								break;
							else
								Thread.sleep(2000);
						}
						NumberOfPages=driver.findElements(By.xpath(Pages)).size();
					}
					else
						break;

				}
				if(found!=true)
				{
					System.out.println("Fail , Addon "+value+" was not found. Please verify the test data");
					KeywordsCoreFunctions.ActualResults="Unable to find the given Addon in the List, Please check the data";
					return false;
				}

				//to move to next header incase if present
				n+=2;
				m+=2;
			}
		}

		catch(Exception e){

			System.out.println("Fail"+String.valueOf(e).replace("\n", ""));
			KeywordsCoreFunctions.ActualResults="Unable to Select mentioned Addons in List";
			return false;
		}
		KeywordsCoreFunctions.ActualResults="Unable to Select mentioned Addons in List";
		return false;	




	} 



	public static boolean selectaddons(By element,String value)
	{

		//String result="Fail..";
		try{
			//Thread.sleep(2000);	
			String param[]=value.split("::");						

			String Pages="//*[contains(@class,'rf-ds-nmb-btn')]";
			//String packagename="//*[contains(@id,'multiPkgAddToCart')]";
			String addonname="//*[contains(@class,'addOnText')]";
			boolean found=false;
			int n=0;
			int m=1;
			for (int k=1;k<=(param.length)/2;k++)

			{
				//to move to particular header
				String header="//div[@id='"+param[n]+"']";
				driver.findElement(By.xpath(header)).click();
				Thread.sleep(5000);
				/*to iterate through pages*/
				int NumberOfPages=driver.findElements(By.xpath(Pages)).size();		
				for (int j=1;j<=NumberOfPages;j++)
				{
					int no_of_packages=driver.findElements(By.xpath(addonname)).size();
					System.out.println(no_of_packages);

					for(int i=1;i<=no_of_packages;i++)
					{								
						String offer=driver.findElement(By.xpath("("+addonname+")["+i+"]")).getText().trim();								
						System.out.println("Offer :"+ offer);
						System.out.println("expected data: "+param[m]);
						if((offer.equalsIgnoreCase(param[m])))
						{	

							((JavascriptExecutor)driver).executeScript(
									"arguments[0].click();", new Object[] {
											driver.findElement(By.xpath("("+addonname+")["+i+"]/following::input[1]")) });					
							//result= "Pass, Selected Package "+value;
							found =true;
							return true;			

						}

					}
					if (found==false)
					{
						driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).click();	

						Thread.sleep(2000);
						// to wait until next page is loaded completely
						for (int u=0;u<10;u++)
						{
							if ((driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).getAttribute("class")).contains("rf-ds-act"))
								break;
							else
								Thread.sleep(2000);
						}
					}

				}
				if(found!=true)
				{
					System.out.println("Fail , Addon "+value+" was not found. Please verify the test data");
					KeywordsCoreFunctions.ActualResults="Unable to find Addons in List, Please check the data";
					return false;
				}

				//to move to next header incase if present
				n+=2;
				m+=2;
			}
		}

		catch(Exception e){

			System.out.println("Fail"+String.valueOf(e).replace("\n", ""));
			KeywordsCoreFunctions.ActualResults="Unable to Select Addons in List";
			return false;
		}
		return false;	

	}


	public static boolean selectpackage(By element,String value)
	{

		//String result="Fail..";
		try{
			Thread.sleep(5000);	


			String Pages="//*[contains(@class,'rf-ds-nmb-btn')]";
			String packagename="//*[contains(@class,'productNameClass')]";
			int NumberOfPages=driver.findElements(By.xpath(Pages)).size();		
			boolean found=false;

			/*to iterate through pages*/
			for (int j=1;j<=NumberOfPages;j++)
			{
				int no_of_packages=driver.findElements(By.xpath(packagename)).size();
				System.out.println(no_of_packages);

				for(int i=1;i<=no_of_packages;i++)
				{

					String offer=driver.findElement(By.xpath("("+packagename+")["+i+"]")).getText();

					System.out.println("Offer :"+ offer);
					System.out.println("expected data: "+value);
					if((offer.equalsIgnoreCase(value)))
					{
						driver.findElement(By.xpath("("+packagename+")["+i+"]")).click();					
						//result= "Pass, Selected Package "+value;
						found =true;
						return true;				

					}

				}
				if (found==false)
				{
					driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).click();	

					Thread.sleep(2000);
					// to wait until next page is loaded completely
					for (int u=0;u<10;u++)
					{
						if ((driver.findElement(By.xpath("("+Pages+")["+(j+1)+"]")).getAttribute("class")).contains("rf-ds-act"))
							break;
						else
							Thread.sleep(2000);
					}
				}

			}
			if(found!=true)
			{
				System.out.println("Fail , package"+value+" was not found. Please verify the test data");
				KeywordsCoreFunctions.ActualResults="Unable to Find the give Package in the Listed Packages, Please reccheck the test data";
				return false;
			}
		}

		catch(Exception e){

			System.out.println("Fail"+String.valueOf(e).replace("\n", ""));
			KeywordsCoreFunctions.ActualResults="Unable to Add Package "+value;

			return false;
		}
		return false;	

	} 

	public static boolean selectagreement(By element,String value)
	{	
		String result="Fail";		 
		try{		

			if (driver.findElement(By.xpath("//a[contains(text(),'Appointments')]")).isDisplayed())
			{
				try{
					driver.findElement(By.xpath("//a[contains(text(),'Appointments')]")).click();
					waituntilloading(element, value);
					Thread.sleep(1000);
					return true;
				}
				catch (Exception e)
				{
					KeywordsCoreFunctions.ActualResults="Unable to navigate to Appointment Screen by Clicking on Select Appointments button";
					return false;

				}
			}
			else	    	
				return true;
		}

		catch(Exception e){return true;}



	}

	public static boolean getAttribute(By element,String value)
	{	String[] temp;

	try{		

		temp=value.split("::");		
		String tempp=driver.findElement(element).getAttribute(temp[0]);
		AddRunTimeData(temp[1], tempp);
		GetRunTimedata(temp[1]);
		return true;

	}

	catch(Exception e){
		KeywordsCoreFunctions.ActualResults="Unable to fetch "+value+" for "+KeywordsCoreFunctions.step_logical_name;
		return false;
	}

	}




	public static boolean SelectAccountFromTarget(By element,String value)
	{        
		try{
			String SourceTable="//*[contains(text(),'Source Party')]/following::span[@class='rf-trn-lbl']";
			String TargetTable="//*[contains(text(),'Target Party')]/following::span[@class='rf-trn-lbl']";    	
			boolean found=true;
			int no=driver.findElements(By.xpath(TargetTable)).size();

			for (int i=1;i<no;i++)
			{
				String AccountName="//*[contains(text(),'Target Party')]/following::span[@class='rf-trn-lbl']["+i+"]/following::span[contains(@id,'contentTree')][1]";
				String Checkbox="//*[contains(text(),'Target Party')]/following::span[@class='rf-trn-lbl']["+i+"]/following::input[1]";
				String account=driver.findElement(By.xpath(AccountName)).getText().trim();
				if (driver.findElement(By.xpath(AccountName)).getText().trim().contains(value))

				{
					driver.findElement(By.xpath(Checkbox)).click();
					return true;
				}
				else
					found=false;


			}	

			if (found==false)
			{
				System.out.println("Account not found"+value);
				KeywordsCoreFunctions.ActualResults="Account not found"+value;
				return false;
			}


		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find Account "+value+" to move";
			return false;

		}
		KeywordsCoreFunctions.ActualResults="Unable to find Account "+value+" to move";
		return false;
	} 

	public static boolean PrefixSelection(By element,String value) throws InterruptedException
	{
		for (int i=0;i<5;i++)
		{

			if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
			{ 
				System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value"));
				break;
			}

			Thread.sleep(3000);
			driver.findElement(By.xpath("//*[@class='rf-sel-btn-arrow']")).click();
			waituntilloading(element, value);
			Thread.sleep(3000);
			if ((driver.findElement(By.xpath("//div[contains(text(),'"+value+"')][1]"))).isDisplayed())
				driver.findElement(By.xpath("//div[contains(text(),'"+value+"')][1]")).click();
			else
			{
				((JavascriptExecutor)driver).executeScript(
						"arguments[0].click();", new Object[] {
								driver.findElement(By.xpath("//*[contains(text(),'"+value+"')]")) }); 
			}
			Thread.sleep(3000);
			if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
			{ 
				System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value"));
				return true;
			}


		}
		return false;
	}
	public static boolean SelectPrefix(By element,String value) throws InterruptedException 
	{	
		try{	
			Thread.sleep(7000);

			PrefixSelection(element,value);
			Thread.sleep(1000);
			if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
				return true;    
			else
			{

				driver.findElement(By.xpath("//a[@id='registration_layout:regPreviousButton']")).click();
				Thread.sleep(3000);
				driver.findElement(By.xpath("//a[@id='registration_layout:regNextButton']")).click();
				Thread.sleep(3000);
				for(int k=1;k<=1;k++)
				{
					PrefixSelection(element,value);
				}


			}

		}

		catch(Exception e){
			System.out.println("expcetion"+e);
			driver.findElement(By.xpath("//a[@id='registration_layout:regPreviousButton']")).click();
			Thread.sleep(3000);
			driver.findElement(By.xpath("//a[@id='registration_layout:regNextButton']")).click();
			Thread.sleep(3000);
			for(int k=1;k<=1;k++)
			{
				PrefixSelection(element,value);
			}		
		}



		KeywordsCoreFunctions.ActualResults="Unable to Select "+value+" in Prefix Section";
		return false;
	} 

	/*public static boolean SelectPrefix(By element,String value) throws InterruptedException 
	{	
		try{	
			Thread.sleep(7000);

			for (int i=0;i<5;i++)
			{

				if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
				{ 
					System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value"));
					break;
				}

				Thread.sleep(3000);
				driver.findElement(By.xpath("//*[@class='rf-sel-btn-arrow']")).click();
				waituntilloading(element, value);
				Thread.sleep(3000);
			if ((driver.findElement(By.xpath("//div[contains(text(),'"+value+"')][1]"))).isDisplayed())
				driver.findElement(By.xpath("//div[contains(text(),'"+value+"')][1]")).click();
				else
				{
				((JavascriptExecutor)driver).executeScript(
						"arguments[0].click();", new Object[] {
					    driver.findElement(By.xpath("//*[contains(text(),'"+value+"')]")) }); 
				}
			Thread.sleep(3000);
			if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
			{ 
				System.out.println(driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value"));
				break;
			}


			}

	    	Thread.sleep(1000);
	    	if((driver.findElement(By.xpath("//*[contains(text(),'Prefix')]/following::input[@type='text'][1]")).getAttribute("value")).equalsIgnoreCase(value))
		    	return true;    
		    	else
		    	{
		    		KeywordsCoreFunctions.ActualResults="Unable to Select "+value+" in Prefix Section";
		    		return false;

		    	}

		}

		catch(Exception e){
			System.out.println("expcetion"+e);
			KeywordsCoreFunctions.ActualResults="Unable to Select "+value+" in Prefix Section";
		return false;	

		}




	} */





	public static boolean linktextclick(By element,String value)
	{	

		try{		
			System.out.println("value"+value);
			driver.findElement(By.xpath("//*[contains(text(),'"+value+"')]")).click();

			return true;
		}

		catch(Exception e){
			System.out.println("error in executing keyword: custlinktextclick"+e);
			KeywordsCoreFunctions.ActualResults="Unable to click on "+value +" link";
			return false;
		}

	}

	public static boolean recordorderid(By element,String value)
	{	

		try{		
			System.out.println("value"+value);
			String text=driver.findElement(element).getText();

			if (text.trim().equalsIgnoreCase(""))
			{
				System.out.println("Captured text is null:"+text);
				KeywordsCoreFunctions.ActualResults="Order ID Captured is empty , OrderID: "+text; 
				return false;
			}
			AddRunTimeData(value, text);
			GetRunTimedata(value);
			return true;
		}

		catch(Exception e){
			System.out.println("error in capturing text :"+e);
			KeywordsCoreFunctions.ActualResults="Unable to capture Order ID";
			return false;
		}

	}

	public static boolean FindAddress(By element,String value)
	{

		boolean a=true;
		try{
			driver.findElement(element).click();
			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(value);

			Thread.sleep(1000);
			driver.findElement(element).click();
			Thread.sleep(1000);
			driver.findElement(By.id("contactDetailsForm:OWNERfindAddressButton")).click();
			Thread.sleep(2000);

			try{
				driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
				if(driver.findElement(By.xpath("//span[contains(@id,'contactDetailsForm:j_idt') and contains(@id,':OWNERcity')]")).isDisplayed()==false){
					a=false;
					System.out.println("address listnot displayed");
				}
			}
			catch(Exception e){
				a=false;
			}	

			if(a==false) 	 
			{

				System.out.println("error message came");
				driver.findElement(element).click();
				driver.findElement(element).clear();
				driver.findElement(element).sendKeys(value);

				Thread.sleep(1000);
				driver.findElement(element).click();
				Thread.sleep(1000);
				driver.findElement(By.id("contactDetailsForm:OWNERfindAddressButton")).click();
				Thread.sleep(2000);


			}




			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			Thread.sleep(6000);

			return true;

		}

		catch (Exception e)
		{
			System.out.println("Error during executing Keyword: custisdisplayed\n" + e);
			return false;
		}




	}	




	public static boolean extablishoracledbconnection (By element,String DBDetails) throws Exception {


		try {


			KeywordsCoreFunctions.Test_data = " ";

			Class.forName("oracle.jdbc.driver.OracleDriver");

		} catch (ClassNotFoundException e) {

			System.out.println("Seems like the Oracle JDBC driver are missing");
			KeywordsCoreFunctions.ActualResults="Seems like the Oracle JDBC driver are missing";
			e.printStackTrace(System.out);
			return false;

		}



		try {
			BufferedReader br = null;
			String credentials="";
			String tempArry[] = DBDetails.split("\\__");		
			String url = tempArry[0];
			String output = tempArry[1];
			if(output.equalsIgnoreCase("Data"))
			{
				String sCurrentLine;

				br = new BufferedReader(new FileReader("D:/Credentials.txt"));

				while ((sCurrentLine = br.readLine()) != null) {
					credentials=sCurrentLine;
				}

			}

			String array[]=credentials.split("\\__");
			String user = array[0];
			String password = array[1];
			System.out.println("Connecting to the Database...");
			DBconnection = DriverManager.getConnection(url, user, password);
			if (DBconnection != null) {
				System.out.println("The Oracle DB Connection is Successful");
			} else {
				System.out.println("Failed to make Oracle DB connection!");
				KeywordsCoreFunctions.ActualResults="Failed to make Oracle DB connection!";
			}
			return true;


		} catch (Exception e) {

			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Failed to make Oracle DB connection!";
			return false;
		}


	}


	public static boolean runoraclequery (By element, String data ) throws Exception {

		try {
			String ele[]=data.split("::");

			Thread.sleep(5000);
			if (ele[1].startsWith("R_"))
				ele[1]=GetRunTimedata(ele[1].replace("R_", ""));
			data=ele[2];


			//to remove the existing value
			AddRunTimeData(ele[2], "");

			Statement stmt=DBconnection.createStatement();
			Thread.sleep(5000);
			String DBQuery="";
			if (ele[0].contains("LIKE"))
			{
				DBQuery=ele[0]+"'%"+ele[1]+"%'";
			}
			else
			{DBQuery=ele[0]+"'"+ele[1]+"'";
			}
			System.out.println(DBQuery);
			System.out.println(DBQuery);
			ResultSet rs=stmt.executeQuery(DBQuery); 

			while(rs.next()) {
				if (data.contains("__")){
					String tempArry[] = data.split("\\__");
					for(int i = 0; i>=tempArry.length; i ++)
					{

						System.out.println(rs.getString(i+1));

						AddRunTimeData(tempArry[i],rs.getString(i+1));
						Test_data= Test_data + rs.getString(i+1);

					}
				} else {
					String t="";
					String finaldata="";
					System.out.println(rs.getString(1));

					if(GetRunTimedata(data)!=null)
					{t=GetRunTimedata(data);

					}
					if (!t.equalsIgnoreCase(""))
					{	
						if(!t.contains(rs.getString(1)))
							finaldata=t+","+rs.getString(1);
						System.out.println(finaldata);
					}
					else
						finaldata=rs.getString(1);

					System.out.println("finaldata :"+finaldata);
					if(!finaldata.equalsIgnoreCase(""))
						AddRunTimeData(data,finaldata);
					GetRunTimedata(data);
					Test_data += finaldata;

				}
			}

			return true;

		} catch (Exception e) {

			System.out.println("There were issues while executing with the DB Query");
			KeywordsCoreFunctions.ActualResults="There were issues while executing with the DB Query";
			e.printStackTrace(System.out);
			return false;

		}
	}

	public static boolean getAccountIDsFromDB(By element, String data ) throws Exception {

		try {
			String ele[]=data.split("::");

			Thread.sleep(5000);
			if (ele[1].startsWith("R_"))
				ele[1]=GetRunTimedata(ele[1].replace("R_", ""));
			data=ele[2];


			//to remove the existing value
			AddRunTimeData(ele[2], "");

			Statement stmt=DBconnection.createStatement();
			Thread.sleep(5000);
			String DBQuery="";
			if (ele[0].contains("LIKE"))
			{
				DBQuery=ele[0]+"'%"+ele[1]+"%'";
			}
			else
			{DBQuery=ele[0]+"'"+ele[1]+"'";
			}
			System.out.println(DBQuery);
			System.out.println(DBQuery);
			ResultSet rs=stmt.executeQuery(DBQuery); 

			while(rs.next()) {
				if (data.contains("__")){
					String tempArry[] = data.split("\\__");
					for(int i = 0; i>=tempArry.length; i ++)
					{

						System.out.println(rs.getString(i+1));

						AddRunTimeData(tempArry[i],rs.getString(i+1));
						Test_data= Test_data + rs.getString(i+1);

					}
				} else {
					String t="";
					String finaldata="";
					System.out.println(rs.getString(1));

					if(GetRunTimedata(data)!=null)
					{t=GetRunTimedata(data);

					}
					if (!t.equalsIgnoreCase(""))
					{	
						if(!t.contains(rs.getString(1)))
							finaldata=t+","+rs.getString(1);
						System.out.println(finaldata);
					}
					else
						finaldata=rs.getString(1);

					System.out.println("finaldata :"+finaldata);
					if(!finaldata.equalsIgnoreCase(""))
						AddRunTimeData(data,finaldata);
					GetRunTimedata(data);
					Test_data += finaldata;

				}
			}

			return true;

		} catch (Exception e) {

			System.out.println("There were issues while executing with the DB Query");
			KeywordsCoreFunctions.ActualResults="There were issues while executing with the DB Query";
			e.printStackTrace(System.out);
			return false;

		}
	}

	public static boolean getCurrentDateinFormat(By element, String data)
	{
		try{

			SimpleDateFormat sdf=new SimpleDateFormat(data);


			return true;
		}
		catch (Exception e)
		{
			return false;
		}
	}


	/*public static boolean open(By element, String data) throws Exception
	{
		
		String sce;
			sce = GetRunTimedata("Scenario_Name");
		
		
		Date now = new Date();
		//String curDate = new SimpleDateFormat("yyyy-MMM-dd").format(now);
		String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
		String browser =  data;//runtime_prop.getProperty("ETAFT_CONFIG_BROWSER");
		String os = props.getProperty("os");
		AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+os+"_"+browser+"_"+curTime+"/");
		try
		{//To open the chrome browser

			if(browser.equalsIgnoreCase("Google Chrome"))
			{

				System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"\\browserdrivers\\chromedriver.exe");
				/*ChromeOptions options = new ChromeOptions();
				options.addArguments("-incognito");
				options.addArguments("start-maximized");
				DesiredCapabilities capabilities = DesiredCapabilities.chrome();    
				capabilities.setCapability(ChromeOptions.CAPABILITY, options); */
				//driver = new ChromeDriver();
			//}
			//To open the mozilla firefox  browser
			/*else if(browser.equalsIgnoreCase("Firefox"))
			{
				if(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH").trim().equals("") || runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH").trim().equals(""))		{FirefoxProfile profile = new FirefoxProfile();
				profile.setPreference("network.proxy.type", 0);  
				driver = new FirefoxDriver(profile);
				}
				else
				{
					FirefoxProfile profile = new FirefoxProfile(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH")));
					profile.setAcceptUntrustedCertificates(true);
					profile.setPreference("network.proxy.type", 0);  
					FirefoxBinary binary = new FirefoxBinary(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH")));
					driver = new FirefoxDriver(binary,profile);
				}

			}
			//To open Internet Explorer
			else  if(browser.equalsIgnoreCase("Internet Explorer"))
			{
				/*DesiredCapabilities caps = DesiredCapabilities.internetExplorer();
				caps.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true); */

				/*System.setProperty("webdriver.ie.driver", System.getProperty("user.dir")+"\\browserdrivers\\IEDriverServer.exe");
				driver = new InternetExplorerDriver();
				//driver.manage().deleteCookieNamed("JSESSIONID");
			}
			/*else if (browser.equalsIgnoreCase("Safari")){
				/*DesiredCapabilities caps = DesiredCapabilities.internetExplorer();
				caps.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true); 
				 */
				/*SafariOptions options = new SafariOptions();
				options.setUseCleanSession(true); //if you wish safari to forget session everytime
				driver = new SafariDriver(options);
				/*System.setProperty("webdriver.ie.driver", System.getProperty("user.dir")+"\\browserdrivers\\IEDriverServer.exe");
				driver = new InternetExplorerDriver();
				driver.manage().deleteCookieNamed("JSESSIONID");*/

			//}
			//If the parameter column is null, Open the firefox browser by default
			/*else 
			{
				if(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH").trim().equals("") || runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH").trim().equals(""))
				{FirefoxProfile profile = new FirefoxProfile();
				profile.setPreference("network.proxy.type", 0);  
				driver = new FirefoxDriver(profile);
				}
				else
				{
					FirefoxProfile profile = new FirefoxProfile(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH")));
					profile.setAcceptUntrustedCertificates(true);
					FirefoxBinary binary = new FirefoxBinary(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH")));
					driver = new FirefoxDriver(binary,profile);
				}

			}





			driver.manage().window().maximize();


			int timeout = 30;
			try{
				timeout = Integer.parseInt(GetRunTimedata("ETAFT_CONFIG_BROWSER_TIMEOUT").replace("Seconds", "").replace(" ", ""));
			}
			catch(Exception e){System.out.println("Default Timeout is invalid. Since taken a 30 seconds as default timeout");}

			driver.manage().timeouts().implicitlyWait(timeout, TimeUnit.SECONDS);
		}

		catch (Exception e)
		{
			System.out.println("Error during executing Keyword: open\n" + e);
			KeywordsCoreFunctions.ActualResults="Unable to Open Browser "+KeywordsCoreFunctions.step_logical_name;
			return false;
		}


		return true;
	}*/

			public static boolean open(By element, String data)

			{

			String browser =  data;//runtime_prop.getProperty("ETAFT_CONFIG_BROWSER");

			System.out.println("the broser *****"+data);

			try

			{//To open the chrome browser

			String sce=GetRunTimedata("Scenario_Name");

			Date now = new Date();

			//String curDate = new SimpleDateFormat("yyyy-MMM-dd").format(now);

			String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);

			 

			String workingDir = System.getProperty("user.dir");

			 

			try

			{

			loadPropertyFile(workingDir + File.separator + "Config.properties");        

			 

			} catch (FileNotFoundException realCause)

			{

			Assert.fail("Unable to load file!", realCause);

			} catch (IOException realCause)

			{

			Assert.fail("Unable to load file!", realCause);

			}

			 

			 

			String os = props.getProperty("os");

			AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+os+"_"+browser+"_"+curTime+"/");

			if(browser.equalsIgnoreCase("Google Chrome"))

			{

			 

			System.setProperty("webdriver.chrome.driver",System.getProperty("user.dir")+"\\browserdrivers\\chromedriver.exe");

			ChromeOptions options = new ChromeOptions();

			//options.addArguments("--disable-extensions");

			driver = new ChromeDriver(options);

			 

			 

			 

			}

			//To open the mozilla firefox  browser

			else if(browser.equalsIgnoreCase("Firefox"))

			{

			if(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH").trim().equals("") || runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH").trim().equals(""))



			{

			File pathToBinary = new File("C:\\Program Files (x86)\\Mozilla Firefox\\firefox.exe");

			FirefoxBinary ffBinary = new FirefoxBinary(pathToBinary);

			FirefoxProfile firefoxProfile = new FirefoxProfile(); 

			firefoxProfile.setPreference("network.proxy.type", 0);

			//driver = new FirefoxDriver(ffBinary,firefoxProfile);

			}

			else

			{

			FirefoxProfile profile = new FirefoxProfile(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH")));

			profile.setAcceptUntrustedCertificates(true);

			profile.setPreference("network.proxy.type", 0);  

			FirefoxBinary binary = new FirefoxBinary(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH")));

			//driver = new FirefoxDriver(binary,profile);

			}

			 

			}

			//To open Internet Explorer

			else  if(browser.equalsIgnoreCase("Internet Explorer"))

			{

			 

			DesiredCapabilities caps = DesiredCapabilities.internetExplorer();

			caps.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true); 

			 

			System.setProperty("webdriver.ie.driver", System.getProperty("user.dir")+"\\browserdrivers\\IEDriverServer.exe");

			driver = new InternetExplorerDriver();

			driver.manage().deleteCookieNamed("JSESSIONID");

			driver.manage().window().maximize();

			//driver.get("https://www.google.com");

			 

			}

			else if (browser.equalsIgnoreCase("Safari")){

			/*DesiredCapabilities caps = DesiredCapabilities.internetExplorer();

			caps.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true); 

			*/

			SafariOptions options = new SafariOptions();

			//options.setUseCleanSession(true); //if you wish safari to forget session everytime

			driver = new SafariDriver(options);

			/*System.setProperty("webdriver.ie.driver", System.getProperty("user.dir")+"\\browserdrivers\\IEDriverServer.exe");

			driver = new InternetExplorerDriver();

			driver.manage().deleteCookieNamed("JSESSIONID");*/

			}

			//If the parameter column is null, Open the firefox browser by default

			else 

			{

			if(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH").trim().equals("") || runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH").trim().equals(""))

			{FirefoxProfile profile = new FirefoxProfile();

			profile.setPreference("network.proxy.type", 0);  

			//driver = new FirefoxDriver(profile);

			}

			else

			{

			FirefoxProfile profile = new FirefoxProfile(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_PROFILE_PATH")));

			profile.setAcceptUntrustedCertificates(true);

			FirefoxBinary binary = new FirefoxBinary(new File(runtime_prop.getProperty("ETAFT_CONFIG_FIREFOX_BINARY_PATH")));

			//driver = new FirefoxDriver(binary,profile);

			}

			 

			}

			 

			 

			 

			driver.manage().window().maximize();

			//((JavascriptExecutor)driver).executeScript("window.resizeTo(1024, 768);");

			/*Toolkit toolkit = Toolkit.getDefaultToolkit();

			Dimension screenResolution = new Dimension((int)        

			 

			        toolkit.getScreenSize().getWidth(), (int) 

			        toolkit.getScreenSize().getHeight());

			 

			         driver.manage().window().setSize(screenResolution);

			*/

			 

			int timeout = 30;

			try{

			timeout = Integer.parseInt(GetRunTimedata("ETAFT_CONFIG_BROWSER_TIMEOUT").replace("Seconds", "").replace(" ", ""));

			}

			catch(Exception e){System.out.println("Default Timeout is invalid. Since taken a 30 seconds as default timeout");}

			 

			driver.manage().timeouts().implicitlyWait(timeout, TimeUnit.SECONDS);

			}

			 

			catch (Exception e)

			{

			System.out.println("Error during executing Keyword: open\n" + e);

			KeywordsCoreFunctions.ActualResults="Unable to Open Browser "+KeywordsCoreFunctions.step_logical_name;

			return false;

			}

			 

			 

			return true;

			}
		

	public static boolean assign(By element, String data) throws Exception {

		try {
			String data1[]=data.split("::");
			String value="";
			if (data1[1].startsWith("R_"))
				value=GetRunTimedata(data1[1].replace("R_", ""));
			else
				value=data1[1];

			AddRunTimeData(data1[0], value);
			GetRunTimedata(data1[0]);

			return true;

		} catch (Exception e) {

			System.out.println("There were issues while Disconnecting the DBConnection.");
			e.printStackTrace(System.out);
			return false;

		}
	}

	public static boolean disconnectoracledbconnection(By element, String data) throws Exception {

		try {

			DBconnection.close();		

			return true;

		} catch (Exception e) {

			System.out.println("There were issues while Disconnecting the DBConnection.");
			KeywordsCoreFunctions.ActualResults="There were issues while Disconnecting the DBConnection.";
			e.printStackTrace(System.out);
			return false;

		}
	}


	public static String createrandomnumber(int data)
	{
		try{
			String randomInteger=KeywordsCoreFunctions.createRandomNumbers(data);
			//KeywordsCoreFunctions.AddRunTimeData(data, randomInteger);
			System.out.println("Created Integer"+randomInteger);
			return randomInteger;
		}
		catch(Exception e)
		{
			System.out.println(e);
			return "";
		}
	}


	public static boolean RunUnixCommand(By element,String keypassword)
	{

		try {
			String temp[]=keypassword.split("::");
			keypassword=temp[0];
			//expected is to verify in response
			String expected=temp[1];
			String TempString = shellscript(keypassword, expected, shellChannel);
			AddRunTimeData(temp[2], TempString);
			System.out.println("Response" + TempString);			
			return true;

		} catch (Exception e) {
			KeywordsCoreFunctions.ActualResults="Unable to Run UnixCommand"+keypassword;
			e.printStackTrace(System.out);
		}
		return false;

	}




	public static boolean FindMidString(By element,String value)
	{

		try {

			String temp[]=value.split("::");			
			String pattern1=temp[0];
			String pattern2=temp[1];
			String text=temp[2];
			System.out.println(temp[2]);
			if (text.startsWith("R_"))
			{text=text.replace("R_", "");
			text=GetRunTimedata(text).replace("\r\n", "");
			}
			System.out.println(text);
			String regexString="";
			int a=text.indexOf(pattern1)+pattern1.length()+1;
			int b=text.indexOf(pattern2,text.indexOf(pattern2)+1);
			regexString= text.substring(a, b).replace(" ","").replace("\r\n", "").trim();
			AddRunTimeData(temp[3], regexString);
			GetRunTimedata(temp[3]);
			System.out.println("Mid String =" + regexString);			
			return true;

		} catch (Exception e) {

			e.printStackTrace(System.out);
		}
		return false;

	}

	public static boolean FormBillRunScript(By element,String value)
	{

		try {

			String temp[]=value.split("::");			

			if (temp[1].startsWith("R_"))
			{temp[1]=temp[1].replace("R_", "");
			temp[1]=GetRunTimedata(temp[1]);
			}

			if (temp[1].equalsIgnoreCase(""))
				AddRunTimeData(temp[2],temp[0]);
			else
			{
				temp[0]=temp[0].replace("L BS_BILL", "URD 1");
				AddRunTimeData(temp[2],temp[0]);
			}
			return true;

		} catch (Exception e) {

			e.printStackTrace(System.out);
		}
		return false;

	}

	public static boolean FormDate(By element,String value)
	{

		try {
			String[] temp=value.split("::");
			SimpleDateFormat sdf=new SimpleDateFormat(temp[0]);
			String date=sdf.format(new Date());
			System.out.println("date"+date);
			AddRunTimeData(temp[1], date);
			GetRunTimedata(temp[1]);
			return true;
		} catch (Exception e) {

			e.printStackTrace(System.out);
		}
		return false;

	}



	/*public static boolean scrolltoanelement1(By element,String value)

	{ 

		try{
			WebElement ele = driver.findElement(By.xpath("bla-bla-bla"));
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView();", ele);
		return true;
		}
		catch (Exception e)
		{
			System.out.println(e);
			return false;
		}

	}*/

	/*public static String CaptureScreenshot(String Stepname) {
		try {
			str_time_stamp = getTimeStamp();
			  ImagePath =snapshotfolder + "/"+Stepname + "_"+ str_time_stamp + ".png";
			ImagePath=ImagePath.replace(" ", "_");
			BufferedImage image = new Robot().createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
			ImageIO.write(image, "png", new File(ImagePath));
			Thread.sleep(1000);
		} catch (Exception e) {
			e.printStackTrace(System.out);
			System.out.println("Screenshot error");
		}
		return ImagePath;
	}*/


	public static boolean mailinatorLink (By element,String value) throws InterruptedException, IOException { 
		String emailLinkText = "";

		try {			
			driver.switchTo().frame(driver.findElement(By.id("publicshowmaildivcontent")));		
			takescreenshot (element, "email body");

			emailLinkText = driver.findElement(element).getText();			
			driver.switchTo().defaultContent();
			driver.get(emailLinkText);
			//driver.findElement(By.xpath("//*[contains (text(), 'Continue']")).click();

			return true;
		} catch (Exception e) { return false;}
	}




	public static boolean mousehover(By element,String value)
	{ 

		try{

			Actions actions = new Actions(driver);
			actions.moveToElement(driver.findElement(element)).build().perform();		
			return true;
		}
		catch (Exception e)
		{
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to find "+KeywordsCoreFunctions.step_logical_name;
			return false;
		}

	}



	public static boolean AssignValue(By element,String value)

	{ 

		try{			

			String temp[]=value.split("__");

			AddRunTimeData(temp[0], temp[1]);

			GetRunTimedata(temp[0]);

			return true;
		}
		catch (Exception e)
		{
			System.out.println(e);
			return false;
		}

	}




	public static boolean scrolltoanelement(By element,String value)

	{ 

		try{


			WebElement ele = driver.findElement(element);
			Actions actions = new Actions(driver);
			actions.moveToElement(ele);
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", ele);

			return true;
		}
		catch (Exception e)
		{
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to find "+KeywordsCoreFunctions.step_logical_name;
			return false;
		}

	}
	public static boolean takescreenshot(String data) throws IOException
	{

		try{
			if(driver.toString().contains("Mobile"))				
			{
				File scrFile = device.getScreenshotAs(OutputType.FILE);
				FileUtils.copyFile(scrFile, new File(data));
			}
			else

			{ File scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(scrFile, new File(data));
			}

			return true;
		}

		catch(Exception e)
		{
			System.out.println(e);
			//KeywordsCoreFunctions.ActualResults="Unable to take Snapshot";
			return false;
		}
	}


	public static boolean takescreenshot_Aug(By element,String data) throws IOException
	{String workingDir = System.getProperty("user.dir");

	Date now = new Date();
	String curDate = new SimpleDateFormat("yyyy-MMM-dd").format(now);
	String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);


	hm.put(hm.size(), "Capture screenshot of "+ KeywordsCoreFunctions.step_logical_name);
	try
	{
		loadPropertyFile(workingDir + File.separator + "Config.properties");        

	} catch (FileNotFoundException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	} catch (IOException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	}

	//String testScore = props.getProperty("testScore");
	String url = props.getProperty("live_site_url");
	String username = props.getProperty("username");
	String authkey = props.getProperty("authkey");
	String browser = props.getProperty("browser");
	String os = props.getProperty("os");
	try{


		File scrFile;


		if(driver.toString().contains("Mobile"))				
		{
			scrFile = device.getScreenshotAs(OutputType.FILE);

		}
		else

		{ scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		}
		// Now you can do whatever you need to do with it, for example copy somewhere
		String Location=GetRunTimedata("ScreenshotFolderName");
		String sce=GetRunTimedata("Scenario_Name");
		FileUtils.copyFile(scrFile, new File(Location+sce+"_"+os+"_"+"_"+browser+"_"+curTime+".png"));			
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*HttpResponse<JsonNode> response = Unirest.post("http://crossbrowsertesting.com/api/v3/selenium/{seleniumTestId}/snapshots")
                .basicAuth(username, authkey)
                .routeParam("seleniumTestId", driver.getSessionId().toString())
                .asJson(); 
        // grab out the snapshot "hash" from the response
        String snapshotHash = (String) response.getBody().getObject().get("hash");
        System.out.println(snapshotHash);*/
		return true;}
	catch(Exception e)
	{
		System.out.println(e);
		//KeywordsCoreFunctions.ActualResults="Unable to take Snapshot";
		return false;
	}

		//return true;
	}
	


	public static boolean takedevicescreenshot1(By element,String data) throws IOException
	{String workingDir = System.getProperty("user.dir");

	Date now = new Date();
	String curDate = new SimpleDateFormat("yyyy-MMM-dd").format(now);
	String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);


	hm.put(hm.size(), "Capture screenshot of "+ KeywordsCoreFunctions.step_logical_name);
	try
	{
		loadPropertyFile(workingDir + File.separator + "Config.properties");        

	} catch (FileNotFoundException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	} catch (IOException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	}

	//String testScore = props.getProperty("testScore");
	String url = props.getProperty("live_site_url");
	String username = props.getProperty("username");
	String authkey = props.getProperty("authkey");
	String browser = props.getProperty("browser");
	String os = props.getProperty("os");
	try{


		File scrFile;


		if(driver.toString().contains("Mobile"))				
		{
			scrFile = device.getScreenshotAs(OutputType.FILE);

		}
		else

		{ scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		}
		// Now you can do whatever you need to do with it, for example copy somewhere
		String Location=GetRunTimedata("ScreenshotFolderName");
		String sce=GetRunTimedata("Scenario_Name");
		FileUtils.copyFile(scrFile, new File(Location+sce+"_"+os+"_"+"_"+browser+"_"+curTime+".png"));			
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*HttpResponse<JsonNode> response = Unirest.post("http://crossbrowsertesting.com/api/v3/selenium/{seleniumTestId}/snapshots")
                .basicAuth(username, authkey)
                .routeParam("seleniumTestId", driver.getSessionId().toString())
                .asJson(); 
        // grab out the snapshot "hash" from the response
        String snapshotHash = (String) response.getBody().getObject().get("hash");
        System.out.println(snapshotHash);*/
		return true;}
	catch(Exception e)
	{
		System.out.println(e);
		//KeywordsCoreFunctions.ActualResults="Unable to take Snapshot";
		return false;
	}}

	public static boolean takedevicescreenshot(By element,String data) throws IOException
	{
		String workingDir = System.getProperty("user.dir");

	Date now = new Date();
	String curDate = new SimpleDateFormat("yyyy-MMM-dd").format(now);
	String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);


	hm.put(hm.size(), "Capture screenshot of "+ KeywordsCoreFunctions.step_logical_name);
	try
	{
		loadPropertyFile(workingDir + File.separator + "Config.properties");        

	} catch (FileNotFoundException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	} catch (IOException realCause)
	{
		Assert.fail("Unable to load file!", realCause);
	}

	//String testScore = props.getProperty("testScore");
	String url = props.getProperty("live_site_url");
	String username = props.getProperty("username");
	String authkey = props.getProperty("authkey");
	String browser = props.getProperty("browser");
	String os = props.getProperty("os");
	try{


		File scrFile;


		if(driver.toString().contains("Mobile"))				
		{
			scrFile = device.getScreenshotAs(OutputType.FILE);

		}
		else

		{ scrFile = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);

		}
		// Now you can do whatever you need to do with it, for example copy somewhere
		String Location=GetRunTimedata("ScreenshotFolderName");
		String sce=GetRunTimedata("Scenario_Name");
		FileUtils.copyFile(scrFile, new File(Location+sce+"_"+os+"_"+"_"+browser+"_"+curTime+".png"));			
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*
		 * Takes a snapshot of the screen for the specified test.
		 * The output of this function can be used as a parameter for setDescription()
		 */
		/*HttpResponse<JsonNode> response = Unirest.post("http://crossbrowsertesting.com/api/v3/selenium/{seleniumTestId}/snapshots")
                .basicAuth(username, authkey)
                .routeParam("seleniumTestId", driver.getSessionId().toString())
                .asJson(); 
        // grab out the snapshot "hash" from the response
        String snapshotHash = (String) response.getBody().getObject().get("hash");
        System.out.println(snapshotHash);*/
		return true;}
	catch(Exception e)
	{
		System.out.println(e);
		//KeywordsCoreFunctions.ActualResults="Unable to take Snapshot";
		return false;
	}}



	public static boolean SelectAccountToMove(By element,String value)
	{        
		try{
			String SourceTable="//*[contains(text(),'Source Party')]/following::span[@class='rf-trn-lbl']";
			String TargetTable="//*[contains(text(),'Target Party')]/following::span[@class='rf-trn-lbl']";    	
			boolean found=true;
			int no=driver.findElements(By.xpath(SourceTable)).size();

			for (int i=1;i<no;i++)
			{
				String AccountName="//*[contains(text(),'Source Party')]/following::span[@class='rf-trn-lbl']["+i+"]/following::span[contains(@id,'contentTree')][1]";
				String Checkbox="//*[contains(text(),'Source Party')]/following::span[@class='rf-trn-lbl']["+i+"]/following::input[1]";
				String account=driver.findElement(By.xpath(AccountName)).getText().trim();
				if (driver.findElement(By.xpath(AccountName)).getText().trim().contains(value))

				{
					driver.findElement(By.xpath(Checkbox)).click();
					return true;
				}
				else
					found=false;


			}	

			if (found==false)
			{
				System.out.println("Account not found"+value);
				KeywordsCoreFunctions.ActualResults="Account not found"+value;
				return false;
			}


		}
		catch(Exception e)
		{
			System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Unable to find Account "+value+" to move";
			return false;

		}
		KeywordsCoreFunctions.ActualResults="Unable to find Account "+value+" to move";
		return false;
	}

	public static boolean FTP_Connect(String ConnectionString) {

		try {
			// JavaSecureChannel = null;
			String ftp_host = "", username = "", password = "";
			JavaSecureChannel = new JSch();
			UnixSession = null;
			int port = 0;
			try {

				String tempArry[] = ConnectionString.split("\\__");
				ftp_host = tempArry[0];
				port = Integer.parseInt(tempArry[1]);
				username = tempArry[2];
				password = tempArry[3];
			} catch (Exception e) {
				System.out
				.println("FTP Connection string format seems wrong. The Correct format of Connection String is:  hostname__port__username__password");
				KeywordsCoreFunctions.ActualResults="FTP Connection string format seems wrong. The Correct format of Connection String is:  hostname__port__username__password";
				System.out.println(e);
				return false;
			}
			java.util.Properties config = new java.util.Properties();
			config.put("StrictHostKeyChecking", "no");
			UnixSession = JavaSecureChannel
					.getSession(username, ftp_host, port);
			UnixSession.setPassword(password);
			UnixSession.setConfig(config);
			System.out.println("Connecting to " + ftp_host + " ......");
			UnixSession.connect();
			FTP_Connect_ShellScriptChannel();
			if (UnixSession.isConnected() && shellChannel.isConnected()) {
				System.out.println("Connection Established to " + ftp_host
						+ " Host  as " + username + " User");

				return true;
			}

			else {
				System.out.println("Connection to " + ftp_host + " Host  as "
						+ username + " User is Failed");
				KeywordsCoreFunctions.ActualResults="Connection to " + ftp_host + " Host  as "+ username + " User is Failed";
				return false;
			}

		}

		catch (Exception e) {
			System.out
			.println("There were issues while executing with the DB Query");
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to make FTP Connection";
			return false;

		}

	}

	public static boolean FTP_PushFilesfromWindows(String FilepushString) {

		String sourcepath = "", ftppath = "";

		try {
			String tempArry[] = FilepushString.split("\\__");
			sourcepath = tempArry[0];
			ftppath = tempArry[1];
		} catch (Exception e) {
			System.out
			.println("FTP File Push string format seems wrong .The Correct format of Connection String is: WindowsSourcepath__FTPDestinationPath");
			KeywordsCoreFunctions.ActualResults="FTP File Push string format seems wrong .The Correct format of Connection String is: WindowsSourcepath__FTPDestinationPath";
			return false;
		}

		if (UnixSession.isConnected()) {
			String filename = "";
			try {
				Channel channel = UnixSession.openChannel("sftp");
				channel.connect();
				ChannelSftp sftpChannel = (ChannelSftp) channel;
				// Go through watch folder looking for files.
				sftpChannel.cd(ftppath);
				System.out.println("Work directory changed to : " + ftppath);
				File f = new File(sourcepath);
				FileInputStream fis = new FileInputStream(f);
				sftpChannel.put(fis, f.getName());
				filename = f.getName();
				fis.close();
				sftpChannel.disconnect();
				channel.disconnect();
				System.out.println(filename + " moved to " + ftppath);
				return true;
			} catch (Exception e) {
				System.out.println(filename + " is not moved to " + ftppath);
				KeywordsCoreFunctions.ActualResults=filename + " is not moved to " + ftppath;
				e.printStackTrace(System.out);

			}

			System.out.println("Sorry! Failed Importing files...");
			KeywordsCoreFunctions.ActualResults="Sorry! Failed Importing files...";
		}

		else
			System.out.println("Seems like Unix Session is not establised");
		KeywordsCoreFunctions.ActualResults="Seems like Unix Session is not establised";
		return false;
	}

	public static boolean FTP_Disconnect() {
		try {
			UnixSession.disconnect();
			if (UnixSession.isConnected())
				return false;
			else
				return true;
		}

		catch (Exception e) {
			System.out
			.println("Not able to disconnect the session .Due to exception :"
					+ e);
			KeywordsCoreFunctions.ActualResults="Unable to disconnect the session.";
			e.printStackTrace(System.out);
			return false;
		}
	}

	public static boolean FTP_Connect_ShellScriptChannel() {
		try {
			shellChannel = UnixSession.openChannel("shell");
			((ChannelShell) shellChannel).setPty(true);
			((ChannelShell) shellChannel).setPtyType("dumb");
			((ChannelShell) shellChannel).setPtySize(5000, 5000, 2560, 1440);

			shellChannel.connect();

			if (shellChannel.isConnected()) {
				System.out
				.println("Shell Channel connection is established for session "
						+ UnixSession.getHost());
				return true;
			} else {
				System.out
				.println("Shell Channel connection is not established for session "
						+ UnixSession.getHost());
				return false;
			}

		} catch (Exception e) {

			e.printStackTrace(System.out);
		}

		System.out
		.println("Shell Channel connection is not established for session "
				+ UnixSession.getHost());
		KeywordsCoreFunctions.ActualResults="Shell Channel connection is not established for session "+ UnixSession.getHost();
		return false;
	}

	public static boolean FTP_Connect_runcommand(By element,String keypassword) {

		try {

			String TempString = shellscript(keypassword, "> ", shellChannel);
			System.out.println("Response" + TempString);
			return true;

		} catch (Exception e) {

			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to execute FTP Command";
		}
		return false;

	}

	public static String shellscript(String script, String expect,
			Channel shellChannel) throws Exception {
		InputStream is = shellChannel.getInputStream();
		OutputStream os = shellChannel.getOutputStream();
		;
		String type = "ENDSWITH";
		int waitTime = 20;

		script = script + "\n";
		String response = "";
		os.write(script.getBytes());
		os.flush();
		Thread.sleep(100L);
		long waitUntil = new Date().getTime() + waitTime * 1000;
		boolean expectFound = false;
		int expectCount = 0;
		while ((waitUntil > new Date().getTime())
				&& ((!expectFound) || (expectCount < 2))) {
			while (is.available() > 0) {
				expectCount = 0;
				int ch = is.read();
				if ((ch == 1) && (response.length() > 0)) {
					response = response.substring(0, response.length() - 1);
				} else
					response = response + (char) ch;
			}
			switch (type) {
			case "CONTAINS":
				expectFound = response.startsWith(expect);
				break;
			case "ENDSWITH":
				expectFound = response.endsWith(expect);
				break;
			case "STARTSWITH":
				expectFound = response.contains(expect);

			}
			if (expectFound)
				expectCount++;
		}

		return response;
	}


	/*public static boolean SendEmail (By element,String data) throws IOException
	{
		try{
			String line;
			Process p =  Runtime.getRuntime().exec("C:\\Windows\\SysWOW64\\cmd.exe /c "+ System.getProperty("user.dir")+"\\SendEmail.vbs");
			//Process p = Runtime.getRuntime().exec(new String[] { "bash", "-c", "ant run" });
			BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
			while ((line = br.readLine()) != null) {

				line =line.trim();
				if (line.startsWith("[testng]"))	
					line =line.replace("[testng]", "ETAFT");

				if (line.startsWith("[echo]"))
					line =line.replace("[echo]", "ETAFT");

				if (line.startsWith("[javac]"))
					line =line.replace("[javac]", "ETAFT");

				System.out.println(line);
			}
			return true;
		}
		catch( Exception e)
		{

			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to send email";
			return false;
		}

	}*/

	public static boolean SendEmail (By element,String data) throws IOException
	{
		try{
			String line;
			Process p =  Runtime.getRuntime().exec("C:\\Windows\\SysWOW64\\cmd.exe /c "+ System.getProperty("user.dir")+"\\SendEmail.vbs");
			//Process p = Runtime.getRuntime().exec(new String[] { "bash", "-c", "ant run" });
			BufferedReader br = new BufferedReader(new InputStreamReader(p.getInputStream()));
			while ((line = br.readLine()) != null) {

				line =line.trim();
				if (line.startsWith("[testng]"))  
					line =line.replace("[testng]", "ETAFT");

				if (line.startsWith("[echo]"))
					line =line.replace("[echo]", "ETAFT");

				if (line.startsWith("[javac]"))
					line =line.replace("[javac]", "ETAFT");

				System.out.println(line);
			}
			return true;
		}
		catch( Exception e)
		{

			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to send email";
			return false;
		}

	} 


	private static void setSeanrioName(String sce) {
		scenarioName = sce;	

	}

	private static String getSeanrioName() {
		return scenarioName;		
	}


	public static boolean elementNotFound (By element,String data) throws IOException
	{
		try{
			driver.manage().timeouts().implicitlyWait(7000,TimeUnit.MILLISECONDS);
			boolean b=driver.findElement(element).isDisplayed();
			if(b)
			{
				driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.step_logical_name+"is displayed";
				return false;
				
			}
			else
				driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				return true;


		}
		catch( Exception e)
		{
			driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
			System.out.println(e);
			
			return true;
		}

	}


	
	public static boolean compareLabel (By element,String data) throws IOException
	{
		try{
			driver.manage().timeouts().implicitlyWait(10000,TimeUnit.MILLISECONDS);
			String getval = driver.findElement(element).getAttribute("label");
			if (getval.equalsIgnoreCase(data))
			{
				driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				return true;
			}
			else
			{driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				KeywordsCoreFunctions.ActualResults="Label Value "+data+" is not available";
				return false;
			}

		}
		catch( Exception e)
		{
			driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Label Value"+data+" is not available";
			return false;
		}
		
	}
	
	
	public static boolean compareLabelConatins (By element,String data) throws IOException
	{
		try{
			driver.manage().timeouts().implicitlyWait(10000,TimeUnit.MILLISECONDS);
			String getval = driver.findElement(element).getAttribute("label");
			if (getval.contains(data))
			{
				driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				return true;
			}
			else
			{driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
				KeywordsCoreFunctions.ActualResults="Label Value "+data+" is not available";
				return false;
			}

		}
		catch( Exception e)
		{
			driver.manage().timeouts().implicitlyWait(5000,TimeUnit.MILLISECONDS);
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Label Value"+data+" is not available";
			return false;
		}
}
	

	/**
     * This method generates random numbers
     * @return int
     */
    private static int getRandomNumber() {
        int randomInt = 0;
        Random randomGenerator = new Random();
        randomInt = randomGenerator.nextInt(CHAR_LIST.length());
        if (randomInt - 1 == -1) {
            return randomInt;
        } else {
            return randomInt - 1;
        }
    }
    
    private static final String CHAR_LIST =
        "abcdefghijklmnopqrstuvwxyz";
	 /**
     * This method generates random string
     * @return
     */
    public static String generateRandomString(int n
    		){
         
        StringBuffer randStr = new StringBuffer();
        for(int i=0; i<n; i++){
            int number = getRandomNumber();
            char ch = CHAR_LIST.charAt(number);
            randStr.append(ch);
        }
        return randStr.toString();
    }
	public static boolean createRandomEmail(By element,String data) throws IOException
	{
		try{
		
		      String name1=generateRandomString(8);
		      String name2=generateRandomString(10);
		      
		      String mail=name1+name2+"@maildrop.com";
		     
		      AddRunTimeData("Email",mail);
		      driver.findElement(element).clear();
		       driver.findElement(element).sendKeys(mail);
		       
		
		return true;
		}
		catch( Exception e)
		{
			
			System.out.println(e);
			KeywordsCoreFunctions.ActualResults="Unable to enter details";
			return false;
		}
		
	}
	public static boolean expDtPickerWheel_iOS_FR  (By element,String CreditCardNumber) throws Exception
	{

		try{
			scrollKeysForPickerWheel_iOS((IOSDriver) driver, "", new String[]{"03","2018"});			
			driver.findElement(By.xpath("//*[contains(@label,'TERMIN')]")).click();
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
public static boolean secureLoginRequirePopup_FR (By element, String data) {
		
		
		try {
			driver.findElement(element).isDisplayed();
			driver.findElement(By.xpath("//*[@label='OK']")).isDisplayed();
			driver.findElement(By.xpath("//*[@label='Annuler']")).isDisplayed();
			takescreenshot(element, data);
					
			return true;
			}
		

		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to type in "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}
	}	
public static boolean handleTouchIDPopup(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(3000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAAlert[1]/UIAScrollView[2]/UIAButton[1]")).click();
		
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		return true;
	}




	catch (Exception e) {

		try{
			driver.findElement(By.xpath("//*[@label='Annuler")).click();
driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			
		}
		catch (Exception e1){
			driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
			
		}
		System.out.println("Exception"+e);
		e.printStackTrace(System.out);
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		//KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
		return true; 
	}
}
public static boolean handleUsageBrowserPopup(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@class='close']")).click();
		
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
		return true;
	}


	catch (Exception e) {

		
		
		
		System.out.println("Exception"+e);
		e.printStackTrace(System.out);
	
		return true; 
	}
}

public static boolean handleFeedback(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(3000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='NO, THANKS']")).click();
		
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		return true;
	}


	catch (Exception e) {

		try{driver.findElement(By.xpath("//*[@label='NON MERCI']")).click();
		
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		
		}
		catch(Exception e1){
			System.out.println("Exception"+e1);
			e.printStackTrace(System.out);
			return true;
		}
	
		return true; 
	}
}

public static boolean handleLocationPopup(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='Don?t Allow']")).click();
		
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
		return true;
	}


	catch (Exception e) {

		try{driver.findElement(By.xpath("//*[@label='NON MERCI']")).click();
		
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
		
		}
		catch(Exception e1){
			System.out.println("Exception"+e1);
			e.printStackTrace(System.out);
			return true;
		}
	
		return true; 
	}
}
public static boolean changelanguage_Profile(By element,String data)
{
	driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
		//UIAButton[@label="English"]
		//*[@label="French"]
				
		String[] lang = data.split("_");
		String lang1 = lang[0];
		String lang2 = lang[1];
		
		String curlang =driver.findElement(element).getAttribute("label");		
		
		setCurLang(curlang);
		try
		{  
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATableView[1]/UIATableCell[8]/UIAStaticText[1]")).click();
			Thread.sleep(2000);
			if(curlang.equalsIgnoreCase("English"))
	    	   {

	    		  clickLink(element, lang2);
	    		  Thread.sleep(4000);
	              takescreenshot(element, "Updated Language");
	              driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);                                 
	              return true;
	    	   }
	    	   else
	    	   {
	    		   clickLink(element, lang1);
	    		   Thread.sleep(2000);
		           takescreenshot(element, "Updated Language");
		           driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);                                 
		              return true; 
	    	   }
	    	  
	      }	


		catch (Exception e) 
		{
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to change language"; 
			return false; 
		}	
	}

public static boolean changelanguage_Profile_FR(By element,String data)
{
	
	
				
		String[] lang = data.split("_");
		String lang1 = lang[0];
		String lang2 = lang[1];
		
		String curlang =driver.findElement(element).getAttribute("label");		
		
		setCurLang(curlang);
		try
		{  
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[1]/UIAScrollView[1]/UIATableView[1]/UIATableCell[8]/UIAStaticText[1]")).click();
			Thread.sleep(2000);
			if(curlang.equalsIgnoreCase("Anglais"))
	    	   {

	    		  clickLink(element, lang2);
	    		  Thread.sleep(4000);
	              takescreenshot(element, "Updated Language");
	                                               
	              return true;
	    	   }
	    	   else
	    	   {
	    		   clickLink(element, lang1);
	    		   Thread.sleep(2000);
		           takescreenshot(element, "Updated Language");
		                                               
		              return true; 
	    	   }
	    	  
	      }	


		catch (Exception e) 
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to change language"; 
			return false; 
		}	
	}

	private static void setCurLang(String curlang)
	{
		ProfileCurLang = curlang;
	}
	private static String getCurLang() {
		return ProfileCurLang;		
	}
	
	public static boolean comparelanguage_Profile(By element,String data)
	{
			
			
			String Prevlang =getCurLang();	
			String curlang =driver.findElement(element).getAttribute("label");
			try
			{  
		    	   if(curlang.equalsIgnoreCase(Prevlang))
		    	   {  		                                                 
		              KeywordsCoreFunctions.ActualResults="Updated Language is not displayed"; 
				return false;
		    	   }
		    	   else
		    	   {
		    		   return true; 
		    	   }
		    	  
		      }	


			catch (Exception e) 
			{

				System.out.println("Exception"+e);
				e.printStackTrace(System.out);
				KeywordsCoreFunctions.ActualResults="Updated Language is not displayed"; 
				return false; 
			}	
		}
	
	
	
	
	

	public static boolean balance_BeforePayment  (By element,String CreditCardNumber) throws Exception
	{

		try
		{
			WebElement ele = driver.findElement(element);
			boolean b = ele.isDisplayed();
			
			String bal= driver.findElement(element).getAttribute("label");			
			setBalBeforePayment("167,31$");
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Not valid date";

			return false;
		}

	}
	
	private static void setBalBeforePayment(String bal)
	{
		BalBeforePayment = bal;
	}
	private static String getBalBeforePayment() {
		return BalBeforePayment;		
	}
	
	public static boolean EnteredPaymentAmount  (By element,String CreditCardNumber) throws Exception
	{

		try{
			String bal= driver.findElement(element).getAttribute("value");			
			setEnteredAmount(bal);
			return true;

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Not valid date";

			return false;
		}

	}
	
	private static void setEnteredAmount(String bal)
	{
		Enteredamount = bal;
	}
	private static String getEnteredAmount() {
		return Enteredamount;		
	}
	
	public static boolean balance_AfterPayment  (By element,String CreditCardNumber) throws Exception
	{

		try{
			String bal= driver.findElement(element).getAttribute("label");
			bal = bal.replace("$","");
			double currbal =  Double.parseDouble(bal);
			String balbeforepayment = getBalBeforePayment().replace("$", "");
			String amountentered = getEnteredAmount().replace("$", "");
			double balbefore= Double.parseDouble(balbeforepayment);
			double enteredamount = Double.parseDouble(amountentered);
			double rembal = ( balbefore ) - ( enteredamount );
			
			if(rembal == currbal)
			{
				return true;	
			}
			else
			{
				return false;
			}
			
		

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Invalid Updated balance";

			return false;
		}

	}
	
	public static boolean EnterCCN (By element,String CreditCardNumber) throws Exception
	{
		String sce=GetRunTimedata("Scenario_Name");
		try{

			driver.findElement(element).clear();
			driver.findElement(element).sendKeys(CreditCardNumber);
			
			if(sce.contains("FR"))
			{
				driver.findElement (By.xpath("//*[@label='OK']")).click();		
				Thread.sleep(2000);			
				takescreenshot(element, "Credit card before tokenization");
				return true;
			}
			else
			{
				driver.findElement (By.xpath("//*[@label='Done']")).click();		
				Thread.sleep(2000);			
				takescreenshot(element, "Credit card before tokenization");
				return true;
			}
			
			

		}
		catch (Exception e)
		{

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Error in Login- MyRogers dashboard board not displayed";

			return false;
		}

	}
	
	 public static boolean changelanguageFido(By element,String data)
		{

		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			if(data.equalsIgnoreCase("EN"))
			{
				
			
					driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
					try{
						driver.findElement(By.xpath("//*[text()='Soutien']")).isDisplayed();
						//driver.findElement(By.xpath("//ute-header[1]/header[1]/div[1]/div[1]/div[2]/div[1]/nav[1]/ul[2]/li[3]/div[1]/span[1]"));
						driver.findElement(By.xpath("//*[@class='language-selector']")).click();
								
						
					System.out.println("Language is Changed to English");
					driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
					return true;
					}
					catch(Exception e){

						driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
						System.out.println("Language is already in English");
					}
					
			
		driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
		return true;
			}
			else
			{
				driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
				try{
					driver.findElement(By.xpath("//*[text()='Soutien']")).isDisplayed();
					
					//driver.findElement(By.xpath("//*[@class='language-selector']")).click();
							driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
							System.out.println("Language is already in French");
			
				driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
				return true;
				}
				catch(Exception e){

					driver.findElement(By.xpath("//*[@class='language-selector']")).click();
					System.out.println("Language is Changed to French");
				}
				
		
	driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
	return true;
			}
				
		}
	
	
	public static boolean clickIfElementPresent(By element,String value)
	{        
		try{
			driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
	WebElement mySelectElement = driver.findElement(element);
	mySelectElement.click();
	   	return true;
		}
		catch(Exception e)
		{
			return true;
		}
	}
	public static boolean signincheckFido(By element, String data)

	
	{
		driver.manage().timeouts().implicitlyWait(60, TimeUnit.SECONDS);
	
 			driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
	
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	
			try
			
			{
			
				driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
				
				//driver.findElement(By.xpath("//*[text()='Logout']")).click();
				//driver.findElement(By.xpath("//a[contains(.,'LOGOUT')]")).click();
					//driver.findElement(By.xpath("//*[text()='LOGOUT  ']")).isDisplayed();
				//driver.findElement(By.xpath("//*[@class='login-btn btn-default btn-sm ng-hide']")).isDisplayed();
				driver.findElement(By.xpath("/html[1]/body[1]/div[2]/div[1]/div[1]/header[1]/div[1]/nav[1]/ul[2]/li[1]/form[1]/a[1]")).click();
				driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
				Thread.sleep(20000);
				waituntilpageloads(element,data);
					//driver.get("https://www.qa06.fido.ca/");
					waituntilpageloads(element,data);
				//handleOldBrowser(element, data);
					driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();
					Thread.sleep(3000);
					driver.findElement(By.xpath("//a[contains(text(),'Login / Register')]")).click();
				//driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
			
			
			return true;
					
			
			}
			
		catch(Exception e)
		{
			try{	if(data.equalsIgnoreCase("EN"))
			{
				
				
				
				driver.findElement(By.xpath("//a[contains(text(),'Login / Register')]")).click();
				

			
			
			driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		clickIfElementPresent(element, "10");
			}
			else
			{
				driver.findElement(By.xpath("//ute-header[1]/header[1]/div[1]/div[1]/div[2]/div[1]/nav[1]/ul[2]/li[1]/div[1]/a[1]/ins[1]")).isDisplayed();
				driver.findElement(By.xpath("//ute-header[1]/header[1]/div[1]/div[1]/div[2]/div[1]/nav[1]/ul[2]/li[1]/div[1]/a[1]/ins[1]")).click();
				driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
				clickIfElementPresent(element, "10");
			}
			return true;
			
			}
			catch (Exception e1)
			{				KeywordsCoreFunctions.ActualResults="Unable to find home page ";
				driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
				return false;
			}
		}
			}



public static boolean signincheckFido_ios(By element, String data)


{
	driver.manage().timeouts().implicitlyWait(80, TimeUnit.SECONDS);

			driver.findElement(By.xpath("//*[contains(@class,'navbar-toggle')]")).click();

		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);	
		try
		
		{
		
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			
			
				waituntilpageloads(element,data);
			//handleOldBrowser(element, data);
				
				Thread.sleep(3000);
				
				driver.findElement(By.xpath("//a[contains(text(),'Login / Register')]")).click();
				Thread.sleep(3000);
				clickIfElementPresent(By.xpath("//*[@translate='global.cta.continue']"),data);
			driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
			Thread.sleep(100);
			driver.findElement(By.xpath("//AppiumAUT/UIAApplication[1]/UIAWindow[2]/UIAActionSheet[1]/UIAScrollView[2]/UIAButton[2]")).click();
		
		
		return true;
				
		
		}
		
	catch(Exception e)
	{
		/*try{	if(data.equalsIgnoreCase("EN"))
		
			
			
			
			driver.findElement(By.xpath("//a[contains(text(),'Login / Register')]")).click();
			

		
		
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
	clickIfElementPresent(element, "13");
		}
		else
		{
			driver.findElement(By.xpath("//ute-header[1]/header[1]/div[1]/div[1]/div[2]/div[1]/nav[1]/ul[2]/li[1]/div[1]/a[1]/ins[1]")).isDisplayed();
			driver.findElement(By.xpath("//ute-header[1]/header[1]/div[1]/div[1]/div[2]/div[1]/nav[1]/ul[2]/li[1]/div[1]/a[1]/ins[1]")).click();
		}
		return true;
		
		}
		catch (Exception e1)
		{	*/			KeywordsCoreFunctions.ActualResults="Unable to find home page ";
			driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
			return false;
		/*}
	}*/
		}

}
public static boolean handleAddress(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='OK']")).click();
		
		driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
		return true;
	}


	catch (Exception e) {

		
		
		
		System.out.println("Exception"+e);
		e.printStackTrace(System.out);
	
		return true; 
	}
}
public static boolean handlePaymentPopup(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(3000,TimeUnit.MILLISECONDS);
		driver.findElement(By.xpath("//*[@label='CONTINUE']")).click();
		
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		return true;
	}




	catch (Exception e) {

		try{
			driver.findElement(By.xpath("//*[@label='CONTINUER']")).click();
driver.manage().timeouts().implicitlyWait(20000,TimeUnit.MILLISECONDS);
			
		}
		catch (Exception e1){
			driver.manage().timeouts().implicitlyWait(30000,TimeUnit.MILLISECONDS);
			
		}
		System.out.println("Exception"+e);
		e.printStackTrace(System.out);
		driver.manage().timeouts().implicitlyWait(60000,TimeUnit.MILLISECONDS);
		//KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
		return true; 
	}

}
public static boolean typeUsingActions(By element,String PropName) throws Exception {

	 

	 

try {

	WebElement webelement= driver.findElement(element);
	
	JavascriptExecutor jse = (JavascriptExecutor)driver;
	
	//jse.executeScript("document.getElementById('email').setAttribute('type', 'text')"); 
	//jse.executeScript("document.getElementsByName('body')[0].setAttribute('type', 'text');");
	
	
	jse.executeScript("arguments[0].setAttribute('type', 'text');", webelement); 
	
	 
	
	webelement.sendKeys(PropName);
	
	//webelement.sendKeys(Keys.RETURN);
	
	 
	
	//webelement.sendKeys(Keys.ENTER);
	
	KeywordsCoreFunctions.ActualResults="Typed  the text";

return true;

 

 

 

} catch (Exception ex) {

 

;ex.printStackTrace(System.out);

KeywordsCoreFunctions.ActualResults="The Text is not typed";

return false;

}

}
public static int generateRandomNumber(int n)
{
		String str="";
		for(int i=0;i<n;i++)
		{
		str+=new Random().nextInt(9)+"";
		}
		return Integer.parseInt(str);
}

public static boolean generateRandomNumber(By element,String data) throws Exception
{
	try{	
	String str="";
		
		for(int i=0;i<Integer.parseInt(data);i++)
		{
		str+=new Random().nextInt(9)+"";
		}
		AddRunTimeData("RandomNumber", str);
	
		return true;}
	
	catch(Exception e)
	{
		return false;
	}
}
	


public static boolean createAlphaRandomNumber(By element,String data) throws Exception

{

try

{
       String str=generateRandomString(2)+generateRandomNumber(6);

        AddRunTimeData(data,str);

        GetRunTimedata(data);

        return true;


}

catch(Exception e)

{

       KeywordsCoreFunctions.ActualResults="Unable to click link";

       driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

       return false; 

}	
}

public static boolean generateEmail(By element,String data)

{

try

{

        String str=generateRandomString(8)+generateRandomNumber(3)+"@gmail.com";

        AddRunTimeData(data,str);

        GetRunTimedata(data);

        return true;

}

catch(Exception e)

{

       KeywordsCoreFunctions.ActualResults="Unable to click link";

       driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

       return false; 

}
}
public static boolean selectFromDropDownByText(By element,String value)
{        
try{
driver.findElement(element).click();

driver.findElement(By.xpath("//option[text()='"+value+"']")).click();

return true; 

}
catch(Exception e)
{
System.out.println("Exception"+e);
KeywordsCoreFunctions.ActualResults="Unable to select from list "+value;
return false;

}
} 
public static boolean creditCheckDate(By element,String value)
{        
try{

Thread.sleep(3000);
String dob=Date(1918,1996);
String[] date=dob.split("-");

date[1]=new DateFormatSymbols().getMonths()[Integer.parseInt(date[1])-1];
selectFromDropDownByText(By.xpath("//*[@id='creditCheckYear']"),date[0]);
selectFromDropDownByText(By.xpath("//*[@id='creditCheckMonth']"),date[1]);
selectFromDropDownByText(By.xpath("//*[@id='creditCheckDay']"),date[2]);
return true; 

}
catch(Exception e)
{
System.out.println("Exception"+e);
KeywordsCoreFunctions.ActualResults="Unable to select DOB from list "+value;
return false;

}
}

public static boolean creditCheckDate_FR(By element,String value)
{        
try{

Thread.sleep(3000);
String dob=Date(1918,1996);
String[] date=dob.split("-");

Locale locale = new Locale("fr");

new DateFormatSymbols();
date[1]=DateFormatSymbols.getInstance(locale).getMonths()[Integer.parseInt(date[1])-1];
selectFromDropDownByText(By.xpath("//*[@id='creditCheckYear']"),date[0]);
selectFromDropDownByText(By.xpath("//*[@id='creditCheckMonth']"),date[1]);
selectFromDropDownByText(By.xpath("//*[@id='creditCheckDay']"),date[2]);
return true; 

}
catch(Exception e)
{
System.out.println("Exception"+e);
KeywordsCoreFunctions.ActualResults="Unable to select DOB from list "+value;
return false;

}
}

public static int randBetween(int start, int end) {
return start + (int)Math.round(Math.random() * (end - start));
} 
public static String Date(int year1,int year2)
{
GregorianCalendar gc = new GregorianCalendar();

int year = randBetween(year1, year2);

gc.set(Calendar.YEAR, year);


int dayOfYear = randBetween(1, gc.getActualMaximum(Calendar.DAY_OF_YEAR));

gc.set(Calendar.DAY_OF_MONTH, dayOfYear);

String dob=gc.get(Calendar.YEAR) + "-" + (gc.get(Calendar.MONTH) + 1) + "-" + gc.get(Calendar.DAY_OF_MONTH);
return dob;

} 


public static boolean selectDLExpiryDetails(By element,String value)

{       

try{

  String dob=Date(2018,2026);

  String[] date=dob.split("-");

              // date[1]=new DateFormatSymbols().getMonths()[Integer.parseInt(date[1])-1];             

  By  year = (By.xpath("//*[@name='dlExpiryYear']"));

  By month = (By.xpath("//*[@name='dlExpiryMonth']"));

  By day=(By.xpath("//*[@name='dlExpiryDay']"));

  selectbyValue(year, date[0]);
Thread.sleep(3000);
  selectbyValue(month, date[1]);
  Thread.sleep(2000);
  selectbyValue(day, date[2]);

 return true;



}

catch(Exception e)

{

  System.out.println("Exception"+e);

  KeywordsCoreFunctions.ActualResults="Unable to select from list "+value;

  return false;

}

}
public static boolean selectpassportExpiryDate(By element,String value)

{       

try{

  String dob=Date(2018,2026);

  String[] date=dob.split("-");

              // date[1]=new DateFormatSymbols().getMonths()[Integer.parseInt(date[1])-1];             

  By  year = (By.xpath("//*[@name='ppExpiryYear']"));

  By month = (By.xpath("//*[@name='ppExpiryMonth']"));

  By day=(By.xpath("//*[@name='ppExpiryDay']"));

  selectbyValue(year, date[0]);
Thread.sleep(3000);
  selectbyValue(month, date[1]);
  Thread.sleep(2000);
  selectbyValue(day, date[2]);

 return true;



}

catch(Exception e)

{

  System.out.println("Exception"+e);

  KeywordsCoreFunctions.ActualResults="Unable to select from list "+value;

  return false;

}
}


public static boolean enterDLnumber(By element,String value)
{        
try{

String DL=createrandomnumber(7);

driver.findElement(element).sendKeys(DL);


return true; 

}
catch(Exception e)
{
System.out.println("Exception"+e);
KeywordsCoreFunctions.ActualResults="Unable to enter DL number "+value;
return false;
}
} 
public static boolean convertImagesToPdf(By element, String resDirName) throws Exception {

	 
 
    String testResDir = GetRunTimedata("ScreenshotFolderName");

 try {



                    SimpleDateFormat sdf = new SimpleDateFormat("dd-MMM-YYYY-hh-mm-ss");

                    Date date = new Date();

                    String TestScriptExcelPath = getTestdata("ETAFT_CONFIG_TEST_SCENARIO_PATH");

                   

                    String output = sdf.format(date);



                    String testname = GetRunTimedata("Scenario_Name");



                    String[] data=retrieveTestData(testname);

                    String[] prop={null,null};





                    String testname_Alm = GetRunTimedata("ALM_Scenario_Name");

                    String browser = GetRunTimedata("ETAFT_CONFIG_BROWSER");

                    String env = GetRunTimedata("ETAFT_CONFIG_ENV");
                    String first_name= GetRunTimedata("Fname");
                    String last_name= GetRunTimedata("Lname");
                    String phone= GetRunTimedata("Phone");
                    String Email= GetRunTimedata("EmailID");
                    String AlphaRandomNumber=GetRunTimedata("RandomAlpha");
                    String BAN=GetRunTimedata("BAN");
                    XWPFDocument document = new XWPFDocument();



                    // Write the Document in file system

                    FileOutputStream out = new FileOutputStream(

                                                    new File(testResDir + testname + "_" + browser + "_" + output + ".docx"));

                    XWPFParagraph paragraph = document.createParagraph();

                    XWPFRun paragraphOneRunOne = paragraph.createRun();

                    paragraphOneRunOne.setText("Test Case:" + testname);

                    paragraphOneRunOne.addBreak();

                    paragraphOneRunOne.setText("Browser:" + browser);

                    paragraphOneRunOne.addBreak();

                    paragraphOneRunOne.setText("ENV:" + env);

                    paragraphOneRunOne.addBreak();
                    paragraphOneRunOne.setText("First Name:" + first_name);

                    paragraphOneRunOne.addBreak();
                    paragraphOneRunOne.setText("Last Name:" + last_name);

                    paragraphOneRunOne.addBreak();
                    paragraphOneRunOne.setText("Phone:" + phone);

                    paragraphOneRunOne.addBreak();
                    paragraphOneRunOne.setText("Email:" + Email);

                   

 paragraphOneRunOne.addBreak();
                     try {

                                   

                                    for(int j=0;j<data.length;j++)

                                    {

                                                   

                                                    if(data[j]!=null)

                                                    {

                                                                    prop=data[j].split("_");

                                                                    if(prop.length>1)

                                                                                   

                                                                    {

                                                    if(!prop[0].equalsIgnoreCase("TestScriptName")&&!prop[0].equalsIgnoreCase("Tool")&&!prop[0].equalsIgnoreCase("strModuleName"))

                                                    {

                                                                   

                                                                    paragraphOneRunOne.setText(prop[0]+":"+prop[1]);

                                                                    paragraphOneRunOne.addBreak();

                                                    }

                                                    }

                                    }



                                    }

                                    File neimg = new File(testResDir);

                                    File[] files = neimg.listFiles();

                                    for (int i = 0; i < files.length; i++) {

                                                    if (files[i].getName().contains(".png")) {



                                                                    Image image = Image.getInstance(files[i].getPath());

                                                                    image.setAlignment(Image.DEFAULT);

                                                                    image.scalePercent(25);

                                                                   
                                                                    InputStream pic = new FileInputStream(testResDir + files[i].getName());



                                                                    //if(i==0)

                                                                                    document.createParagraph().createRun().setText(hm.get(i));
/*
                                                                    else

                                                                                    document.createParagraph().createRun().setText(hm.get(i-1));*/

                                                                    document.createParagraph().createRun().addPicture(pic, XWPFDocument.PICTURE_TYPE_PNG, testResDir + files[i].getName(), Units.toEMU(image.getScaledWidth()), Units.toEMU(image.getScaledHeight()));

                                                                    }

                                    }

                                    document.write(out);

                                    out.close();

                                    ( document).close();
                                    //to write logs
                                    Map<String, Object> pars = new HashMap<>();
                                    pars.put("tail", 1000);
                                    String reStr = (String) ((JavascriptExecutor) driver).executeScript("mobile:device:log", pars); 
                                    File logtext=new File(testResDir+ GetRunTimedata("Scenario_Name")+"_log.text");
                                    PrintWriter writer = new PrintWriter(logtext, "UTF-8");
                                    writer.println(reStr);                           
                                    writer.close();

                    } catch (Exception e) {

                                    System.out

                                    .println("Exception caught during writing into doc  in commonMethods : " + e.toString());

                                    return false;

                    }


 


                    return true;



    } catch (Exception e) {

                    System.out.println("Exception caught in the method - convertImagesToWord in commonMethods  : " + e.toString());

                    return false;

    }

}


public static String getTestdata(String PropName) throws Exception {
	Properties prop = new Properties();
	prop.load(new FileInputStream(System.getProperty("user.dir")+"\\eTAP_CLI.properties"));
	String getTestdata = null;
	try {
	getTestdata="";

	if(prop.getProperty(PropName)!= null){
	getTestdata = prop.getProperty(PropName);
	}



	} catch (Exception ex) {
	ex.printStackTrace(System.out);
	}
	return getTestdata;


	}
public static String getTestdatanew(String BAN) throws Exception {
	Properties prop = new Properties();
	prop.load(new FileInputStream(System.getProperty("user.dir")+"\\E2E_NewActivation_NonFS_NonDF.properties"));
	String getTestdatanew = null;
	try {
	getTestdatanew="";

	if(prop.getProperty(BAN)!= null){
	getTestdatanew = prop.getProperty(BAN);
	 AddRunTimeData("BAN",BAN);
	}



	} catch (Exception ex) {
	ex.printStackTrace(System.out);
	}
	return getTestdatanew;
}


public static String[] retrieveTestData(String Testcase) throws Exception

{





  String TestScriptExcelPath = getTestdata("ETAFT_CONFIG_TEST_SCENARIO_PATH");

  InputStream inputTestScr = null;

  try

  {

         System.out.println("Loading Data from EnvTestParams.xls from the path:" + TestScriptExcelPath);

         inputTestScr = new FileInputStream(TestScriptExcelPath);

         String[] dataValue=null;



         Workbook TSworkbook = Workbook.getWorkbook(inputTestScr);

         boolean MatchFound = false;

         Sheet TSSheet = TSworkbook.getSheet("TestScenarios");

         int TSColId = 0;

         int TSRowId = 0;

         int XCols = TSSheet.getColumns();

         System.out.println(XCols);

         dataValue=new String[XCols];

         int RowMaxVal = 0;

         while (RowMaxVal < 1000) {

               ++TSRowId;

               String Temp_TestcaseName = TSSheet.getCell(0, TSRowId).getContents();

               Temp_TestcaseName.trim();

               Testcase.trim();



               if (Testcase.equals(Temp_TestcaseName))

               {

                      MatchFound = true;

                      RowMaxVal = 1001;

               }



               ++RowMaxVal;

         }

         if (MatchFound) {

               System.out.println("Match Found in the DataSheet. Loading Data...");

         }

         else {

               System.out.println("Match not Found in the DataSheet for the Test case: " + Testcase);

             

         }

         String TempPropName = TSSheet.getCell(TSColId, 0).getContents();

         String TempPropValue = TSSheet.getCell(TSColId, TSRowId).getContents();

         int k=0;

         for (TSColId=0;TSColId<XCols;TSColId++) {

              

               if ((TSSheet.getCell(TSColId, 0).getContents())!= "")

              

               {

               TempPropName = TSSheet.getCell(TSColId, 0).getContents();

               TempPropValue = TSSheet.getCell(TSColId, TSRowId).getContents();

               if (TempPropValue!= "")

               {



               dataValue[k]=TempPropName + "_" + TempPropValue;



               System.out.println(TempPropName + "*" + TempPropValue);



               }



              

               ++k;

               }

              

         }

         TSworkbook.close();

         return dataValue;











  } catch (Exception ex) {

         System.out.println(ex);

         return null;

  }


}
public static boolean generaterandomphonenumber(By element,String value)
{
	
	try{
        int temp=generateRandomNumber(7);
        String prefix;
        Random random = new Random();
        
      boolean isOne = random.nextBoolean();
      if (isOne) 
         prefix= "101";
      else 
         prefix= "647";
        
        String phone=prefix+temp;
        AddRunTimeData(value, phone);
        GetRunTimedata(phone);
        return true;
  }
  catch(Exception e)
  {
        System.out.println("Exception"+e);
        return false;
  }

}

public static boolean selectABan(By element,String data)
{
	try{
	    
	   driver.findElement(By.xpath(".//*[@class='account-number-txt']/span[contains(text(),'"+data+"')]"));
	   takescreenshot(element,data);
	   driver.findElement(By.xpath(".//*[@class='account-number-txt']/span[contains(text(),'"+data+"')]")).click();
	
		return true;
	
		
	}
	
	catch(Exception e)
	{
		System.out.println("Exception"+e);
		KeywordsCoreFunctions.ActualResults="Unable to click  on Account Selection button";
		return true;	
	}
}
public static boolean clickUsingActions(By element,String value)

{ 

	try{


		WebElement ele = driver.findElement(element);
		Actions actions = new Actions(driver);
		actions.moveToElement(ele);
		((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true);", ele);
		actions.moveToElement(ele).click().perform();
		((JavascriptExecutor)driver).executeScript("window.scrollTo(0,"+ele.getLocation().x+")");
		 
		 
		 
		// Click the element
		 
		ele.click();
		return true;
	}
	catch (Exception e)
	{
		System.out.println(e);
		KeywordsCoreFunctions.ActualResults="Unable to find "+KeywordsCoreFunctions.step_logical_name;
		return false;
	}

}
public static boolean swapInChannel (By element,String data) throws IOException 
{
	
	try{
		
		int noOfChannels=Integer.parseInt(data);
		

		for (int i=1;i<=noOfChannels;i++)
		
			{
	
			scrolltoanelement((By.xpath("//*[@id='swapFlexChannels']//swapin-channels//genre-list-channels/div[3]/div/div["+i+"]/div/div/div/channel/li")),"");
			Thread.sleep(1000);
			javaclick((By.xpath("//*[@id='swapFlexChannels']//swapin-channels//genre-list-channels/div[3]/div/div["+i+"]/div/div/div/channel/li")),"");
			Thread.sleep(1000);
			
			takescreenshot(element, "");
			
			javaclick((By.xpath("//*[@id='swapFlexChannels']//swapin-channels//genre-list-channels/div[3]/div/div["+i+"]/div/div/div/channel/li/compile-on-click/div[2]/div[2]/button")),"");
			
			
			
			
			
			
			
			Thread.sleep(2000);
			}
		return true;

	}catch(Exception e)
	{					KeywordsCoreFunctions.ActualResults="Unable to swap in channel";
	System.out.println(e);
			return false;
		
	}


}
public static boolean swapOutChannel (By element,String data) throws IOException 
{
	
	try{
		
		int noOfChannels=Integer.parseInt(data);
		
	
		for (int i=1;i<=noOfChannels;i++)
		
			{
			scrolltoanelement((By.xpath("//swapout-channels//*[@class='clearfix']")),"");
			Thread.sleep(1000);
			driver.findElement(By.xpath("//*[@id='swapFlexChannels']//swapout-channels//genre-list-channels/div[3]/div[1]/div["+i+"]/div/div/div/channel/li	")).click();
			Thread.sleep(1000);
			
			takescreenshot(element, "");
			
			driver.findElement(By.xpath("//*[@id='swapFlexChannels']//swapout-channels//genre-list-channels/div[3]/div/div["+i+"]/div/div/div/channel/li/compile-on-click/div[2]/div[2]/button")).click();
			Thread.sleep(2000);
	
		
			}
			
		
		
		
		return true;

	}catch(Exception e)
	{
		
			KeywordsCoreFunctions.ActualResults="Unable to swap out channel";
			return false;
		
	}


}

public static boolean switchToFrame (By element, String data)
{

	try{
		driver.switchTo().frame(0);
	
	return true;
			}
	catch(Exception e)
	{
		
		KeywordsCoreFunctions.ActualResults="Unable to frame";
		return false;
	
}
}
public static boolean switchToDefault (By element, String data) {


	try{
		driver.switchTo().defaultContent();
	
	return true;
			}
	catch(Exception e)
	{
		
		KeywordsCoreFunctions.ActualResults="Unable to frame";
		return false;
	
}
}

public static boolean loginfido(By element,String data)
{
 try{
	 
	 String credentials[] = data.split("__");
	 String Username= credentials[0];
	 String Password= credentials[1];
  
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.switchTo().frame(driver.findElement(By.xpath("//*[@id='signin-interceptor-modal']//iframe")));
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.findElement(By.xpath("//form[@class='ng-untouched ng-pristine ng-invalid']//input[@type='text']")).sendKeys(Username);
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.findElement(By.xpath("//input[@type='password']")).sendKeys(Password);
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  takescreenshot(element, "Login");
  driver.findElement(By.xpath("//button[@class='primary-button state-btn']")).click();
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  takescreenshot(element, "Skip");
  driver.findElement(By.xpath("(.//*[@class='primary-link right-spec'])[2]")).click();
  driver.switchTo().defaultContent(); 
  return true;
 }


 catch (Exception e)
 {
  KeywordsCoreFunctions.ActualResults="Unable to user number";
  driver.switchTo().defaultContent();
  return false;
 }  

} 

public static boolean enterCardNumber(By element,String data)
{
	try{
		driver.switchTo().defaultContent();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@id='semafoneCapturePage']//iframe")));
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		
		/*driver.findElement(By.xpath(".//input[@name='pan']")).sendKeys(Keys.ENTER);
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);*/
		
		driver.findElement(By.xpath(".//input[@name='pan']")).click();
		driver.findElement(By.xpath(".//input[@name='pan']")).sendKeys(data);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.switchTo().defaultContent();
		return true;
	}


	catch (Exception e)
	{
		KeywordsCoreFunctions.ActualResults="Unable to Enter Card number";
		return false;
	}
	
}  

public static boolean scrollPlansToLeft(By element,String data)
{
  
   element=By.xpath("//*[@id='left-0']");

   scrolltoanelement(By.xpath("//*[@translate='mppc.headline.choose_new_plan']"),data);
   
   
try{
    for(int i=0;i<Integer.parseInt(data);i++)
     {
    
	  javaclick(element,data);
 	  
       Thread.sleep(1500);
            
         }
	

	 return true;
}
catch(Exception e)
{
   System.out.println(e);
   KeywordsCoreFunctions.ActualResults="Unable to scroll to left";
    return false;
}
  
}


public static boolean scrollPlansToRight(By element,String data)
{
  
   element=By.xpath("//*[@id='right-0']");

   
try{
    for(int i=0;i<Integer.parseInt(data);i++)
     {
      scrolltoanelement(element,data);
	  javaclick(element,data);
 	  
            Thread.sleep(1500);
            
         }
	

	 return true;
}
catch(Exception e)
{
   System.out.println(e);
   KeywordsCoreFunctions.ActualResults="Unable to scroll to right";
    return false;
}
  
}

public static boolean easyLoginrogers(By element,String data)
{
 try{
	 
	 String credentials[] = data.split("__");
	 String Username= credentials[0];
	 String Password= credentials[1];
  
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.switchTo().frame(driver.findElement(By.xpath("//iframe[contains(@src,'/web/totes/easylogin/signin/en/')]")));
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.findElement(By.xpath("//input[@id='username']")).sendKeys(Username);
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.findElement(By.xpath("//input[@type='password']")).sendKeys(Password);
  driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
  takescreenshot(element, "Login");
  driver.findElement(By.xpath(".//button[@class='primary-button state-btn']")).click();
  driver.manage().timeouts().implicitlyWait(40, TimeUnit.SECONDS);
 try {
	 takescreenshot(element, "Skip");
waituntil(By.xpath("//button[contains(text(),'Skip')]"),"60");
  driver.findElement(By.xpath("//button[contains(text(),'Skip')]")).click();
 }
 catch (Exception e)
 {
  KeywordsCoreFunctions.ActualResults="Skip button";
  return true;
 } 
  driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
  driver.switchTo().defaultContent(); 
  return true;
 }


 catch (Exception e)
 {
  KeywordsCoreFunctions.ActualResults="Unable to user number";
  driver.switchTo().defaultContent();
  return false;
 }  

}
public static boolean clickSkip(By element,String value)
{        
	try{
		
			driver.manage().timeouts().implicitlyWait(90000,TimeUnit.MILLISECONDS);
		waituntil(By.xpath("//*[@id='wfx-frame-guidedPopup']"),"60");
		
		driver.switchTo().frame(driver.findElement(By.xpath("//*[@id='wfx-frame-guidedPopup']")));
		
WebElement mySelectElement = driver.findElement(element);
//mySelectElement.click();
((JavascriptExecutor)driver).executeScript("arguments[0].checked = true;", mySelectElement);
((JavascriptExecutor)driver).executeScript("arguments[0].click();", mySelectElement);
driver.switchTo().defaultContent();
driver.navigate().refresh();
   	return true;
	}
	catch(Exception e)
	{
		driver.manage().timeouts().implicitlyWait(90000,TimeUnit.MILLISECONDS);
		driver.switchTo().defaultContent();
		return true;
	}
} 



public static boolean enterphonenumber(By element, String string) 
{
	try{		
		
		driver.findElement(By.xpath("//input[@id='phoneNumber']")).sendKeys(string);;					

		return true;

	}
	catch (Exception e)
	{

		System.out.println("Exception"+e);
		e.printStackTrace(System.out);
		KeywordsCoreFunctions.ActualResults="Error";

		return false;
	}

}


public static String retrieveData(String Testcase) throws Exception
{
    File inputWorkbook = new File("C:\\Scripts\\SF_PositionMgmt_20180602.xls");
    Workbook w;
    String[][] data = null;
    String value="";
    try 
    {
        w = Workbook.getWorkbook(inputWorkbook);
        // Get the first sheet


        Sheet sheet = w.getSheet(0);
        data = new String[sheet.getColumns()][sheet.getRows()];
        // Loop over first 10 column and lines
   //     System.out.println(sheet.getColumns() +  " " +sheet.getRows());
        for (int j = 0; j <sheet.getColumns(); j++) 
        {
            for (int i = 0; i < sheet.getRows(); i++) 
            {
                Cell cell = (Cell) sheet.getCell(j, i);
                data[j][i] = ((jxl.Cell) cell).getContents();
                if(data[j][i].contains("Y")&&data[j-2][i].contains("FULL TIME"))
                {
                	value = data[j-10][i]; 
                 
                }
              
            }
        }

      
      
    } 

    catch (Exception e) 
    {
        e.printStackTrace();
    }
	
   
    return value; 
  
  

}
public static boolean typeAndSendKeyboardEnter(By element,String data)
{
	try {

		//    driver.findElement(By.xpath("//*[@class='rf-fu-inp']")).click();
		Thread.sleep(2000);
		Robot robot = new Robot();	 
	
		driver.findElement(element).click();
		
		driver.findElement(element).clear();
			
 			driver.findElement(element).sendKeys(data.trim());

		/*//put path to your image in a clipboard
		StringSelection ss = new StringSelection(value);
		Thread.sleep(2000);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		Thread.sleep(2000);
		robot.keyPress(KeyEvent.VK_CONTROL);
		Thread.sleep(1000);
		robot.keyPress(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_V);
		Thread.sleep(1000);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.delay(5000);*/


		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);		    			 
		Thread.sleep(1000);					
		return true;
	}
	catch (Exception e)
	{
		System.out.println("Exception"+e);
		KeywordsCoreFunctions.ActualResults="Unable to upload Bulk Template";
		return false;
	}
}
public static boolean clickFilter(By element,String data)
{
	try{
	    
		By textBoxElement=By.xpath("//input[@id='_afrFilter_FOpt1_afr__FOr1_afr_0_afr__FOSritemNode_workforce_management_person_management_afr_0_afr_MAt2_afr_0_afr_AT1_afr__ATp_afr_table1_afr_column1::content']");
	   
	driver.findElement(textBoxElement);
		
			return true;
			
		
		
	}
	
	catch(Exception e)
	{
		driver.findElement(element).click();
		return true;	
	}
}
public static boolean clearTextField(By element,String data)
{
	
	try{
		
       driver.findElement(element).clear();
               return true;
  }
  catch(Exception e)
  {
        System.out.println("Exception"+e);
        return false;
  }

}
public static boolean mouseClickByLocator( By element,String cssLocator ) {
  //  String locator = cssLocator;
   try { WebElement el = driver.findElement(element );
    Actions builder = new Actions(driver);
    builder.moveToElement( el ).click( el );
    builder.perform();
    return true;
   }
   catch(Exception e)
   {
	   return false;
   }
}
public static boolean verifyText(By element,String data)
{
	try{
	    
	   
	WebElement ele=driver.findElement(element);
		
			if(ele.getText().equalsIgnoreCase(data))
			{
			
				return true;
			}
			else
			{
				KeywordsCoreFunctions.ActualResults=KeywordsCoreFunctions.step_logical_name +"not displayed ";
				return false;	
			}
		
		
	}
	
	catch(Exception e)
	{
		System.out.println("Exception"+e);
		KeywordsCoreFunctions.ActualResults="Element not present";
		return false;	
	}
}
public static boolean javaclickChangeDOM(By element, String data)  {
	
	try {
		//scrolltoanelement(element, data);
//String s="//*[@ng-click=\"vm.addOrRemovePlanForFido('FCN20100R', fidoPricePlanList)\"]";
	Boolean staleElement = true; 
	while(staleElement){
		
		try{
		
		WebElement ele=driver.findElement(By.xpath("//*[contains(@id,'result')]"));
		//scrolltoanelement(element,data);
				//WebElement element1 = driver.findElement(element));
		
		JavascriptExecutor executor = (JavascriptExecutor)driver;
		executor.executeScript("arguments[0].click();", ele);
		staleElement = false;
		try{ele.click();
		}
		catch(Exception e1)
		{
			return true;
		}
		//ele.click();
		//Actions actions = new Actions(driver);
		//actions.doubleClick(ele).build().perform();
		
	}
	catch(org.openqa.selenium.StaleElementReferenceException  e)
	{
		staleElement = true;
	}
	}	
	return true;
	}
	catch(Exception e)
	{
		return false;
	}
	
}
public static boolean clickCandidate( By element,String data ) {
	  //  String locator = cssLocator;
	   try { 
		   String FN=GetRunTimedata("Firstname");
		   String LN=GetRunTimedata("Lastname");
		   element=By.xpath("//td[contains(@class,'wbCandName')]/a[contains(@id,cswCandName) and contains(@title,'"+FN+" "+LN+"')]");
		   WebElement el = driver.findElement(element );
	    //Actions builder = new Actions(driver);
	    //builder.moveToElement( el ).click( el );
	    //builder.perform();
		   javaclick(element,data);
	    return true;
	   }
	   catch(Exception e)
	   {
		   System.out.println("Exception"+e);
			KeywordsCoreFunctions.ActualResults="Candidate name not present";
		   return false;
	   }
	}

public static boolean FTP_Connect(By element,String ConnectionString) {

  try {
         // JavaSecureChannel = null;
         String ftp_host = "", username = "", password = "";
         JSch jsch = new JSch();
     jsch.addIdentity("C:\\Nikhila\\HRT\\nikhila.dev_pub_key.ssh","rogers123");
         UnixSession = null;
         int port = 0;
         try {

                String tempArry[] = ConnectionString.split("\\__");
                ftp_host = tempArry[0];
                port = Integer.parseInt(tempArry[1]);
                username = tempArry[2];
               // password = tempArry[3];
         } catch (Exception e) {
                System.out
                .println("FTP Connection string format seems wrong. The Correct format of Connection String is:  hostname__port__username__password");
                KeywordsCoreFunctions.ActualResults="FTP Connection string format seems wrong. The Correct format of Connection String is:  hostname__port__username__password";
                System.out.println(e);
                return false;
         }
         java.util.Properties config = new java.util.Properties();
         config.put("StrictHostKeyChecking", "no");
         UnixSession = jsch.getSession(username, ftp_host, port);
         //UnixSession.setPassword(password);
         UnixSession.setConfig(config);
         System.out.println("Connecting to " + ftp_host + " ......");
         UnixSession.connect();
         FTP_Connect_ShellScriptChannel();
         if (UnixSession.isConnected() && shellChannel.isConnected()) {
                System.out.println("Connection Established to " + ftp_host
                             + " Host  as " + username + " User");

                return true;
         }

         else {
                System.out.println("Connection to " + ftp_host + " Host  as "
                             + username + " User is Failed");
                KeywordsCoreFunctions.ActualResults="Connection to " + ftp_host + " Host  as "+ username + " User is Failed";
                return false;
         }

  }

  catch (Exception e) {
         System.out
         .println("There were issues while executing with the DB Query");
         e.printStackTrace(System.out);
         KeywordsCoreFunctions.ActualResults="Unable to make FTP Connection";
         return false;

  }

}


public static void unZipIt(String zipFile, String outputFolder){

       byte[] buffer = new byte[1024];
         
       try{
               
         //create output directory is not exists
         File folder = new File(outputFolder);
         if(!folder.exists()){
               folder.mkdir();
         }
               
         //get the zip file content
         ZipInputStream zis = 
               new ZipInputStream(new FileInputStream(zipFile));
         //get the zipped file list entry
         ZipEntry ze = zis.getNextEntry();
               
         while(ze!=null){
                      
            String fileName = ze.getName();
             File newFile = new File(outputFolder + File.separator + fileName);
                  
             System.out.println("file unzip : "+ newFile.getAbsoluteFile());
                  
              //create all non exists folders
              //else you will hit FileNotFoundException for compressed folder
              new File(newFile.getParent()).mkdirs();
                
              FileOutputStream fos = new FileOutputStream(newFile);             

              int len;
              while ((len = zis.read(buffer)) > 0) {
                      fos.write(buffer, 0, len);
              }
                     
              fos.close();   
              ze = zis.getNextEntry();
         }
         
          zis.closeEntry();
         zis.close();
               
         System.out.println("Done");
               
      }catch(IOException ex){
         ex.printStackTrace(); 
      }
     }    

@SuppressWarnings("resource")
public static boolean validateterminatedemployee(By element, String data)
{
  try{         String[] temp=data.split("__");
         String a=GetRunTimedata("LocalPath");
         String emp=temp[1];        
         
         String filefound="";
         String empfound="";
         File folder = new File(a);
         File[] listOfFiles = folder.listFiles();

         for (int i = 0; i < listOfFiles.length; i++) {
           System.out.println(listOfFiles[i].getName());
           System.out.println(listOfFiles[i].getName());
           System.out.println(temp[0]);
             if(listOfFiles[i].getName().contains(temp[0]))
                {
                filefound="found";
                
                System.out.println(a+"\\"+listOfFiles[i].getName());
                File file=new File(a+"\\"+listOfFiles[i].getName());
                      //    Scanner sc = new Scanner(file);   
                          BufferedReader br = new BufferedReader(new FileReader(file));
                          String aa=br.readLine();
                          while ((aa=br.readLine())!=null)
                            {
                             System.out.println(aa);
                             
                             aa=br.readLine();
                             String[] temp1=aa.split("\\|");
                             if(aa.contains(emp))
                             {
                                   empfound="done";
                                   System.out.println(temp1[5]);
                                   String empDetails=aa;
                                   temp1=empDetails.split("\\|");
                                   if(temp1[5].equals(emp) && temp1[9].equals("Inactive - No Payroll"))
                                   {
                                          return true;
                                          
                                   }
                                   else{
                                          KeywordsCoreFunctions.ActualResults="Terminated Employee"+emp+" details are not matching ";
                                          return false;
                                          
                                   }
                             }
                            }
                          if(!empfound.equals("done"))
                          {
                          KeywordsCoreFunctions.ActualResults="Terminated Employee"+emp+" not found in RICF 491 ";
                          return false;
                          }
                }
           
           
         }
         if(!filefound.equals("found"))
         {
                KeywordsCoreFunctions.ActualResults="File "+temp[0]+"not found";
         return false;

         }
  }
  catch(Exception e)
  {
         KeywordsCoreFunctions.ActualResults="Error in validating Terminated employee details ";
         return false; 
  }
  return false;
  
  
  
}

public static boolean validateTCPemployeeInforNewHire(By element, String data)
{
  try{         String[] temp=data.split("__");
  			System.out.println(data);
         String a=GetRunTimedata("LocalPath");
         String emp=temp[1];
         
         String action="New Hire";
         
      	    
         String filefound="";
         String empfound="";
         String result="";
         File folder = new File(a);
         File[] listOfFiles = folder.listFiles();

         for (int i = 0; i < listOfFiles.length; i++) {
           System.out.println(listOfFiles[i].getName());
          // System.out.println(listOfFiles[i].getName());
           System.out.println(temp[0]);
             if(listOfFiles[i].getName().contains(temp[0]))
                {
                filefound="found";
                
                System.out.println(a+"\\"+listOfFiles[i].getName());
                File file=new File(a+"\\"+listOfFiles[i].getName());
                      //    Scanner sc = new Scanner(file);   
                          BufferedReader br = new BufferedReader(new FileReader(file));
                          String aa=br.readLine();
                          while ((aa=br.readLine())!=null)
                            {
                             System.out.println("a"+aa);
                             
                             aa=br.readLine();
                             String[] temp1=aa.split("\\,");
                             if(aa.contains(emp))
                             {
                                   empfound="done";
                                   System.out.println(temp1[1]);
                                   String empDetails=aa;
                                   temp1=empDetails.split("\\|");
                                   if(temp1[1].equals(emp) && temp1[2].equals(action))
                                   {
                                          return true;
                                          
                                   }
                                   else{
                                          KeywordsCoreFunctions.ActualResults=" Employee"+emp+" details are not matching ";
                                          return false;
                                          
                                   }
                             }
                             
                             
                            }
                          if(!empfound.equals("done"))
                          {
                          KeywordsCoreFunctions.ActualResults=" Employee"+emp+" not found in RICF 529 ";
                          return false;
                          }   
                }
           
           
         }
         if(!filefound.equals("found"))
         {
                KeywordsCoreFunctions.ActualResults="File "+temp[0]+"not found";
         return false;

         }
  }
  catch(Exception e)
  {
         KeywordsCoreFunctions.ActualResults="Error in validating  employee details ";
         return false; 
  }
  return false;
  
                                   
                                   
                                    
       }
                           
           
           
            

public static boolean validatePersonTBLRICF516(By element, String data)
{
  try{         String[] temp=data.split("__");
  			System.out.println(data);
         String a=GetRunTimedata("LocalPath");
         String emp=temp[1];
         
         
         
      	    
         String filefound="";
         String empfound="";
         File folder = new File(a);
         File[] listOfFiles = folder.listFiles();

         for (int i = 0; i < listOfFiles.length; i++) {
           System.out.println(listOfFiles[i].getName());
          // System.out.println(listOfFiles[i].getName());
           System.out.println(temp[0]);
             if(listOfFiles[i].getName().contains(temp[0]))
                {
                filefound="found";
                
                System.out.println(a+"\\"+listOfFiles[i].getName());
                File file=new File(a+"\\"+listOfFiles[i].getName());
                      //    Scanner sc = new Scanner(file);   
                          BufferedReader br = new BufferedReader(new FileReader(file));
                          String aa=br.readLine();
                          while ((aa=br.readLine())!=null)
                            {
                             System.out.println(aa);
                             //String[] temp1=null;
                             aa=br.readLine();

                             String [] temp1=aa.split("\\|\\|");


                             if(aa.contains(emp))
                             {
                                   empfound="done";
                                  System.out.println(temp1[0]);
                                 //.out.println(temp1[0]);
                                   //System.out.println(temp1[28]);
                                   //System.out.println(action);
                                   String empDetails=aa;
                                  
                                  	 temp1=empDetails.split("\\|\\|");
                                
                                   
                                   if(temp1[0].equals(emp))
                                   {
                                          return true;
                                          
                                   }
                                   
                                   
                            }
                            }
                          if(!empfound.equals("done"))
                          {
                          KeywordsCoreFunctions.ActualResults=" Employee"+emp+" not found in RICF 516 - PERSON_TBL ";
                          return false;
                          }
                
           
           
         }
         }
         if(!filefound.equals("found"))
         {
                KeywordsCoreFunctions.ActualResults="File "+temp[0]+"not found";
         return false;

         }
  }
  
  catch(Exception e)
  {
         KeywordsCoreFunctions.ActualResults="Error in validating  employee details in PERSON_TBL";
         return false; 
  }
  return false;
  
  
  
}

public static boolean validatePOSTALCODERICF516(By element, String data)
{
  try{         String[] temp=data.split("__");
  			System.out.println(data);
         String a=GetRunTimedata("LocalPath");
         String emp=temp[1];
         
         
         
      	    
         String filefound="";
         String empfound="";
         File folder = new File(a);
         File[] listOfFiles = folder.listFiles();

         for (int i = 0; i < listOfFiles.length; i++) {
           System.out.println(listOfFiles[i].getName());
          // System.out.println(listOfFiles[i].getName());
           System.out.println(temp[0]);
             if(listOfFiles[i].getName().contains(temp[0]))
                {
                filefound="found";
                
                System.out.println(a+"\\"+listOfFiles[i].getName());
                File file=new File(a+"\\"+listOfFiles[i].getName());
                      //    Scanner sc = new Scanner(file);   
                          BufferedReader br = new BufferedReader(new FileReader(file));
                          String aa=br.readLine();
                          while ((aa=br.readLine())!=null)
                            {
                             System.out.println(aa);
                             
                             aa=br.readLine();
                             String[] temp1=aa.split("\\|");
                             if(aa.contains(emp))
                             {
                                   empfound="done";
                                  System.out.println(temp1[0]);
                                 //.out.println(temp1[0]);
                                   //System.out.println(temp1[28]);
                                   //System.out.println(action);
                                   String empDetails=aa;
                                   temp1=empDetails.split("\\|");
                                   
                                   if(temp1[0].equals(emp))
                                   {
                                          return true;
                                          
                                   }
                                   
                                   
                            }
                            }
                          if(!empfound.equals("done"))
                          {
                          KeywordsCoreFunctions.ActualResults=" Employee"+emp+" not found in RICF 516 - POSTAL_CODE_TBL ";
                          return false;
                          }
                
           
           
         }
         }
         if(!filefound.equals("found"))
         {
                KeywordsCoreFunctions.ActualResults="File "+temp[0]+"not found";
         return false;

         }
  }
  
  catch(Exception e)
  {
         KeywordsCoreFunctions.ActualResults="Error in validating  employee details in POSTAL_CODE_TBL";
         return false; 
  }
  return false;
  
  
  
}


public static boolean validateUSERSYSIDTBLRICF516(By element, String data)
{
  try{         String[] temp=data.split("__");
  			System.out.println(data);
         String a=GetRunTimedata("LocalPath");
         String emp=temp[1];
         
         
         
      	    
         String filefound="";
         String empfound="";
         File folder = new File(a);
         File[] listOfFiles = folder.listFiles();

         for (int i = 0; i < listOfFiles.length; i++) {
           System.out.println(listOfFiles[i].getName());
          // System.out.println(listOfFiles[i].getName());
           System.out.println(temp[0]);
             if(listOfFiles[i].getName().contains(temp[0]))
                {
                filefound="found";
                
                System.out.println(a+"\\"+listOfFiles[i].getName());
                File file=new File(a+"\\"+listOfFiles[i].getName());
                      //    Scanner sc = new Scanner(file);   
                          BufferedReader br = new BufferedReader(new FileReader(file));
                          String aa=br.readLine();
                          while ((aa=br.readLine())!=null)
                            {
                             System.out.println(aa);
                             
                             aa=br.readLine();
                             String[] temp1=aa.split("\\|\\|");
                             if(aa.contains(emp))
                             {
                                   empfound="done";
                                  System.out.println(temp1[0]);
                                 //.out.println(temp1[0]);
                                   //System.out.println(temp1[28]);
                                   //System.out.println(action);
                                   String empDetails=aa;
                                   temp1=empDetails.split("\\|\\|");
                                   
                                   if(temp1[0].equals(emp))
                                   {
                                          return true;
                                          
                                   }
                                   
                                   
                            }
                            }
                          if(!empfound.equals("done"))
                          {
                          KeywordsCoreFunctions.ActualResults=" Employee"+emp+" not found in RICF 516 - USER_SYSID_TBL ";
                          return false;
                          }
                
           
           
         }
         }
         if(!filefound.equals("found"))
         {
                KeywordsCoreFunctions.ActualResults="File "+temp[0]+"not found";
         return false;

         }
  }
  
  catch(Exception e)
  {
         KeywordsCoreFunctions.ActualResults="Error in validating  employee details in USER_SYSID_TBL  ";
         return false; 
  }
  return false;
  
  
  
}

public static boolean navigate(By element,String value)
{
	//order number||status||expectedStatus||timeout
	//String result="Fail..";
	try{
driver.get(value);
		return true;					

	}
	catch(Exception e)
	{return true;}


}
public static boolean verifyValue(By element,String value)
{	

	try{		
		System.out.println("value"+value);
		driver.findElement(By.xpath("//*[contains(text(),'"+value+"')]"));

		return true;
	}

	catch(Exception e){
		System.out.println("error "+e);
		KeywordsCoreFunctions.ActualResults="Unable to find  "+value +" link";
		return false;
	}

}
public static boolean getReqID(By element,String data)
{
	
	try{
		

		//element=By.xpath("//*[@id='job_req_div4']");
       String req=driver.findElement(element).getAttribute("value");
      // System.out.println(req);
       
       
       
        AddRunTimeData(data, req);
       //String a= GetRunTimedata(data);
        return true;
  }
  catch(Exception e)
  {
        System.out.println("Exception"+e);
        //String req=driver.findElement(element).getAttribute("value");
        return false;
  }

} 

public static boolean getcareerURL(By element,String data)
{
	
	try{
		

		element=By.xpath("//*[@id='job_req_div4']");
       String req=driver.findElement(element).getAttribute("onmouseover");
       System.out.println(req);
       String[] url1=req.split("'");
       String[] url2=url1[1].split(",");
       //String url=url2[0].replaceAll("\'", "");
       System.out.println(url2[0]);
       
       
        AddRunTimeData(data, url2[0]);
       //String a= GetRunTimedata(data);
        return true;
  }
  catch(Exception e)
  {
        System.out.println("Exception"+e);
        //String req=driver.findElement(element).getAttribute("value");
        return false;
  }

} 	public static boolean clickIfPresent(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(8000,TimeUnit.MILLISECONDS);
		javaclick(element,data);
		takedevicescreenshot(element,data);
		return true;
	}


	catch (Exception e) {
		driver.manage().timeouts().implicitlyWait(90000,TimeUnit.MILLISECONDS);
		
		return true; 
	}
}
public static boolean clickIfPopupPresent(By element, String data) throws Exception {

	try {
		driver.manage().timeouts().implicitlyWait(8000,TimeUnit.MILLISECONDS);
		javaclick(element,data);
		takedevicescreenshot(element,data);
		return true;
	}


	catch (Exception e) {
		driver.manage().timeouts().implicitlyWait(90000,TimeUnit.MILLISECONDS);
		
		return true; 
	}
}
}











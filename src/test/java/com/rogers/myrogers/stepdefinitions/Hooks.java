package com.rogers.myrogers.stepdefinitions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import com.rogers.myrogers.utilities.BaseUtil;
import com.rogers.myrogers.utilities.LoadConfig;
import com.rogers.myrogers.wrappers.GenericWrappers;

import cucumber.api.Scenario;
import cucumber.api.java.After;
import cucumber.api.java.Before;

public class Hooks  {
	BaseUtil baseUtil;
	//WebDriver driver=null;
      Scenario scenario;
	String browserName=null;
	 String environment=null;
	public static String userName_Regular_UI=null;
	public static String password_Regular_UI=null;
	public static String userName_Admin_UI=null;
	public static String password_Admin_UI=null;
    public static String perfectoUserName_Mobile=null;
	public static String perfectoPassword_Mobile=null;
	public static String OS_Mobile=null;
	public static String OS_version_Mobile=null;
    public static String manufacturer_Mobile=null;
	public static String model_Mobile=null;
	public static String DeviceName_Mobile=null;
	public static String host_Mobile=null;	
	
	public static String userName_DB=null;
	public static String password_DB=null;
	Properties prop;
	public String hubUrl;
	public String port;
	String expectedMobileUrl;
	public  String expectedUIUrl;
	String expectedDBUrl;
	public  static String MobileBaseUrl ;
	public  static String UIBaseUrl ;
	public  static String DBBaseUrl ;
	public static int loggerCount=1;
	public static String featureNumber=null;
	String downloadFilepath=null;
	public static Logger logger = null;
	public static DesiredCapabilities cap;
	 
   public Hooks(BaseUtil baseUtil) {    	
        this.baseUtil	 = baseUtil; 
    	System.out.println("logger count"+loggerCount);
        System.out.println("inside constructor in hooks"+this.baseUtil.toString());
        System.out.println("outside logger if"+loggerCount);
        //To solve the issue of only last scenario's data getting displayed in logger file
     if(loggerCount==1)
     {
        	File file=new File("./Logs");
        	deleteDirectory(file);
        	if(file.delete())
        	{
        		System.out.println("File is deleted ");
        	}
        	else
        	{
        		System.out.println("File is not deleted ");
        		}
        	PropertyConfigurator.configure("log4j.properties");
        	logger = Logger.getLogger(Hooks.class);
        	               } 
     loggerCount++;
     System.out.println("outside logger if"+loggerCount);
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
    
    @Before("@launch")
    public void before(Scenario scenario) throws FileNotFoundException, IOException{
		
    baseUtil.setScenario(scenario);	
	this.scenario=scenario;
	
		if (scenario.getName().contains("Mobile")){			
			//MobileBaseUrl=	loadConfigAPI();					
			// loadConfig();
			 
		} else if (scenario.getName().contains("API")) {
			
		}
		 else{		
	    browserName="chrome";
	    System.out.println("current scenario"+scenario.getName());
	    //loadConfig();
		invokeApplication(browserName);
		}
	}
	
    public void loadConfig() throws FileNotFoundException, IOException
    {
	System.out.println("inside load config");
	prop=new Properties();
	//File f=new File(this.getClass().getResource("/config/config.properties").toURI());
	File f=new File("./src/test/resources/config/config.properties");
	prop.load(new FileInputStream(f));
	hubUrl=prop.getProperty("HUB");
	port=prop.getProperty("PORT");
	environment = prop.getProperty("Env");
	
	expectedUIUrl=environment + "_UI";
	UIBaseUrl=prop.getProperty(expectedUIUrl);
	
	expectedMobileUrl = environment + "_Mobile";
	MobileBaseUrl = prop.getProperty(expectedMobileUrl);
	
	userName_Regular_UI=prop.getProperty("UserName_Regular_UI");
	password_Regular_UI=prop.getProperty("Password_Regular_UI");
	
	userName_Admin_UI=prop.getProperty("UserName_Admin_UI");
	password_Admin_UI=prop.getProperty("Password_Admin_UI");
      
    perfectoUserName_Mobile=prop.getProperty("perfectoUserName_Mobile");
	perfectoPassword_Mobile=prop.getProperty("perfectoPassword_Mobile");	
	OS_Mobile=prop.getProperty("OS_Mobile");
	OS_version_Mobile=prop.getProperty("OS_version_Mobile"); 
	
    perfectoUserName_Mobile=prop.getProperty("manufacturer_Mobile");
	perfectoPassword_Mobile=prop.getProperty("model_Mobile");	
	OS_Mobile=prop.getProperty("DeviceName_Mobile");
	OS_version_Mobile=prop.getProperty("host_Mobile");
    
	System.out.println(UIBaseUrl+"inside load config in hooks"+userName_Regular_UI+password_Regular_UI+"DB"+DBBaseUrl+"API"+MobileBaseUrl);
	}
    
    public  String getFeatureNumber()
    
    {
    	System.out.println("scenario feature name"+scenario.getId());     	
    	System.out.println("scenario feature name"+scenario.getId().split("-")[1].trim());
    	featureNumber=scenario.getId().split("-")[1].trim();
    	return featureNumber;
    	
    }
   
    public void invokeApplication(String browser)
	{
    	try
    	{
    	System.out.println(scenario.getStatus()+scenario.getName()+"inside invokeapp");
		System.out.println("inside invoke app");
		
			if(browser.equals("chrome"))
			{
				System.out.println("inside chrome");
				//downloadFilepath=System.getProperty("user.dir")+ "\\src\\test\\resources\\downloads";
				//File downloadedFile=new File(downloadFilepath);
				//deleteDirectory(downloadedFile);
				//System.out.println(System.getProperty("user.dir")+"our path");
				System.setProperty("webdriver.chrome.driver", "./src/test/resources/drivers/chromedriver.exe");
				//WebDriver driver=new ChromeDriver();
				//ChromeOptions options = new ChromeOptions();
//				 HashMap<String, Object> chromePrefs = new HashMap<String, Object>();
//				//chromePrefs.put("download.default_directory", downloadFilepath);
//		    options.setExperimentalOption("prefs", chromePrefs);
//			options.addArguments("--disable-extensions");
//		options.addArguments("disable-infobars");
//			options.addArguments("--test-type");
//		    options.addArguments("start-maximized");
//			 cap = DesiredCapabilities.chrome();
//			cap.setCapability(ChromeOptions.CAPABILITY, options);
//			
				baseUtil.setDriver(new ChromeDriver());
				System.out.println("after cap");
				baseUtil.getDriver().manage().window().maximize();
				//UIBaseUrl =LoadConfig.getUIUrl("DashBoard");
				//System.out.println(UIBaseUrl);
				//baseUtil.getDriver().get(UIBaseUrl);
				//driver.get("https://www.qa04bss.rogers.com/web/smb/new-wireless-activation/#/choose-phone");	
			}
			
			else if(browser.equals("ie"))
			{
				baseUtil.setDriver(new InternetExplorerDriver());
				baseUtil.getDriver().manage().window().maximize();
				baseUtil.getDriver().get(UIBaseUrl);
			}
			else
			{
				baseUtil.setDriver(new FirefoxDriver());
				baseUtil.getDriver().manage().window().maximize();
				//baseUtil.getDriver().get(UIBaseUrl);
			}
			logger.info("Application is successfully opened for the scenario - "+scenario.getName()+ " of feature number - "+getFeatureNumber());
    	}
    	
    	catch(Exception e)
    	{
    logger.info("There is an issue in opening the application for the scenario - "+scenario.getName()+" of feature number - "+getFeatureNumber()+e.getMessage());
    		Assert.fail("There is an issue in opening the application for the scenario - "+scenario.getName()+" of feature number - "+getFeatureNumber());
    	}
			 
		}
			
/*	public static boolean DevicesetUp(By element, String data) throws Exception
	{   
		try{

			Perfecto.load(new FileInputStream(new File(System.getProperty("user.dir")+"//PerfectoProperties.properties")));
			String browserName="mobileOS";
			DesiredCapabilities capabilities = new DesiredCapabilities(browserName, "", Platform.ANY);
			
			
			capabilities.setCapability("user", Perfecto.getProperty("perfectoUserName"));
			capabilities.setCapability("password",  Perfecto.getProperty("perfectoPassword") );
			capabilities.setCapability("deviceName", Perfecto.getProperty("DeviceName"));
			capabilities.setCapability("automationName", "Appium");

			capabilities.setCapability("platformVersion", Perfecto.getProperty("os_version"));
			
			String host=Perfecto.getProperty("host");
			// Call this method if you want the script to share the devices with the Perfecto Lab plugin.
		
			PerfectoLabUtils.setExecutionIdCapability(capabilities, host);

					


			driver = new AndroidDriver(new URL("http://" + host + "/nexperience/perfectomobile/wd/hub"), capabilities);			

			Map<String, Object> params1 = new HashMap<>();
			((JavascriptExecutor) driver).executeScript("mobile:handset:ready", params1);

			driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
			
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
			String sce=GetRunTimedata("Scenario_Name");
			setSeanrioName(sce);
			Date now = new Date(); 
			String curTime = new SimpleDateFormat("HH-mm-ss-SSS").format(now);
			AddRunTimeData("ScreenshotFolderName",System.getProperty("user.dir")+"/CustomScreenPrint/"+sce+"_"+"_"+"_"+curTime+"/");
			AddRunTimeData("PDFFolderName",props.getProperty("PDFLocation")+"\\CBT_Screenprints\\"+sce+"\\");

			String applicationName = data;
			
			CleanAndInvokeApplication (element, applicationName);
			return true;
		}
		catch(Exception e)
		{
			System.out.println(e);
			return false;
		}
	}*/

/*	public static boolean DeviceClose(By element, String data) throws Exception {

		try {
			IMobileDevice device = driver.getDevice(Perfecto.getProperty("DeviceName"));
			device.close();
			device.close();

			return true;
		}


		catch (Exception e) {

			System.out.println("Exception"+e);
			e.printStackTrace(System.out);
			KeywordsCoreFunctions.ActualResults="Unable to click on "+KeywordsCoreFunctions.step_logical_name; 
			return false; 
		}

	}*/

    
    
 @After
    public void tearDown(Scenario scenario) {
   
   	System.out.println(scenario.getStatus()+scenario.getName()+"inside tear down");
    	    if (!(scenario.getStatus().equalsIgnoreCase("Passed"))) {
        	scenario.write("Scenario failed");
//      	if(!(scenario.getName().contains("Mobile")))
//      	{
//        	final byte[] screenshot = ((TakesScreenshot) baseUtil.getDriver()).getScreenshotAs(OutputType.BYTES);
//             scenario.embed(screenshot, "image/png"); 
//      	}// ... and embed it in the report.
        }
       else
        {
    	     scenario.write("Scenario finished");    	     
    	   
        }
    	
//    	    String userStoryURL = "https://team.asg.com/browse/CYPRESS-"+ getFeatureNumber();
//    	    String instruction="(Please right click and open in new tab or new window)";
//    	    String userStoryLink="<a href=\""+userStoryURL+"\">User story- "+getFeatureNumber()+"</a><p>"+instruction+"<p>";
//    	    scenario.embed(userStoryLink.getBytes(),"text/html");

//    	    if(!(scenario.getName().contains("Mobile")))
//          	{
//
//        //closingAllBrowserWindows();
//    	    	final byte[] screenshot = ((TakesScreenshot) baseUtil.getDriver()).getScreenshotAs(OutputType.BYTES);
//                scenario.embed(screenshot, "image/png"); 
//          	}
     	    
         }

  
   public void closingAllBrowserWindows()
   {
	   try
		  {
		   System.out.println("Entering close browser method");
		   Thread.sleep(2000);
		   baseUtil.getDriver().quit();
		  logger.info("Browser is closed for the scenario - "+scenario.getName() +" of feature number - "+getFeatureNumber());
		  }
		  catch (Exception e) {
		logger.info("Not able to close browser"+e.getMessage());
		Assert.fail("Not able to close browser");
		
		}

    
 }
}

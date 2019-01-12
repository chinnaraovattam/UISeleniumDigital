package com.rogers.myrogers.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class LoadConfig {
	
	
	static Properties prop=new Properties();
	static String environment;
	
	/*********************LoadFile**********************************/
	
	public static void loadconfig(){
		File f=new File("./src/test/resources/config/config.properties");
		try {
			prop.load(new FileInputStream(f));
		} catch (IOException e) {			
			e.printStackTrace();
		}
		}
	
	/*********************Environment**********************************/
	
	public static String getEnvironment(){
		loadconfig();	
	environment = prop.getProperty("Env");
	return environment;
	}
	
	/*********************URLS**********************************/
	
	public static String getUIUrl(String Module){
		getEnvironment();		
		String expectedUIUrl =Module+"_"+environment+ "_UI";	
		String UIUrl=prop.getProperty(expectedUIUrl);
		return UIUrl;
		}
	
	public static String getAPIUrl(String Module){
		getEnvironment();		
		String expectedAPIUrl =Module+"_"+environment+ "_API";
		System.out.println("ExpectedURL" + expectedAPIUrl);
		String APIUrl=prop.getProperty(expectedAPIUrl);
		return APIUrl;
		}

	
	public static String getDBUrl(String Module){
		getEnvironment();
	String expectedDBUrl = 	Module+"_"+environment+ "_DB";	
	String DBBaseUrl=prop.getProperty(expectedDBUrl);
	return DBBaseUrl;
	}
	
	/*********************Credentials**********************************/
	
	public static String getRegularUserName(String Module,String app){
		loadconfig();		
		String expectedusername =Module+"_UserName_Regular_"+app;		
		String username=prop.getProperty(expectedusername);
		return username;
	}
	
	public static String getRegularPassword(String Module,String app){
		loadconfig();
		String expectedpassowrd =Module+"_Password_Regular_"+app;	
		String password=prop.getProperty(expectedpassowrd);
		return password;
	}
	
	public static String getAdminUserName(String Module,String app){
		getEnvironment();		
		String expectedadminusername =Module+"_UserName_Admin_"+app;	
		String username=prop.getProperty(expectedadminusername);
		return username;
	}
	
	public static String getAdminPassword(String Module,String app){
		getEnvironment();
		String expectedpassword = Module+"_Password_Admin_"+app;
		String password=prop.getProperty(expectedpassword);
		return password;
	}
	
	public static String getNoneUserName(String Module,String app){
		loadconfig();
		String expectedusername =Module+"_UserName_None_"+app;
		String username=prop.getProperty(expectedusername);
		return username;
	}

	public static String getNonePassword(String Module,String app){
		loadconfig();
		String expectedpassowrd =Module+"_Password_None_"+app;
		String password=prop.getProperty(expectedpassowrd);
		return password;
	}

	public static String getDBUserName(String Module){
		loadconfig();
		String expectedusername = 	Module+"_UserName_DB";	
		String username=prop.getProperty(expectedusername);
		return username;
	}
	
	public static String getDBpassword(String Module){
		loadconfig();
		String expectedpassword =Module+"_Password_DB";	
		String password=prop.getProperty(expectedpassword);
		return password;
	}	
	
	

}
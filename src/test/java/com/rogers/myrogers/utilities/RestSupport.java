package com.rogers.myrogers.utilities;

import static com.jayway.restassured.RestAssured.given;
import static io.restassured.RestAssured.config;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.json.Json;
import org.apache.commons.io.IOUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.junit.Assert;
import org.skyscreamer.jsonassert.JSONAssert;
import org.apache.pdfbox.pdmodel.PDDocument;

import com.google.common.collect.Maps;

import com.google.common.reflect.TypeToken;

import com.google.gson.Gson;
import com.jayway.restassured.RestAssured;
import com.jayway.restassured.builder.MultiPartSpecBuilder;
import com.jayway.restassured.builder.RequestSpecBuilder;
import com.jayway.restassured.response.Response;
import com.jayway.restassured.specification.RequestSpecification;
import com.rogers.myrogers.stepdefinitions.Hooks;
import com.rogers.myrogers.wrappers.GenericWrappers;

import cucumber.api.Scenario;
import io.restassured.config.RestAssuredConfig;



public class RestSupport {  
	
	public static String url ;
	public static String authtoken ;
	//public static  String  Baseurl =  Hooks.APIBaseUrl;
	public static  String  Baseurl;  
    public static Response response;    
    public static Logger logger = Logger.getLogger(RestSupport.class);
    public  List<String> valueList=new ArrayList<String>();	
	public  List<String> responsedatalist=new ArrayList<String>();  
	public static String loggedinuser;
	public static String app="API";
    BaseUtil baseUtil;
	public Scenario  scenario;
	public int dbItemsCount=0;
	public  static ArrayList<Integer> pageCount=new ArrayList<Integer>();
	//	public static Map<String,String> dbColumnAndDefaultValues=new HashMap<String,String>();
	JobsDBValidationForCreateJobs jobsDBVal=null;
	public List<String> requestAndDefaultValues=new ArrayList<String>();
	public HashMap<String,String> keyNamePrescence=new HashMap<String,String>();
	GenericWrappers genWrappers=null;

    
    public RestSupport(BaseUtil baseUtil ){    	 
   	 this.baseUtil	 = baseUtil;
     this.scenario=baseUtil.getScenario();   
		//jobsDBVal=new JobsDBValidationForCreateJobs(baseUtil);
		jobsDBVal=new JobsDBValidationForCreateJobs();
		genWrappers=new GenericWrappers();
     PropertyConfigurator.configure("log4j.properties");
     }    
    
    public void baseURL(String module){
     System.out.println("Module Name is"+ module);	
     Baseurl =LoadConfig.getAPIUrl(module);
     System.out.println("base url is"+ Baseurl);
    }
    
   /**
	 * Authorization Token
	 */
	
 public  String  tokenGeneration(String Role,String module){    	
   	String UserName = null;    	
   	String Password=null;
   	String url = null;
   	try{    	
   		if (Role.equalsIgnoreCase("Admin"))	{
   			UserName=  LoadConfig.getAdminUserName(module,app); 
   			System.out.println(UserName);
   			Password= LoadConfig.getAdminPassword(module,app); 
   			System.out.println(Password);
   			
			} else if(Role.equalsIgnoreCase("NonAdmin")){
   			System.out.println("Application" + app);
   			UserName=LoadConfig.getRegularUserName(module,app);   			
   			Password=LoadConfig.getRegularPassword(module,app);   			
   		}   		
			else {
				System.out.println("Application" + app);
				UserName=LoadConfig.getNoneUserName(module,app);
				Password=LoadConfig.getNonePassword(module,app);
			}
   		loggedinuser = UserName;
       RestAssured.rootPath = Baseurl;
       switch(module){
   	case "OMService": url = RestAssured.rootPath+"AsgOMService/jwt/";
                         break;
   	case "DashBoard": url = RestAssured.rootPath+"jwt";
   	                  break;
   	
       }
			System.out.println("url in token gen"+url);
   	RestAssured.useRelaxedHTTPSValidation();
   	Response response1 = given().authentication().preemptive().basic(UserName,Password)
   			.when().get(url); 
   	System.out.println(response1.prettyPrint());
   	JSONArray jsonarr = convertingResponsetoJsonArray(response1);
       authtoken =responseValue(jsonarr,0,"token");    	
		authtoken = "Bearer"+" "+authtoken;		
	    logger.info("Token is generated");

   	}catch(Exception e)
   	{
   		logger.info("There is an issue in generating token"+e.getMessage());
   		Assert.fail("There is an issue in generating token");
   	}    	
   	return authtoken;
	}      	
    

    public String username(){
    	System.out.println("username is" + loggedinuser);
		return loggedinuser;
    	
    }
	
    public  String EndpointURL(String ResourceURL, String QueryParam){		
		try{
		RestAssured.rootPath = Baseurl; 		
 		url = RestAssured.rootPath + ResourceURL+QueryParam; 				
 		scenario.write("End Point URL is" + url) ;
		}catch(Exception e)
    	{
    		logger.info("URL is not formed"+e.getMessage());
    		Assert.fail("There is an issue in forming the Endpoint URL");
    	}
 		return url;
	}
    

	public  String EndpointURLwithNoqueryparam(String ResourceURL){	
		try{
		RestAssured.rootPath = Baseurl;	
		System.out.println("entered in restsupport");
 		url = RestAssured.rootPath + ResourceURL;
 		System.out.println("End Point URL is" + url) ;
		}
    	catch(Exception e)
    	{
    		logger.info("URL is not formed"+e.getMessage());
    		Assert.fail("There is an issue in forming the Endpoint URL");
    	}
 		return url;
	}
                
	public  Response getRequest(String path) throws JSONException { 
		try{
		 response = given().header("authorization",authtoken).when().get(path);
		scenario.write(response.prettyPrint());
		}catch(Exception e)
    	{
    		logger.info("Response is not  generated"+e.getMessage());
    		Assert.fail("There is an issue in generating response.plz check the End point url and params");
    	}
        return response;
    }  
	
	public  Response postRequestwithouttoken(String path) throws IOException {				
		try{
			RequestSpecBuilder builder = new RequestSpecBuilder();
			builder.addMultiPart("userName", "r119Captcha03@mailinator.com");
			builder.addMultiPart("password", "rogers123");
			RequestSpecification requestSpec = builder.build(); 
			response = given().spec(requestSpec)
			        		 .when().post(path);  	
	// response = given().contentType("multipart/form-data").body(Body)					
				//.when().post(path);
		
		}catch(Exception e)
    	{
    		logger.info("Response is not  generated"+e.getMessage());
    		Assert.fail("There is an issue in generating response.plz check the End point url and params");
    	}        
		return response;
	} 
	
	
	public  Response getRequestWithInvalidToken(String path) throws JSONException { 
		try{
		//	authtoken=authtoken+"dfdfdfd";
			authtoken="dfdfdfd";
		System.out.println("authentication token"+authtoken+"path"+path);
		 response = given().header("authorization",authtoken).when().get(path);
		scenario.write(response.prettyPrint());
		logger.info("Empty Response is generated for invalid token");
		}catch(Exception e)
    	{
    		logger.info("Empty Response is not  generated for invalid token"+e.getMessage());
    		Assert.fail("There is an issue in generating empty response for invalid token");
    	}
        return response;
    }   
	
	
	
	public  Response postRequest(String Body, String path) throws IOException {				
		try{
		 response = given().header("authorization",authtoken).contentType("application/json").body(Body)					
				.when().post(path);
		}catch(Exception e)
    	{
    		logger.info("Response is not  generated"+e.getMessage());
    		Assert.fail("There is an issue in generating response.plz check the End point url and params");
    	}        
		return response;
	} 
	
	
	public  Response putRequest(String Body, String path) throws IOException {				
		try{
			
		response = given().header("authorization",authtoken).contentType("application/json").body(Body)					
						.when().put(path);
		}
		catch(Exception e)
    	{
    		logger.info("Response is not  generated"+e.getMessage());
    		Assert.fail("There is an issue in generating response.plz check the End point url and params");
    	}
        
		return response;
	}

	public  Response patchRequest(String path) throws JSONException {
		try{
			response = given().header("authorization",authtoken).when().patch(path);
			scenario.write(response.prettyPrint());
		}catch(Exception e)
		{
			logger.info("Response is not  generated"+e.getMessage());
			Assert.fail("There is an issue in generating response.plz check the End point url and params");
		}
		return response;
	}

	public  Response deleteRequest(String path) throws JSONException { 
		try{
		 response = given().header("authorization",authtoken).when().delete(path);
		scenario.write(response.prettyPrint());
		}catch(Exception e)
    	{
    		logger.info("Response is not  generated"+e.getMessage());
    		Assert.fail("There is an issue in generating response.plz check the End point url and params");
    	}
        return response;
    }      
	
	public  String readFile(String fileName) throws IOException {		
		String filepath=System.getProperty("user.dir")+ "\\src\\test\\resources\\Documents\\APIFiles\\Rule\\"+ fileName;
		logger.info("File Path is" + filepath);
		StringBuilder sb = new StringBuilder();
		BufferedReader br = new BufferedReader(new FileReader(filepath));
		    try {		        
		        String line = br.readLine();
		        while (line != null) {
		            sb.append(line);
		            sb.append("\n");
		            line = br.readLine();
		        }
		     	       
		    } finally {
		        br.close();
		    }	
		
		return sb.toString();
		
	}	
	
	/**
	 * queryparam value with multivariables
	 */
	
	public String queryParamWithMultiValues(String Name, String Values){
		
		  String[] keynames = Name.split("~");
		   String[] keyvalues = Values.split("~");
		   String filtervalue ="";
		   try{
		   for (int i=0;i<keynames.length;i++){
			   String filtervalueform = keynames[i] +"="+keyvalues[i];
			   System.out.println("forming" + filtervalueform);
			   filtervalue =filtervalue.trim() +","+ filtervalueform;		   
		   }
		   }catch(Exception e)
	    	{
	    		logger.info("Error in Query formation"+e.getMessage());
	    		Assert.fail("There is an issue in query param in the end point url");
	    	}
	        
		return filtervalue;
		
	}
	
	
	
	
	
	private void Switch() {
		// TODO Auto-generated method stub
		
	}

	/***
	 * Assertion Utilities
	 * @param response
	 * @return
	 */
	
	
	//Response Code Assertion
	
	public void httpcodeAssertion(Response response,int expResponseCode){
    	    try{
			System.out.println("inside http code assertion actual status");

			int actualStatusCode = response.getStatusCode();
			System.out.println("inside http code assertion actual status"+actualStatusCode);
			System.out.println ("Actual Response code is " + actualStatusCode +"  "  + "Expected Response Code" + expResponseCode);
			Assert.assertEquals(expResponseCode,actualStatusCode);
			logger.info("Actual Response code is " + actualStatusCode +"  "  + "Expected Response Code " + expResponseCode) ;
			System.out.println ("Actual Response code is " + actualStatusCode +"  "  + "Expected Response Code" + expResponseCode);
		}
		catch(Exception e)
        	{
        		logger.info("Response code validation failed"+e.getMessage());
        		Assert.fail("Response is not matched with the expected one");
        	}
            
			
    }
	
	public  JSONArray convertingResponsetoJsonArray(Response response){
		JSONArray jsonArr = null;
		try{
		if (response.asString().startsWith("[")){
		 jsonArr = new JSONArray(response.asString());
		} else {
			jsonArr = new JSONArray("[" + response.asString() + "]");
		}
		}catch(Exception e)
    	{
    		logger.info("Response is not convereted to JSON Array"+e.getMessage());
    		Assert.fail("Response is not converted to JSON Array");
    	}
        
		return jsonArr;
	}	
	
   public  String keyPresence(JSONArray jsonArr,int index,String KeyName){	
		
	   boolean keyflag = false;
		try{
		 JSONObject jsonObj = jsonArr.getJSONObject(index);	
		 keyflag= jsonObj.has(KeyName);
		 		 	    
		}catch(Exception e) {
			 logger.info("Keyname not exist in response"+e.getMessage());
			   Assert.fail("KeyName not present");
			
		}
		    return String.valueOf(keyflag);
	}
	

	public  List<String> keyNames(JSONArray jsonArr){
		List<String> keyset = new ArrayList<String>();
		try{
			for (int i = 0; i < jsonArr.length(); i++) {
				JSONObject object = jsonArr.optJSONObject(i);
				Iterator<String> iterator = object.keys();
				while(iterator.hasNext()) {
					String currentKey = iterator.next();
					if (!keyset.contains(currentKey)){
						keyset.add(currentKey);
					}
				}

			}
		}catch(Exception e) {
			logger.info("Keyname not exist in response"+e.getMessage());
			Assert.fail("KeyName not present");

		}
		return keyset;
	}

	public List<String> responseValues(Response response,String KeyName){
		JSONArray jsonArr = convertingResponsetoJsonArray(response);
		List<String> valuelist=new ArrayList<String>();
		try{
		 for (int i = 0; i < jsonArr.length(); i++) {	
			 JSONObject jsonObj = jsonArr.getJSONObject(i);	
			 valuelist.add( jsonObj.get(KeyName).toString());			 
			// valuelist.add( "\"" +jsonObj.get(KeyName).toString()+"\""); 	 		    	
	 		 }
		}catch(Exception e)
    	{
    		logger.info("Values for the "+ KeyName + "is not retrieved"+e.getMessage());
    		Assert.fail("Values are not retrieved from the response for the required param");
    	}
        
		return valuelist;		
	}
	
	
	
	public  String responseValue(JSONArray jsonArr,int index, String KeyName){	
		
		Object objectvalue = null;
		try{			
		 JSONObject jsonObj = jsonArr.getJSONObject(index);		 
		 objectvalue= jsonObj.get(KeyName);	
		 System.out.println("object value"+objectvalue);
		}catch(Exception e) {	
			   logger.info("Value is not retrieved from the response"+e.getMessage());
			   Assert.fail("Value is not retrieved");
		
		}
		    return objectvalue.toString();
	}
	
public  List<String> responseValues(JSONArray jsonArr, String KeyName){	
		
	List<String> valuesList=new ArrayList<String>();
		try{	
			for (int i = 0; i < jsonArr.length(); i++) 
			{	
		 JSONObject jsonObj = jsonArr.getJSONObject(i);		 
		 valuesList.add(jsonObj.get(KeyName).toString());
		 }
			logger.info("Response values are created"+valuesList);
			}
		
		 
		catch(Exception e) {	
			   logger.info("Value is not retrieved from the response"+e.getMessage());
			   Assert.fail("Value is not retrieved");
		
		}
		    return valuesList;
	}
	

	public  String subArrayValue(JSONArray jsonArr,int index, String KeyName){	
		String[] subkeyname = KeyName.split("-");	
		int subkeyposition = subkeyname.length-1;
		Object Responseobjectvalue1 = null;
		Object objectValue = null;
		try{
			JSONObject jsonObj = jsonArr.getJSONObject(index);		  
			  objectValue= jsonObj.get(subkeyname[0]);
			  JSONArray jsoncontentArr =(JSONArray) jsonObj.get(subkeyname[0]);		 
			  Responseobjectvalue1= jsoncontentArr.getJSONObject(0).get(subkeyname[subkeyposition]);
			
		    }catch(Exception e) {
		    	 logger.info("Value is not retrieved "+e.getMessage());
			   Assert.fail("Value is not retrieved");
			  
		   }
		    return Responseobjectvalue1.toString();
	}
	
	
	public  List<String> subArrayResponseValueList(JSONArray jsonArr,int index, String KeyName){	
		String[] subkeyname = KeyName.split("-");	
		int subkeyposition = subkeyname.length-1;		
		Object objectvalue = null;
		List<String> Responseobjectvalue = new ArrayList<String>();
		try{
		  JSONObject jsonObj = jsonArr.getJSONObject(index);		  
		  objectvalue= jsonObj.get(subkeyname[0]);		 	  		    	
		  JSONArray jsoncontentArr =(JSONArray) jsonObj.get(subkeyname[0]);
		  for (int j=0;j<jsoncontentArr.length();j++){
			  String value1= jsoncontentArr.getJSONObject(j).get(subkeyname[subkeyposition]).toString();
			  if (value1.contains(",")){
				  String[] arry = value1.split(",");				  
				  Responseobjectvalue.add(GenericWrappers.listSortingConvertingtoString(arry));				  
			  }else{
				   Responseobjectvalue.add(value1);
		  }
		  }
		    }catch(Exception e) {			
			   Assert.fail("Value is not retrieved");
			   logger.info("Value is not retrieved from the response"+e.getMessage());
		   }
		    return Responseobjectvalue;
	 }
	
	
	public RestSupport validateEmptyResponse()
	{
		try{ 
			JSONArray jsonArr = convertingResponsetoJsonArray(response);
	    System.out.println("inside response emptu validatoin"+jsonArr.length());
		if(jsonArr.length()!=0)
		{
			logger.info("Empty response is not coming");
		Assert.fail("Empty response is not coming");
		}
		else{
			logger.info("Empty response is coming");	
		}
		
		}
		catch(Exception e)
		{
		logger.info("Not able to verify the length of response"+e.getMessage());
		Assert.fail("Not able to verify the length of response");
		}
		return this;
	}
	
	
	public  void responseValidation(Response response,String keyName,String keyValue){
		String Responsevalue=null;
		System.out.println("inside response validation"+keyValue);
		JSONArray jsonArr = convertingResponsetoJsonArray(response);
			try{ 
			if (jsonArr.length()!= 0){	
	 		 for (int i = 0; i < jsonArr.length(); i++) {			
					Responsevalue = responseValue(jsonArr, i, keyName);
	 		    if(Responsevalue.startsWith("[")){
	 		    	Responsevalue = Responsevalue.replace("["," ").replace("]"," ").replace("\"", " ");
	 		    }
					System.out.println(  "Expected one" + keyValue);
					System.out.println("Value retrieved from resposne is " + Responsevalue.trim() );

					Assert.assertEquals(keyValue,Responsevalue.trim());
	 		   }
			}
			else{
				Assert.fail("empty response is displayed without error message");
			}
	 		   }catch(Exception e) {
	 			  logger.info("Keyvalue is not matched"+e.getMessage());
	 			 scenario.write("Value retrieved from resposne is " + Responsevalue +
					"is not matched with expected" + keyValue);
	 			   Assert.fail("Key value  is not matching");
	 			  
	 			   
	 		   }
		   }
	
	

	
	
	public void dbresponseValidationWithResponseparam(Response response,String ResponseKeyNames,String QueryConstantName,String QColumnName,String QColumnValue,String RetrievalColumnName){
		
		 JSONArray jsonArr = convertingResponsetoJsonArray(response);
		 System.out.println("response in db response"+response.prettyPrint());
	 		try{ 
	 			
	 			String FinalQuery = null;
	 		 for (int i = 0; i < jsonArr.length(); i++) {			
	 		    String Responsevalue = responseValue(jsonArr, i, ResponseKeyNames);	
	 		    logger.info("Response Value is" +Responsevalue);	 		   
	 		    String QueryConditionColumnvalue = responseValue(jsonArr, i, QColumnValue);	 		
	 		    String Query =DatabaseConnectivity.gettingQuery(QueryConstantName);		    	  
	    	    FinalQuery = Query.replace("{columnvalue}", QueryConditionColumnvalue).replace("{columnname}", QColumnName);	    	   	    	    
	    	    logger.info("final query is" + FinalQuery);	
	    	    scenario.write("final query is" + FinalQuery);
	 		    String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, RetrievalColumnName);	
	 		    System.out.println("value from db"+DBValue);
	 		    scenario.write("Response Value"+ Responsevalue.trim()+"  " + "Value in DB"+DBValue);
	 		    Assert.assertEquals(Responsevalue.trim(), DBValue);	
	 		    }		
	 		   }catch(Exception e) {			
	 			   Assert.fail("Value is not matched with DB");
	 			   logger.info("Value is not matched with DB"+e.getMessage());
	 		   }
	}
	 		public void userDbresponseValidationWithResponseparam(Response response,String responseKeyName,String queryConstantName,String QColumnName,String QColumnValue,String retrievalColumnName)
	 		{
	 			
	 			 JSONArray jsonArr = convertingResponsetoJsonArray(response);
	 			 System.out.println("response in db response"+response.prettyPrint());
	 			 System.out.println("key response in db response"+responseKeyName);
	 		     keyNamePrescence.clear();
	 		 		try{ 
	 		 			
	 		 			String FinalQuery = null;
	 		 			
	 		 		 for (int i = 0; i < jsonArr.length(); i++) {
	 		 			 System.out.println("key prescence"+keyPresence(jsonArr, i, responseKeyName));
	 		 			if(keyPresence(jsonArr, i, responseKeyName).equalsIgnoreCase("true"))
	 		 			{
	 		 		
	 		 		    String Responsevalue = responseValue(jsonArr, i, responseKeyName);	
	 		 		    logger.info("Response Value is" +Responsevalue);	 		   
	 		 		    String QueryConditionColumnvalue = responseValue(jsonArr, i, QColumnValue);	 		
	 		 		    String Query =DatabaseConnectivity.gettingQuery(queryConstantName);		    	  
	 		    	    FinalQuery = Query.replace("{columnvalue}", QueryConditionColumnvalue).replace("{columnname}", QColumnName);	    	   	    	    
	 		    	    logger.info("final query is" + FinalQuery);	
	 		    	    scenario.write("final query is" + FinalQuery);
	 		 		    String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, retrievalColumnName);	
	 		 		    System.out.println("value from db"+DBValue);
	 		 		    scenario.write("Response Value"+ Responsevalue.trim()+"  " + "Value in DB"+DBValue);
	 		 		    if(!(retrievalColumnName.equalsIgnoreCase("roles")))
	 		 		    {
	 		 		    Assert.assertEquals(Responsevalue.trim(), DBValue);	
	 		 		    }
	 		 		    else
	 		 		    {
	 		 		    	System.out.println("assert true");
	 		 		    	 Assert.assertTrue(Responsevalue.contains(DBValue));		
	 		 		    }
	 		 		   }
	 		 			 logger.info("value is matched with db");
	 		 		 }
	 		 		   }catch(Exception e) {			
	 		 			   Assert.fail("Value is not matched with DB");
	 		 			   logger.info("Value is not matched with DB"+e.getMessage());
	 		 		   }
	}
	
	 		public void verifyingWhetherExactRowsAreRetrievedForUsers(Response response,String queryConstantName,String QColumnName,String QColumnValue)
	 		{
	 			System.out.println("inside verify whether");
	 			
	 			 JSONArray jsonArr = convertingResponsetoJsonArray(response);
	 			 System.out.println("response in db response"+response.prettyPrint());
	 			 
	 			try{ 
	 		 			
	 		 			String FinalQuery = null;
	 		 				   
	 		 			 String Query =DatabaseConnectivity.gettingQuery(queryConstantName);		    	  
	 		    	    FinalQuery = Query.replace("{columnvalue}",QColumnValue).replace("{columnname}", QColumnName);	    	   	    	    
	 		    	    logger.info("final query is" + FinalQuery);	
	 		    	    scenario.write("final query is" + FinalQuery);
	 		 		    List<String> DBValue = DatabaseConnectivity.queryConditionReturnSpecificList(FinalQuery,QColumnName);	
	 		 		    System.out.println("value from db"+DBValue);
	 		 		 for (int i = 0; i < jsonArr.length(); i++) {
	 		 			
	 		 			String Responsevalue = responseValue(jsonArr, i, QColumnName);	
	 		 		    logger.info("Response Value is" +Responsevalue);
	 		 		    scenario.write("Response Value"+ Responsevalue.trim()+"  " + "Value in DB"+DBValue);
	 		 		   		    	System.out.println("assert true");
	 		 		   		   Assert.assertTrue(DBValue.contains(Responsevalue));
	 		 		 logger.info("value is matched with db");
	 		 		 }
	 		 		 }
	 		 		   catch(Exception e) {			
	 		 			   Assert.fail("Value is not matched with DB");
	 		 			   logger.info("Value is not matched with DB"+e.getMessage());
	 		 		   }
	}
		

	
	
	public void dbresponseValidationWithparam(Response response,String ResponseKeyNames,String QueryConstantName,String QColumnName,String QColumnvalue,String RetrievalColumnName){
		
		 JSONArray jsonArr = convertingResponsetoJsonArray(response);
	 		try{ 			
	 		 for (int i = 0; i < jsonArr.length(); i++) {			
	 		    String Responsevalue = responseValue(jsonArr, i, ResponseKeyNames);	 		    	 		    
	 		    String Query =DatabaseConnectivity.gettingQuery(QueryConstantName);	 		  
	    	    String FinalQuery = Query.replace("{columnname}", QColumnName).replace("{columnvalue}", QColumnvalue);	    	   
	    	    logger.info("final query is" + FinalQuery);	
	    	    scenario.write("final query is" + FinalQuery);
	 		    String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, RetrievalColumnName);
	 		    Assert.assertEquals(Responsevalue.trim(), DBValue);	
	 		   }		
	 		   }catch(Exception e) {			
	 			   Assert.fail("Value is not matched with DB");
	 			   logger.info("Value is not matched with DB"+e.getMessage());
	 		   }
		
	}
	
	
	public void dbresponseValidationWithparam(JSONArray jsonArr,String ResponseKeyNames,String QueryConstantName,String QColumnName,String QColumnvalue,String RetrievalColumnName){

		try{
			for (int i = 0; i < jsonArr.length(); i++) {
				String Responsevalue = responseValue(jsonArr, i, ResponseKeyNames);
				String Query =DatabaseConnectivity.gettingQuery(QueryConstantName);
				String FinalQuery = Query.replace("{columnname}", QColumnName).replace("{columnvalue}", QColumnvalue);
				logger.info("final query is" + FinalQuery);
				scenario.write("final query is" + FinalQuery);
				String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, RetrievalColumnName);
				Assert.assertEquals(Responsevalue.trim(), DBValue);
			}
		}catch(Exception e) {
			Assert.fail("Value is not matched with DB");
			logger.info("Value is not matched with DB"+e.getMessage());
		}

	}


	public void dbresponseValidationJSONAssert(Response response,String ResponseKeyNames,String QueryConstantName,String QColumnName,String QColumnValue,String RetrievalColumnName){
		
		 JSONArray jsonArr = convertingResponsetoJsonArray(response);
	 		try{ 
	 			
	 			String FinalQuery = null;
	 		 for (int i = 0; i < jsonArr.length(); i++) {			
	 		    String Responsevalue = responseValue(jsonArr, i, ResponseKeyNames);	
	 		    logger.info("response Value is" +Responsevalue);	 		   
	 		    String QueryConditionColumnvalue = responseValue(jsonArr, i, QColumnValue);	 		
	 		    String Query =DatabaseConnectivity.gettingQuery(QueryConstantName);		    	  
	    	    FinalQuery = Query.replace("{columnvalue}", QueryConditionColumnvalue).replace("{columnname}", QColumnName);	    	   	    	    
	    	    logger.info("final query is" + FinalQuery);	
	    	    scenario.write("final query is" + FinalQuery);
	 		    String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, RetrievalColumnName);	 		 
	 		    JSONAssert.assertEquals(Responsevalue, DBValue, false);	
	 		   }		
	 		   }catch(Exception e) {			
	 			   Assert.fail("Value is not matched with DB");
	 			   logger.info("Value is not matched with DB"+e.getMessage());
	 		   }
		
	}
	

	
	
	public void dbResonseListValidation(Response response,String Query,String reqcolumn,String responsekeyname){		
		try{
		valueList = DatabaseConnectivity.retrievingListofStringValuesfromDB(Query, reqcolumn);			    
	    responsedatalist= responseValues(response, responsekeyname);	    
	    comparingArrayList(valueList, responsedatalist);		
	    valueList.clear();	
		}catch(Exception e)
    	{
    		logger.info("Response values is not matched with Database"+e.getMessage());
    		Assert.fail("Response values are not matached with databases values");
    	}
        
	}
	
	public void dbResponseListValidation(JSONArray jsonArr,String Query,String reqcolumn,String responsekeyname){		
		try{
		valueList = DatabaseConnectivity.retrievingListofStringValuesfromDB(Query, reqcolumn);
		  responsedatalist= responseValues(jsonArr, responsekeyname);	    
	    comparingArrayList(valueList, responsedatalist);	
	    dbItemsCount=valueList.size();
	    valueList.clear();	
	    responsedatalist.clear();
		}catch(Exception e)
    	{
    		logger.info("Response values is not matched with Database"+e.getMessage());
    		Assert.fail("Response values are not matached with databases values");
    	}
        
	}
		
	public void dbuniqueResonseListValidation(Response response,String Query,String reqcolumn,String responsekeyname){		
		try{
		valueList = DatabaseConnectivity.retrievingListofStringValuesfromDB(Query, reqcolumn);
		valueList=valueList.stream().distinct().collect(Collectors.toList());
	    responsedatalist= responseValues(response, responsekeyname);	    
	    comparingArrayList(valueList, responsedatalist);		
	    valueList.clear();	
		}catch(Exception e)
    	{
    		logger.info("Response values is not matched with Database"+e.getMessage());
    		Assert.fail("Response values are not matached with databases values");
    	}
        
	}
	
	/**
	 * Array List Comparision
	 */
	
	public void comparingArrayList(List<String> DBList,List<String> ResponseList ){
		Collections.sort(DBList);	
		scenario.write("DBvalues" + DBList);
		Collections.sort(ResponseList);		 
		scenario.write("response values" + ResponseList);
		 if (DBList.equals(ResponseList)){
		    	scenario.write("Both are matched");	    	
		   }else{
		    	Assert.fail("Values are not matched");	    	
		  }
		 
	}
	
	public void emptyResponse(Response response){
		JSONArray jsonarr = convertingResponsetoJsonArray(response);	   
		   if (jsonarr == null || jsonarr.length() == 0){
			   scenario.write("Empty response is retruned as expected because filter param is not exist ");		   
		   }else {
			   Assert.fail("Response is displayed with eventhough attributes are not available");
		   }
	}
	
	
	/**
	 * When all DB columns are displayed in response
	 */
	public void responseandDBValidation(JSONArray jsonArr,String QueryConstant, String responseuniquekey,String ConditionalColumnName,List<String> ResponseParams,List<String>DBColumns){
		String FinalQuery;		 
	 		try{	 			
	 		 for (int i = 0; i < jsonArr.length(); i++) {		 		    		   
	 		    String QueryConditionColumnvalue = responseValue(jsonArr, i, responseuniquekey);	 		
	 		    String Query =DatabaseConnectivity.gettingQuery(QueryConstant);		    	  
	    	    FinalQuery = Query.replace("{columnvalue}", QueryConditionColumnvalue).replace("{columnname}", ConditionalColumnName);	    	   	    	    
	    	    logger.info("final query is" + FinalQuery);	
	    	    scenario.write("final query is" + FinalQuery);
	    	    List<String> DBvalues= DatabaseConnectivity.fetchColumnValuesList(FinalQuery, DBColumns);	    	    		  
	        	System.out.println("Values in DB" + DBvalues);
	        	List<String> responseValues =  responsevaluesList(jsonArr,i,ResponseParams,DBvalues);
	        	System.out.println("Values in response" + responseValues);
	        	DBvalues.removeAll(Collections.singleton(null));
				scenario.write("DB Values List" + DBvalues + "  "+ "response values list" + responseValues);
				logger.info("DB Values List" + DBvalues + "  "+ "response values list" + responseValues);
	        	if (DBvalues.equals(responseValues)){
	        		scenario.write("Both are equal");	        		
	        	} else {
	        		logger.info("Please check the list & all responseparams");
	        		Assert.fail("Please check the list & all responseparams");
	        	} 		
	        }
	 		}catch(Exception e){
	 			logger.info("Response values is not matched with Database"+e.getMessage());
	    		Assert.fail("Response values are not matached with databases values");
	 		}
	
	}
	
	public String responseValueConversionForPrinters(String responseUniqueKey,String responseValue)
	{
		String convertedResponseValue=null;
		try
		{
		switch(responseUniqueKey)
			{
	
				case "language":convertedResponseValue=DB_Statuses_Enum.getPrinterLanguageID(responseValue);
			break;
				case "protocol" :convertedResponseValue=DB_Statuses_Enum.getPrinterProtocolID(responseValue);
			break;
				case "state" :convertedResponseValue=DB_Statuses_Enum.getPrinterStateID(responseValue);
			break;
				case "queueStatus" :convertedResponseValue=DB_Statuses_Enum.getQueueStatusID(responseValue);
			break;
	
			}
		logger.info("inside switch"+responseUniqueKey+"before conversion"+responseValue+"converted"+convertedResponseValue);
			logger.info("Conversion is happened for response values of Printer for database validation");
		}
		catch(Exception e)
		{
			logger.info("Conversion is not happened for response values of Printer for database validation"+e.getMessage());
			Assert.fail("Conversion is not happened for response values of Printer for database validation");
			
		}
		return convertedResponseValue;
	}
		

	
	public void responseandDBValidationForPrinters(JSONArray jsonArr,String conditionalQuery, String responseUniqueKey,String conditionalColumnName,List<String> responseParams,List<String>dbColumns){
		String finalQuery;
		
	 		try{	 			
	 		 for (int i = 0; i < jsonArr.length(); i++) {		 		    		   
	 		    String queryConditionColumnValue = responseValue(jsonArr, i, responseUniqueKey);
	 		   finalQuery =conditionalQuery.replace("{columnvalue}", queryConditionColumnValue).replace("{columnname}", conditionalColumnName);
	    	    logger.info("final query is" + finalQuery+"DB"+dbColumns+"response params"+responseParams);
	    	   	    List<String> dbValues= DatabaseConnectivity.fetchColumnValuesList(finalQuery,dbColumns);
	        	    	List<String> responseValues = responseValuesListForPrinters(jsonArr,i,responseParams,dbValues);
	        	   	dbValues.removeAll(Collections.singleton(null));
	              logger.info("Final Values in DB after removing nulls" + dbValues);
	              logger.info("Values in response" + responseValues);
	        	if (dbValues.equals(responseValues)){
	        		scenario.write("Both are equal");
	        		logger.info("Both are equal");
	        	} else {
	        		logger.info("Please check the list & all responseparams");
	        		Assert.fail("Please check the list & all responseparams");
	        		
	        	} 		
	        }
	 		}catch(Exception e){
	 			logger.info("Response values is not matched with Database"+e.getMessage());
	    		Assert.fail("Response values are not matached with databases values");
	 		}
	
	}
	public void responseandDBValidationForDocumentsTable(String documentID,String documentNameFromTestData)
	{String finalQuery=null;
		String queryConditionColumnValue = documentID;
		String documentName=null;
		ArrayList<String> dbColumns=new ArrayList<String>(Arrays.asList("type"));
		System.out.println("inside document validatoin");
		try
		{
			String query = DatabaseConnectivity.gettingQuery("db_documents");
			finalQuery =query.replace("{columnvalue}", queryConditionColumnValue).replace("{columnname}", "id");
			List<String> dbValues=DatabaseConnectivity.fetchColumnValuesList(finalQuery,dbColumns);
			//if (!((dbValues.get(0).equalsIgnoreCase(documentNameFromTestData))&& (dbValues.get(1).equalsIgnoreCase("1"))))
			if (!(dbValues.get(0).equalsIgnoreCase("1")))
			{
				logger.info("Document type - "+dbValues.get(0)+" of the doc id - "+documentID+ "mentioned in DB is not matching with the one given - "+documentNameFromTestData);
				Assert.fail("Document type - "+dbValues.get(0)+" of the doc id - "+documentID+ "mentioned in DB is not matching with the one given - "+documentNameFromTestData);
			}
			else
			{
				logger.info("Document type - "+dbValues.get(0)+" of the doc id- "+documentID+ "mentioned in DB is matching with the one given - "+documentNameFromTestData);
			}

		}
		catch(Exception e)
		{
			logger.info("Doc id  - "+documentID+" is not there in the documents table in Database"+e.getMessage());
			Assert.fail("Doc id  - "+documentID+" is not there in the documents table in Database");
		}

	}
/*
	public void responseandDBValidationForTimeStampFields(String jobID,String query,String conditionalColumnName,List<String>dbColumns) {
		String finalQuery = null;
		try {


			finalQuery = query.replace("{columnvalue}", jobID).replace("{columnname}", conditionalColumnName);
			List<Timestamp> dbValues = DatabaseConnectivity.queryConditionReturnSpecificTimeStampList(finalQuery, dbColumns);
			for (Timestamp dbValue : dbValues) {
				if (!(dbValue.getTime() <= genWrappers.getCurrentUTCTimeinMilliSeconds())) {
					logger.info("Some of the time stamp fields are not having correct value");
					Assert.fail("Some of the time stamp fields are not having correct value");
				}
			}
			logger.info("Time stamp fields are aving correct values");

		} catch (Exception e) {
			logger.info("There is a difficulty in getting values of timestamp fields"+e.getMessage());
			Assert.fail("There is a difficulty in getting values of timestamp fields");

		}
	}*/

	public void responseandDBValidationForTimeStampFields(List<String> dbValues,List<String> dbColumns,List<String>dbTimeStampFields) {
		try {
			System.out.println("inside time stamp validatoin");
			String dbDateTimeVal=null;
			logger.info("inside timestamp val");
			System.out.println("dbValues"+dbValues);
			System.out.println("dbColumns"+dbColumns);
			System.out.println("dbTime Stamp fields"+dbTimeStampFields);
			System.out.println("db column index"+dbColumns.indexOf(dbTimeStampFields.get(0)));

			for (String db_TimeStamp_Column : dbTimeStampFields) {
				dbDateTimeVal=dbValues.get(dbColumns.indexOf(db_TimeStamp_Column));
				String[] dateTime=dbDateTimeVal.split("\\s+");
				dbDateTimeVal=dateTime[0];
				System.out.println("dbdate"+dbDateTimeVal);
				if(!((dbDateTimeVal).equalsIgnoreCase(genWrappers.getCurrentUTCDate())))
				{
					logger.info("Some of the time stamp fields - "+db_TimeStamp_Column+" are not having correct value");
					Assert.fail("Some of the time stamp fields - "+db_TimeStamp_Column+" are not having correct value");
				}
				logger.info("Time stamp field is - "+ db_TimeStamp_Column+" having correct values - "+dbDateTimeVal);

			}
			logger.info("Time stamp fields are having correct values");
		}


		catch(Exception e)
		{
			logger.info("There is a difficulty in getting values of timestamp fields"+e.getMessage());
			Assert.fail("There is a difficulty in getting values of timestamp fields");
		}


	}

	public void setDefaultAndComputedValuesForCreateJob(JobsDBValidationForCreateJobs jobsDBVal)
	{
		try {
			requestAndDefaultValues.clear();
			System.out.println("inside set default");
			//getting values of variables in user defined class and storing it in arraylist for comparison
			requestAndDefaultValues.add(jobsDBVal.getWhenRequested());
			requestAndDefaultValues.add(jobsDBVal.getCreator());
			requestAndDefaultValues.add(jobsDBVal.getDescription());
			requestAndDefaultValues.add(jobsDBVal.getStopPage());
			requestAndDefaultValues.add(jobsDBVal.getPriority());
			requestAndDefaultValues.add(jobsDBVal.getDocumentTitle());
			requestAndDefaultValues.add(jobsDBVal.getLastPrintedPage());
			requestAndDefaultValues.add(jobsDBVal.getStartPage());
			requestAndDefaultValues.add(jobsDBVal.getWhenCompleted());
			requestAndDefaultValues.add(jobsDBVal.getCopiesToBePrinted());
			requestAndDefaultValues.add(jobsDBVal.getPrinterID());
			requestAndDefaultValues.add(jobsDBVal.getCopiesPrinted());
			requestAndDefaultValues.add(jobsDBVal.getStatus());

			logger.info("Values in user class " + requestAndDefaultValues + " are updated");
			System.out.println("Values in user class" + requestAndDefaultValues);
		}
		catch(Exception e)
		{
			logger.info("Values in user class - " + requestAndDefaultValues + " are not updated");
			Assert.fail("Values in user class - " + requestAndDefaultValues + " are not updated");
		}
	}

	public void responseandDBValidationForCreateJobsForRespondingWithIDs(String jobID,String conditionalQuery,String conditionalColumnName,List<String> dbColumnsForVal,List<String> currentTimeStampCols,JobsDBValidationForCreateJobs jobsDBVal){
		String finalQuery=null;
		List<String> dbColumns=((List) ((LinkedList) dbColumnsForVal).clone());
		try{

			System.out.println("response ids in validation method"+jobID+"dbColumns in response"+dbColumns);
			finalQuery =conditionalQuery.replace("{columnvalue}",jobID).replace("{columnname}", conditionalColumnName);
			List<String> dbValues= DatabaseConnectivity.fetchColumnValuesList(finalQuery,dbColumns);
			String docIDFromDB=dbValues.get(dbColumns.indexOf("documents_id"));
			logger.info("Final Columns in DB before removing time fields and document id before" + dbColumns);
			logger.info("Final Values in DB before removing time fields and document id before" + dbValues);
			System.out.println("document name in response validation"+jobsDBVal.getDocumentName()+"printer name in response val"+jobsDBVal.getPrinterID());
			responseandDBValidationForDocumentsTable(docIDFromDB,jobsDBVal.getDocumentName());
			responseandDBValidationForTimeStampFields(dbValues,dbColumns,currentTimeStampCols);
			logger.info("Final Columns in DB before removing time fields and document id" + dbColumns);
			logger.info("Final Values in DB before removing time fields and document id" + dbValues);
			dbValues.remove(dbColumns.indexOf("documents_id"));
			dbColumns.remove("documents_id");
			logger.info("Final columns in DB after removing document id" + dbColumns);
			logger.info("Final Values in DB after removing document id" + dbValues);
			int i=0;
			for(String currentTimeStampCol:currentTimeStampCols)
			{
				int index=dbColumns.indexOf(currentTimeStampCol);
				System.out.println(index+" index "+dbColumns.indexOf(currentTimeStampCol));
				dbValues.remove(index);
				dbColumns.remove(currentTimeStampCol);
				logger.info("Final Cols in DB after removing time fields and document id" +i + dbColumns);
				logger.info("Final Values in DB after removing time fields and document id" +i + dbValues);
				i++;
			}
			logger.info("Finals Cols in DB after removing time fields and document id" + dbColumns);
			logger.info("Finals Values in DB after removing time fields and document id" + dbValues);
			setDefaultAndComputedValuesForCreateJob(jobsDBVal);
			if (requestAndDefaultValues.equals(dbValues)){
				scenario.write("Both are equal");
				logger.info("Both are equal");
			} else {
				logger.info("Values stored in the jobs table is not matching with the given test data");
				Assert.fail("Values stored in the jobs table is not matching with the given test data");

			}

		}catch(Exception e){
			logger.info("There is an issue in comparing values stored in the jobs table with the given test data");
			Assert.fail("There is an issue in comparing values stored in the jobs table with the given test data");
		}

	}

public List<String> responsevaluesList(JSONArray Arr,int index,List<String> ResponseKeyNames,List<String> DBValues){
		
		List<String> Responsevalues= new ArrayList<String>();		
		try {					   		
		for (int i=0;i<DBValues.size();i++){			
		   if(DBValues.get(i) != null){			
		    System.out.println("Not Null Values" + DBValues.get(i) );	
			String value = Arr.getJSONObject(index).get(ResponseKeyNames.get(i)).toString();			
			Responsevalues.add(value);
		} else {
			//key should not be present in response if DB value is null
			scenario.write(ResponseKeyNames.get(i));
			String reskeypresence = keyPresence(Arr,index,ResponseKeyNames.get(i));
			Assert.assertEquals("false", reskeypresence);
		}
		}
		System.out.println(Responsevalues);
		} catch (JSONException e) {
			logger.info("Response values with not null values are not retrieved"+e.getMessage());
    		Assert.fail("Response values with not null values are not retrieved");
		}
		
		return Responsevalues;
	}
	
public List<String> responseValuesListForPrinters(JSONArray arr,int index,List<String> responseKeyNames,List<String> dbValues) throws InterruptedException, ParseException{
	List<String> responseValues= new ArrayList<String>();
		try {	
			ArrayList<String> conversionParameters=new ArrayList<String>(Arrays.asList("language","protocol","state","queueStatus"));
			String responseUniqueKey=null;
			logger.info("dbValues"+dbValues);
			logger.info("Response key names"+responseKeyNames);
			for (int i=0;i<dbValues.size();i++){
				System.out.println("DB values now"+dbValues.get(i));
				if(dbValues.get(i) != null){
					responseUniqueKey= responseKeyNames.get(i);
					String value = arr.getJSONObject(index).get(responseUniqueKey).toString();
			 if( conversionParameters.contains(responseUniqueKey))
	 		    {
	 		logger.info("response key in validation method"+responseUniqueKey);
	 		  value= responseValueConversionForPrinters(responseUniqueKey, value);
	 		 logger.info("values in response"+value);
	 		    }
			responseValues.add(value);
		}
		}
		logger.info("Response values with not null values are retrieved"+responseValues);
		} catch (JSONException e) {
			logger.info("Response values with not null values are not retrieved"+e.getMessage());
    		Assert.fail("Response values with not null values are not retrieved");
		}
		
		return responseValues;
	}
	
	
	
	
	
	
	/**
	 * @return 
	 * 
	 */
	public  String CreatingJSONValue(String KeyNames, String KeyValues){		
		String[] RuleKeyNames = KeyNames.split("~");
		String[] RuleKeyValues = KeyValues.split("~");
		String subvalue = null ;
		Gson gson = new Gson();
		Map<String,String> myLinkedHashMap = new LinkedHashMap<String, String>();	
		try{
		for (int i=0;i<RuleKeyNames.length; i++){				
		        myLinkedHashMap.put(RuleKeyNames[i], RuleKeyValues[i]);		       
		}		    
		    String json = gson.toJson(myLinkedHashMap, LinkedHashMap.class);
		    JSONArray ja = new JSONArray();		  
		     ja.put(json);		        	    	    
	         subvalue = ja.toString().substring(2, ja.toString().length()-2);	        
	        // String Finalvalue = "\"" +  subvalue  +"\"";       
	        System.out.println("Final Value is" + subvalue);
		}catch(Exception e)
    	{
    		logger.info("JSON is not created"+e.getMessage());
    		Assert.fail("JSON creation is failed");
    	}
        
	        return subvalue;
	}
	
	
	
	
	
	/**
	 * Job request creation- MultiUpload
	 * @param Path
	 * @param filename
	 * @param devicename
	 * @param Releaseflag
	 * @return
	 * @throws IOException
	 */
	
	
	public  Response printjobrequest(String path,String filename,String jobname,String devicename,String backendname,String reciever,String releaseflag) throws IOException{
		
		String filepath =null;
		String[] filenames = null ;
		RequestSpecBuilder builder = new RequestSpecBuilder();
		
		try{
		
		if (filename.contains("~")){
			 filenames = filename.split("~");
			 for (int i=0;i<filenames.length;i++){
					filepath=System.getProperty("user.dir")+ "\\src\\test\\resources\\Documents\\GeneralFiles\\expfilename".replace("expfilename", filenames[i]);
					byte[] bytes= getByte(filepath); 
					builder.addMultiPart("uploadFile", "File"+i, bytes);
					
				}
		 } else if (filename.contains("   ")){
			 System.out.println("FileName" +filename + "condition passed" );
			 builder.addMultiPart("","");
			 
		 } else {
			filepath=System.getProperty("user.dir")+ "\\src\\test\\resources\\Documents\\GeneralFiles\\expfilename".replace("expfilename", filename);
			System.out.println("no file" + filepath);
			byte[] bytes= getByte(filepath); 
			System.out.println("bytes" + bytes.toString());
			builder.addMultiPart("uploadFile", "File", bytes);
		}		
		
		RequestSpecification requestSpec = builder.build(); 
		String[] valueparam = {jobname,devicename,backendname,reciever,releaseflag,""}; 
		String requestbody = new RequestBodyFormation(new BaseUtil()).jobcreationrequest(valueparam);      
         response = given().header("authorization",authtoken).spec(requestSpec)
        		 .formParam("body", requestbody).when().post(path);
		}catch(Exception e)
    	{
    		logger.info("Print Job request is not created"+e.getMessage());
    		Assert.fail("Response is not generated");
    	}
		return response;		
		
	}	
	
//	public  Response printjobrequestForMultipleJobs(String keyNameForBodyParam,String keyNameForDocsParam,String acceptHeader,String path,String fileName,ArrayList<Map<String,String>> paramMaps) throws IOException{
//
//		System.out.println("accept header in printjob request"+acceptHeader+"fileName"+fileName+"keyNameForDocsParam"+keyNameForDocsParam);
//		String filePath =null;
//		String[] fileNames = null ;
//		RequestSpecBuilder builder = new RequestSpecBuilder();
//		System.out.println("after request spec");
//		try{
//
//			if (fileName.contains("~")){
//				System.out.println("fileName ~!");
//				fileNames = fileName.split("~");
//				pageCount.clear();
//				for (int i=0;i<fileNames.length;i++){
//					filePath=System.getProperty("user.dir")+ "\\src\\test\\resources\\Documents\\GeneralFiles\\expfilename".replace("expfilename", fileNames[i]);
//					pageCount.add ( GenericWrappers.getNoOfPagesInPDFDocument(filePath));
//					byte[] bytes= getByte(filePath);
//					System.out.println("page count of pdf"+pageCount+fileNames[i]);
//					builder.addMultiPart(keyNameForDocsParam, fileNames[i], bytes);
//				}
//			} else if (fileName.contains("null")){
//				System.out.println("fileName xcxc");
//				System.out.println("FileName" +fileName + "condition passed" );
//				builder.addMultiPart("","");
//
//			} else {
//				System.out.println("In else part");
//				pageCount.clear();
//				filePath=System.getProperty("user.dir")+ "\\src\\test\\resources\\Documents\\GeneralFiles\\expfilename".replace("expfilename", fileName);
//				System.out.println("no file" + filePath);
//				byte[] bytes= getByte(filePath);
//				System.out.println("contains"+fileName.contains(".pdf"));
//				System.out.println("ends"+fileName.endsWith(".pdf")+fileName);
//				if(fileName.contains(".pdf")) {
//					pageCount.add(GenericWrappers.getNoOfPagesInPDFDocument(filePath));
//					System.out.println("page count of pdf"+pageCount);
//				}
//				System.out.println("bytes in else part" + bytes.toString());
//
//				builder.addMultiPart("files", fileName, bytes);
//			}
//			System.out.println("accept header"+acceptHeader+"keyNameForDocsParam"+keyNameForDocsParam+"body"+keyNameForBodyParam);
//			RequestSpecification requestSpec = builder.build();
//			String requestbody = new RequestBodyFormation(new BaseUtil()).getJobCreationRequestJSONArray(paramMaps);
//			response = given().header("authorization",authtoken).header("Accept",acceptHeader).spec(requestSpec)
//					.formParam(keyNameForBodyParam, requestbody)
//					.when().post(path);
//			System.out.println("response after body creation"+response.prettyPrint());;
//		}catch(Exception e)
//		{
//			logger.info("Print Job request is not created"+e.getMessage());
//			Assert.fail("Response is not generated");
//		}
//		return response;
//	}

	private static byte[] getByte(String path) {
    byte[] getBytes = {};
    try {
        File file = new File(path);
        getBytes = new byte[(int) file.length()];
        InputStream is = new FileInputStream(file);
        getBytes = IOUtils.toByteArray(is);     
        is.close();
    } catch (FileNotFoundException e) {
        e.printStackTrace();
    } catch (IOException e) {
        e.printStackTrace();
    }
    return getBytes;
}
	

	
	public void DbresponseValidationWithResponseparamAndKeyPrescence(JSONArray jsonArr,String responseKeyName,String queryConstantName,String QColumnName,String QColumnValue,String retrievalColumnName)
		{
			String FinalQuery=null;
			
			try
			{
				for(int i=0;i<jsonArr.length();i++)
 	 			{
 	 				logger.info("loop count"+i);
 		 			logger.info("ki mey prescence"+responseKeyName+keyPresence(jsonArr, i,responseKeyName));
 		 			if(keyPresence(jsonArr,i,responseKeyName).equalsIgnoreCase("true"))
 		 			{
 		 		    String responseValue =responseValue(jsonArr,i,responseKeyName);	
 		 		    logger.info("Response Value is ****" +responseValue+"i"+i);
		 		    String responsevalue = responseValue(jsonArr, i,responseKeyName);	
		 		    logger.info("Response Value is" +responsevalue);	 		   
		 		    String QueryConditionColumnvalue =responseValue(jsonArr, i, QColumnValue);	 		
		 		    String Query =DatabaseConnectivity.gettingQuery(queryConstantName);		    	  
		    	    FinalQuery = Query.replace("{columnvalue}", QueryConditionColumnvalue).replace("{columnname}", QColumnName);	    	   	    	    
		    	    logger.info("final query is" + FinalQuery);	
		    	    scenario.write("final query is" + FinalQuery);
		 		    String DBValue = DatabaseConnectivity.retrievingStringvalueFromDB(FinalQuery, retrievalColumnName);	
		 		    System.out.println("value from db"+DBValue);
		 		    scenario.write("Response Value"+ responsevalue.trim()+"  " + "Value in DB"+DBValue);
		 		    Assert.assertEquals(responsevalue.trim(), DBValue);
		 			 logger.info("value is matched with db");
		 		 }}}
		 		   catch(Exception e) {			
		 			   Assert.fail("Value is not matched with DB");
		 			   logger.info("Value is not matched with DB"+e.getMessage());
		 		   }
}
	public void responseKeyVerification(JSONArray jsonArr,String keyName,String prescence)
	{
		try
		{
	for(int i=0;i<jsonArr.length();i++)
	{
		if(!(keyPresence(jsonArr,i,keyName).equalsIgnoreCase(prescence)))
			
		if(prescence.equalsIgnoreCase("false")){
			logger.info(keyName+" - param is displayed in the response");
			Assert.fail(keyName+" - param is displayed in the response");
				}
		else{
			logger.info(keyName+" - param is not displayed in the response");
			Assert.fail(keyName+" - param is not displayed in the response");}
				}
		}
		catch(Exception e)
		{logger.info("There is an issue in checking the key name "+keyName+e.getMessage());
		Assert.fail("There is an issue in checking the key name "+keyName);
		}
        }
	
	public void compareParamValueWithResultListCount(String keyName,JSONArray jsonArr,String query)
	{
		int count=0;
		try
		{
		  for (int i = 0; i < jsonArr.length(); i++) 
	  	 		 {
				responseKeyVerification(jsonArr,keyName,"true");
				count=jsonArr.getJSONObject(i).getInt(keyName);
				if(count!=0)
				{break;}
 	 		 }
		  System.out.println("query in compare param"+query);
			int dbResultSetCount = DatabaseConnectivity.queryConditionReturnCount(query);
			System.out.println("count"+count+"values"+dbResultSetCount);
	 	   if(count!= dbResultSetCount)
	 			   {
	 		   logger.info("Value displayed in the keyname - "+keyName+" is wrong");
	 		  Assert.fail("Value displayed in the keyname - "+keyName+" is wrong");
	 		   
	 			   }
 	 		 }
		catch(Exception e)
		{
			  logger.info("There is an issue in validating the value of keyName - "+keyName);
	 		  Assert.fail("There is an issue in validating the value of keyName - "+keyName);
			
		}
	}
	
 }
                
                
                
                
                
               
                
                
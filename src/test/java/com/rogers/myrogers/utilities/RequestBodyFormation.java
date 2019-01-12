package com.rogers.myrogers.utilities;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.collections.map.MultiValueMap;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;


import com.fasterxml.jackson.databind.ObjectMapper;
import com.google.gson.Gson;

import cucumber.api.Scenario;

public class RequestBodyFormation {
	
	 BaseUtil baseUtil;
    public Scenario  scenario;
    public static Logger logger = Logger.getLogger(RequestBodyFormation.class);
   public  Map<String,String> obj=new HashMap<String,String>();
	
	public  List<String> requestdatalist=new ArrayList<String>();
	
	
	
	
	 public RequestBodyFormation(BaseUtil baseUtil ){    	 
	   	 this.baseUtil	 = baseUtil;
	     this.scenario=baseUtil.getScenario();   
	     PropertyConfigurator.configure("log4j.properties");
	     
	     }
	 
	/*************Solaris**************************/ 
	 
	 public String UserRequest(String[] value){		 
		 String jsonText = null;
		 try{
		 obj.put("userName",value[0]);
		 obj.put("password", value[1]);		 
	     jsonText = JSONValue.toJSONString(obj);  
	     System.out.print(jsonText);
		 } catch(Exception e){
			 logger.info("There is an issue in request formation"+e.getMessage());
		 }
		return jsonText;
		 
	 }
	 
/*************************DASHBOARD****************************************/
	 
	 //Create & Update Print Request
	 
	 public String PrintRequest(String[] value){		 
		 String jsonText = null;
		 try{
		 obj.put("address",value[0]);
		 obj.put("color", value[1]);
		 obj.put("description",value[2]);		 
		 obj.put("duplex",value[3]);
		 obj.put("language",value[4]);	
		 obj.put("name",value[5]);	
		 obj.put("port",value[6]);	
		 obj.put("protocol",value[7]);	
	     jsonText = JSONValue.toJSONString(obj);  
	     System.out.print(jsonText);
		 } catch(Exception e){
			 logger.info("There is an issue in request formation"+e.getMessage());
		 }
		return jsonText;
		 
	 }

	public String SubnetRequest(String[] value){
		String jsonText = null;
		try{
			obj.put("description",value[0]);
			obj.put("name", value[1]);
			obj.put("pattern",value[2]);
			jsonText = JSONValue.toJSONString(obj);
		} catch(Exception e){
			logger.info("There is an issue in request formation"+e.getMessage());
		}
		return jsonText;

	}
	
	public JSONObject jobcreationrequestJson(Map<String,String> jobObj){

		JSONObject  obj=new JSONObject ();
		for (Map.Entry<String, String> entry : jobObj.entrySet()) {
			System.out.println("entries"+entry.getKey() + " = " + entry.getValue());
			obj.put(entry.getKey(),entry.getValue());
		}
		return obj;

	}


	public String getJobCreationRequestJSONArray(ArrayList<Map> jobObjs){
		JSONArray arrayOfString = new JSONArray();
		//RequestBodyFormation form = new RequestBodyFormation(new BaseUtil());
		for(Map<String,String> jobObj:jobObjs) {
			System.out.println("map in getJobCreation"+jobObj);
			arrayOfString.add(jobcreationrequestJson(jobObj));
		}
		System.out.println("job request body"+arrayOfString.toJSONString());
		return arrayOfString.toJSONString();
	}

/*************************OMSERVICE****************************************/	 
	 
	 /**
	  * Moving/CopyJob bodyparam
	  */
	 
	 public String jobCopyMoveRequest(String[] value){		 
		 Map<String,String> obj=new HashMap<String,String>();
		 String jsonText = null;
		 try{
		 obj.put("devicename",value[0]);
		 obj.put("backendname", value[1]);
		 obj.put("rulename",value[2]);
		 //obj.put("attributes","{"+value[3]+"}" );
		 obj.put("attributes",value[3]);
		 obj.put("copy",value[4]);		     
	     jsonText = JSONValue.toJSONString(obj);  
	     System.out.print(jsonText);
		 } catch(Exception e){
			 logger.info("There is an issue in request formation"+e.getMessage());
		 }
		return jsonText;
		 
	 }
	 
public String mappingDevicetoRuleAttribute(String[] value){
	Map<String,String> obj=new HashMap<String,String>();
	 String jsonText = null;	 
	 try{
	 obj.put("rulename",value[0]);
	 obj.put("value", value[1]);	 	     
    jsonText = JSONValue.toJSONString(obj);  
    System.out.print(jsonText);
	 } catch(Exception e){
		 logger.info("There is an issue in request formation"+e.getMessage());
	 }
	return jsonText;	
}
	 
	 
 public String ruleAttributes(String KeyNames,String KeyValues) {		
		 String[] RuleKeyNames = KeyNames.split("~");
		 System.out.println("KeyName lenght" + RuleKeyNames.length);
		 String[] RuleKeyValues = KeyValues.split("~");	
		 String actualattribute =null;
		 try{
		 LinkedHashMap<String,String> obj=new LinkedHashMap<String,String>();		 
		 for (int i=0;i<RuleKeyNames.length;i++){
			 obj.put(RuleKeyNames[i],RuleKeyValues[i]);  			
		 } 		
		// convert from Java Object to JSON string
		 String jsonText = JSONValue.toJSONString(obj);
		 actualattribute=jsonText.replace("\\\"","\"");
		 System.out.println("Attribute Value"+actualattribute);
		 } catch (Exception e){
			 logger.info("There is an issue in forming rule attribbute value"+e.getMessage());
		 }
		 return actualattribute;		 
		 
	 }
 
 public String jobcreationrequest(String[] value){		
	 
	 Map<String,String> obj=new HashMap<String,String>();	
	 obj.put("jobName",value[0]);
	 obj.put("deviceName", value[1]);
	 obj.put("backendName",value[2]);
	 obj.put("receiver",value[3] );
	 obj.put("release",value[4]);
	 obj.put("filter",value[5]);
     String jsonText = JSONValue.toJSONString(obj);  
     System.out.print(jsonText);;	 
	return jsonText;
	 
 }
	
 public String ruleCreateUpdate(String[] value){
		Map<String,String> obj=new HashMap<String,String>();
		 String jsonText = null;	 
		 try{
		 obj.put("name",value[0]);
		 obj.put("value", value[1]);	 	     
	    jsonText = JSONValue.toJSONString(obj);  
	    System.out.print(jsonText);
		 } catch(Exception e){
			 logger.info("There is an issue in request formation"+e.getMessage());
		 }
		return jsonText;	
	}
 
 //Update Userprofile
public String profileRequest(String[] value){		
	 
	 Map<String,String> obj=new HashMap<String,String>();	
	 obj.put("mail",value[0]);
	 obj.put("phone", value[1]);
	 obj.put("defaultRule",value[2]);
	 obj.put("defaultAttributes",value[3] );
	 if(!value[4].isEmpty()){
	 obj.put("roles",value[4]);
	 }
     String jsonText = JSONValue.toJSONString(obj);  
     System.out.print(jsonText);;	 
	return jsonText;
	 
 }
 
 
 
 //Adding Backend
 
 public String addingBackend(String[] value){
	 JSONObject obj1 = new JSONObject();
	 System.out.println("data" + value[1]);
		 String jsonText = null;	 
		 try{			
		 obj1.put("name",value[0]);
		 obj1.put("endpoint", value[1]); 	   
		 } catch(Exception e){
			 logger.info("There is an issue in request formation"+e.getMessage());
		 }
		return obj1.toString();	
	}
 
 
 
 
 
 }

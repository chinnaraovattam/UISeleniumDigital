package com.rogers.myrogers.utilities;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.apache.log4j.Logger;
import org.apache.log4j.PropertyConfigurator;
import org.junit.Assert;

import com.rogers.myrogers.stepdefinitions.Hooks;
import com.rogers.myrogers.wrappers.GenericWrappers;

public class DatabaseConnectivity {
	 private static Connection connection;
	   private static Statement statement;
	   private static ResultSet rs;	
	   private static PreparedStatement prepStatement;
	   
		public static Logger logger = Logger.getLogger(DatabaseConnectivity.class);
		 public static List<String> devices_Backends=new ArrayList<String>();
		 static List<String> statusList=new ArrayList<String>();
		
	public DatabaseConnectivity()
	{
	PropertyConfigurator.configure("log4j.properties");
	connection = null;
	}
	
	
	
	public static void openDBConnection(String module){
		try {
			Class.forName("org.postgresql.Driver");
			LoadConfig.loadconfig();			
			String DBConnectionurl= "jdbc:postgresql:"+LoadConfig.getDBUrl(module);
			System.out.println("DB connection url" + DBConnectionurl);
			String username=LoadConfig.getDBUserName(module);
			String password=LoadConfig.getDBpassword(module);
			connection = DriverManager.getConnection(DBConnectionurl, username,password);
			System.out.println("Connection Estabilished");
		} catch (ClassNotFoundException | SQLException e) {
			logger.info("Not able to load the driver class - "+e.getMessage());
			Assert.fail("Not able to load the driver class");			
		}	
		
	}

	public static void openODBCConnection(String module){
		try {
			Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
			LoadConfig.loadconfig();
			String DBConnectionurl= "jdbc:ucanaccess={Cypress ODBC Driver Win64}";
			System.out.println("DB connection url" + DBConnectionurl);
			String username="qa13/cypadmin";
			String password="Asgis#1";
			connection = DriverManager.getConnection(DBConnectionurl, username,password);
			System.out.println("Connection Estabilished");
		} catch (ClassNotFoundException | SQLException e) {
			logger.info("Not able to load the driver class - "+e.getMessage());
			Assert.fail("Not able to load the driver class");
		}

	}

	public static  ResultSet setUp(String query)
		{
		 try {
			System.out.println(" Connection establised status in set up"+connection.isClosed());
			statement = connection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, 
				    ResultSet.CONCUR_READ_ONLY);
			System.out.println("query"+query);
			rs = statement.executeQuery(query);	
			
		  } catch (SQLException e) {
			logger.info("Connection Failed! Check output console"+e.getMessage());
			Assert.fail("Not able to fetch results from DB");
			
		  }
		  System.out.println("before rs  in result seet mentod"+rs.toString());
		return rs;   
		
	}

	
	public static void queryConditionForDeletion(String query)
	{	//here count cannot be fetched
	 try {
		System.out.println(" Connection establised status in set up"+connection.isClosed());
		prepStatement = connection.prepareStatement(query);
		prepStatement.executeUpdate();;
		System.out.println("query"+query);

		
	  } 
	catch (Exception e) {
		logger.info("Not able to delete records from DB"+e.getMessage());
		Assert.fail("Not able to delete records from DB");
		
	  }

 
	
}
	
	/****New Method to retrieve  column Values**********/
	
	public static List<String> fetchColumnValuesList(String query,List<String> ColumnNames) throws SQLException, ParseException {
	  	 String dataValue=null;
	  	 List<String> values = new ArrayList<String>();	  	
	  	System.out.println("final query name"+query);  	
			try{  
				System.out.println("before rs");
				rs = setUp(query);
				System.out.println("set up is done"+ColumnNames);	
				ResultSetMetaData rsmd = rs.getMetaData();
				 while (rs.next())  {
		   	    	for (int i = 0;i < ColumnNames.size(); i++){ 
		   	    	 int number=rs.findColumn(ColumnNames.get(i));
		   	    	 String typeName= rsmd.getColumnTypeName(number);
		   	    	 System.out.println("column names"+ColumnNames.get(i)+"types"+typeName);
		   	    	 String st=rs.getString(ColumnNames.get(i));
		   	    	System.out.println("string value in fetch column list"+rs.getString(ColumnNames.get(i))+"status"+ColumnNames.get(i)+"st"+st);
		   	    	
		   	    	 if((typeName.equalsIgnoreCase("bool"))&&(st!=null)){
		   	    		 System.out.println("inside bool");
		   	    		boolean value =  rs.getBoolean(ColumnNames.get(i));
		   	    System.out.println("Boolean"+value);
		   	    		dataValue = String.valueOf(value);		   	    		
		   	    	 }
		   	    	 else if((typeName.equalsIgnoreCase("timestamp"))&&(st!=null)){
		   	    		 System.out.println("inside timestamp");
		   	    		dataValue =  rs.getString(ColumnNames.get(i));
		   	    		dataValue= GenericWrappers.dateConversion(dataValue);
		   	    	 System.out.println("inside timestamp datea"+dataValue);
		   	    	 }
		   	    	 else{
		   	    		 System.out.println("inside else in boolean topic");
		   	    	 	dataValue=rs.getString(ColumnNames.get(i));   	    	
		   	    	 }
	   	    			values.add(dataValue);		   	    	
	   	    	     }		   	    	
		              } 		   	  
			System.out.println("dbColumns in fetch"+ColumnNames);
			System.out.println("values in fetch"+values);
			logger.info("Values are retrieved from DB"+values);
		  	   }catch(SQLException e){
			logger.info("Values are not retrieved from DB"+e.getMessage());
			Assert.fail("Values are not retrieved from DB");
		  	    }
			  	  return values;
		          }	
	
	
	
	public static  void setUpForUpdate(String query)
	{
	 try {
		 System.out.println("inside update query");
		statement = connection.createStatement();
		int updatedCount= statement.executeUpdate(query);
		System.out.println("query for update"+query+updatedCount);
	  }
	 catch (SQLException e) {
		 e.printStackTrace();
		logger.info("Connection Failed! Check output console"+e.getMessage());
		Assert.fail("Not able to fetch results from DB");
		
	  }
	}
	
	public static List<String> retrievingListofStringValuesfromDB(String query,String columnName)
	{
	    List<String> valuesList=new ArrayList<String>();
    
	  try {
	   valuesList =queryConditionReturnSpecificList(query,columnName);
	   logger.info("Values retrieved from the DB" + valuesList);
	    } catch (SQLException e) {
	    	 logger.info("message displayed is" + e.getMessage());    	        
	    }           
	    return valuesList;       
	} 
	
	 
		public static List<String> queryConditionReturnSpecificList(String query,List<String> columnNames) throws SQLException{
		  	 
			try{  
				rs = setUp(query);
				devices_Backends.clear();
		   	     while (rs.next()) 
		               {  
		                devices_Backends.add(rs.getString(columnNames.get(0))+"|"+rs.getString(columnNames.get(1))); 
		               }
		                
		             }
		  	   catch(SQLException e){
		  		 logger.info("Not able to get column values from DB"+e.getMessage());
					Assert.fail("Not able to get column values from DB");
		  	    	 
		  	    }
			
		  	     	  return devices_Backends;
		         
		      } 
		public static Integer queryConditionReturnCount(String query) throws SQLException{
		  	int count=0; 
			try{  
				rs = setUp(query);
				
				rs.last();
			   count = rs.getRow();
			    rs.beforeFirst();   
		              
				logger.info("Able to get count from DB - "+count);
		                
		             }
		  	   catch(SQLException e){
		  		 logger.info("Not able to get count from DB"+e.getMessage());
					Assert.fail("Not able to get count from DB");
		  	    	 
		  	    }
			
		  	     	  return count;
		         
		      } 
		
		public static String selectQueryForMultipleBooleanCols(String query,String multiColumns) throws SQLException{
			String partialQuery=query;
			try{  
				System.out.println("Multiple columns first"+partialQuery); 
 	 	 		 	String[] columnNames=multiColumns.split(",");
 	 	 		 	int j=0;
 	 	 		
 	 	 			for(String column:columnNames)
 	 	 			{
 	 	 			 System.out.println("filter comma column"+"'"+column);
 	 	 				if(column.contains("!"))
 	 	 				{
 	 	 					column=column+" = false ";
 	 	 					column=column.replace("!", "");
 	 	 					System.out.println("sub if"+column);
 	 	 							}
 	 	 				else
 	 	 				{
 	 	 					System.out.println("entering sub else"+column);
 	 	 					column=column+" = true ";
 	 	 					System.out.println("sub else"+column);
 	 	 				}
 	 	 				partialQuery=partialQuery+column+"or " ;
	 	 			System.out.println("Multiple columns"+partialQuery); 
 	 	 			
 	 	 			} 
 	 	 			
 	 	 			logger.info("Multiple columns are clubbed in sql query"+partialQuery);
 	 	 				}
			catch(Exception e)
			{
				logger.info("Multiple columns are not clubbed in sql query"+e.getMessage());
			Assert.fail("Multiple columns are not clubbed in sql query");}
			return partialQuery;
			}
	 
	 public static Integer queryConditionReturnSpecificIntValueFromColumn(String query,String columnName) throws SQLException{
	  	 int dataValue=0;
	  	 System.out.println("column name"+columnName);
			try{  
				System.out.println("before rs");
				rs = setUp(query);
				System.out.println("set up is done");
		   	     while (rs.next()) 
		              {    
		   	    	     dataValue=rs.getInt(columnName); 
		                 System.out.println("dataValue"+dataValue);
		             }
		   	     logger.info("Able to get particular value -"+dataValue+"from column"+columnName+" from DB");
		  	   }catch(SQLException e){
		  		 logger.info("Not able to get particular value from column"+columnName+" from DB"+e.getMessage());
					Assert.fail("Not able to get particular value from column"+columnName+" from DB");
		  	    	 
		  	    }		  	  	  	 
		   	  return dataValue;
		        }
	 	 
	 public static String queryConditionReturnSpecificStringValueFromColumn(String query,String columnName) throws SQLException{
	  	 String dataValue=null;
	  	System.out.println("final query name"+query);
	  	 System.out.println("column name"+columnName);
			try{  
				System.out.println("before rs");
				rs = setUp(query);
				System.out.println("set up is done");
				ResultSetMetaData rsmd = rs.getMetaData();
		   	     while (rs.next()) 
		              {
		   	    	 int number=rs.findColumn(columnName);
		   	    	 String typename= rsmd.getColumnTypeName(number);
		   	    	 if (typename.equalsIgnoreCase("bool")){
		   	    		boolean value =  rs.getBoolean(columnName);
		   	    		dataValue = String.valueOf(value);		   	    		
		   	    	 }else{
		   	    	 	dataValue=rs.getString(columnName);   	    	
		   	    	 }
		              }               
				  logger.info("Able to get particular value -"+dataValue+"from column"+columnName+" from DB");
		  	   }catch(SQLException e){
		  		 logger.info("Not able to get particular value from column"+columnName+" from DB"+e.getMessage());
					Assert.fail("Not able to get particular value from column"+columnName+" from DB");
		  	    	 
		  	    }
			  	  return dataValue;
		          }
	 
	public static void queryConditionUpdateIntegerValueInColumn(String query,String columnName) throws SQLException{
	  	
	  	 System.out.println("column name"+columnName);
			System.out.println("before rs");
		    setUpForUpdate(query);
			System.out.println("set up is done");
			logger.info("Status update is done");
				      }
				      
		public static String gettingQuery(String QueryName)
		{    	 
    	 String expectedQuery = DBQueries.valueOf(QueryName).getconstants();
    	 logger.info("Query retrieved from the enum is" + expectedQuery);
    	 return expectedQuery;
    	     }
		
		
			 public static List<String> queryConditionReturnSpecificList(String query,String columnName) throws SQLException{
			  	 
				try{  
					rs = setUp(query);
					statusList.clear();
			   	     while (rs.next()) 
			               {  
			                
			   	    	
			                  if (rs.getString(columnName).startsWith("{")){
			                	  //String value = rs.getString(columnName).replaceAll("\"","").replaceAll(" ","");
			                	  String value = rs.getString(columnName).replaceAll(" \"","");
			                	  value= value.replaceAll("\"","");
			                	  String[] arry = value.substring(1,value.length()-1).split(",");
			                	  statusList.add(GenericWrappers.listSortingConvertingtoString(arry));
			                	  
			                  }else {
			                	  statusList.add(rs.getString(columnName)); 
			                  }
			                
			             }
			  	   }catch(SQLException e){
			  		 logger.info("Not able to get column values from DB"+e.getMessage());
						Assert.fail("Not able to get column values from DB");
			  	    	 
			  	    }
				
			  	     	  return statusList;
			         
			      } 

	 
		public static List<String> retrievingListofStringValuesfromDB(String query,List<String> columnNames)
		{
    	    
			List<String> valuesList=new ArrayList<String>();
    	  
    	   try 
    	   {
    	   valuesList = DatabaseConnectivity.queryConditionReturnSpecificList(query,columnNames);
    	   logger.info("Values retrieved from the DB" + valuesList);
    	    }
    	   
    	   catch (SQLException e) {
    	    	 logger.info("message displayed is" + e.getMessage());    	        
    	    }           
    	    return valuesList;       
    	}

    	 public static String retrievingStringvalueFromDB(String query,String columnName){
    		String value = null;    		
    	    try {
    	    	value = DatabaseConnectivity.queryConditionReturnSpecificStringValueFromColumn(query,columnName);
    			
    			logger.info("Value retrieved from the DB for specified condition is" + value);
    		} catch (SQLException e) {			
    			 logger.info("message displayed is" + e.getMessage());  
    		}	
    	    System.out.println("retrieving string value from db"+value);
    		return value;		
    	}
    	 
    	 
    	 public static int retrievingIntegervaluefromDB(String query,String columnName){
    		int num = 0;
    		
    	    try {
    	    	num = DatabaseConnectivity.queryConditionReturnSpecificIntValueFromColumn(query,columnName);
    	    	logger.info("Value retrieved from the DB for specified condition is" + num);
    		} catch (SQLException e) {			
    			logger.info("message displayed is" + e.getMessage());  
    		}
    		return num;		

    	}
    	 
    	 /**
    	  * WhereConditionCreation
    	  */
    	 
    	 
    	 public static String deviceAttributeConditionClause(String names, String values,String ConditionalColumn){
    	   String[] keynames = names.split("~");
  		   String[] keyvalues = values.split("~");
  		   String queryconditionvalue ="";  		  
  		   for (int i=0;i<keynames.length;i++){			   
  			  String queryconditionvalueform = ConditionalColumn + "->" + "'" + keynames[i] + "'" + "->> 0=" + "'"+keyvalues[i]+"'";
  			  System.out.println("forming" + queryconditionvalue);
  			  queryconditionvalue=queryconditionvalue.trim() + " and " + queryconditionvalueform;		   
  		 }
  		   
  		   return queryconditionvalue;
    		 
    	 }
    	 
    	 
    	 public static String deviceAttributeConditionClausewithRule(String names, String values,String ConditionalColumn,String rulename){
      	   String[] keynames = names.split("~");
    		   String[] keyvalues = values.split("~");
    		   String queryconditionvalue ="";  		  
    		   for (int i=0;i<keynames.length;i++){			   
    			  String queryconditionvalueform = ConditionalColumn + "->" + "'" + keynames[i] + "'" + "->> 0=" + "'"+keyvalues[i]+"'";
    			  System.out.println("forming" + queryconditionvalue);
    			  queryconditionvalue=queryconditionvalue.trim() + " and " + queryconditionvalueform;		   
    		 }    		   
    		   String rulequery = gettingQuery("definition").replace("{columnvalue}", rulename).replace("{columnname}", "name");
    		   System.out.println("rule query" + rulequery);
    		   String id = retrievingStringvalueFromDB(rulequery,"id");
    		   queryconditionvalue = queryconditionvalue.substring(4) +"and definitionid="+id;
    		   return queryconditionvalue;
      		 
      	 }
	 
    	 public  static void updatingIntegerValueInDB(String query,String columnName){
			    try {
				 DatabaseConnectivity.queryConditionUpdateIntegerValueInColumn(query,columnName);
				} catch (SQLException e) {			
					e.printStackTrace();
				}		
					
			}
		 
     public static void closeDBConnection() {
    	 try
    	 {
  	    connection.close();
  	    logger.info("Connection Closed");
     }
    	 catch(Exception e)
    	 {
    		 logger.info("Not able to close connection"+e.getMessage());
 			 Assert.fail("Not able to close DB connection");
    		 
    	 }
    	 }
	}

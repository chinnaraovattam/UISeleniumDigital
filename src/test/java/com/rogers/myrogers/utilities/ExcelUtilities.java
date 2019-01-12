package com.rogers.myrogers.utilities;


import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;


import com.codoid.products.exception.FilloException;
import com.codoid.products.fillo.Connection;
import com.codoid.products.fillo.Fillo;
import com.codoid.products.fillo.Recordset;

public class ExcelUtilities {
	
	private static Connection connection;	
	   private static Recordset rs;
	
	   
	   public static void getConnection(String FileName) {
		   try {
		   Fillo fillo = new Fillo();
			String testDataPath=System.getProperty("user.dir")
					+ "\\src\\test\\resources\\TestData\\"+FileName+".xlsx";
			//System.out.println(testDataPath);			
			connection=fillo.getConnection(testDataPath);
			} catch (FilloException e) {				
				e.printStackTrace();
			}
	   
	   }
	   
	   public static String gettingQuery(String QueryName){    	 
   	    String expectedQuery = ExcelQueries.valueOf(QueryName).getconstants();   	
   	    return expectedQuery;
   	     }
	   
	   
	   public static Recordset retrievingData(String Query) throws FilloException{			
			rs=connection.executeQuery(Query);
			return rs;
		}	
		
	   
		public static String retrievingColumnValue(String Query,String ColumnName){
			String Value = null;
			try{
				rs=connection.executeQuery(Query);
				while(rs.next()){
				 Value = rs.getField(ColumnName);
				 System.out.println(Value);
				}
			} catch (FilloException e) {				
				e.printStackTrace();
			}
			
			return Value;
			
		}	
		
		
		public static List<String> retrievingValues(String Query,String ColumnName){
			List<String> Values = new ArrayList<String>();
			try{
				rs=connection.executeQuery(Query);
				while(rs.next()){
				String Value = rs.getField(ColumnName);				
				if (ColumnName.equalsIgnoreCase("SimulatorIP")){
						if (!Values.contains(Value)) {
							Values.add(Value);
						}
					}
				else{Values.add(Value);}
				}
			} catch (FilloException e) {
				
				e.printStackTrace();
			}			
			return Values;
			
		}	
	
	public static int testCasesCount(String query) throws FilloException{
		
		rs = retrievingData(query);
		int TCount = 0;
		int i=1;
		String Value = null;
		String Value1 = "TC0";
		int rows = rs.getCount();
		System.out.println("no of used rows" + rows);
		while(rs.next() && i<rs.getCount()){
			Value = rs.getField("TCID");			
			if(!Value1.equalsIgnoreCase(Value)){
				System.out.println("value from record set"+Value);
				TCount = TCount+1;
			}
			Value1 = Value;
			i++;
	   }		
		
		return TCount;
	}
	
	
	
	
	
}
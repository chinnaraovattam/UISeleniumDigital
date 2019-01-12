package com.rogers.myrogers.utilities;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.io.File;
import java.io.FileInputStream;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.hssf.util.CellReference;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
public class DataInputReader {

		
	public static HashMap<String, HashMap<String, String>> ReadTestData(String fileName,String sheetName) throws IOException {
		HashMap<String, HashMap<String, String>> hashmap1 = new HashMap<String, HashMap<String, String>>();
		String credentials=null;
		String testDataPath=System.getProperty("user.dir")
				+ "\\src\\test\\resources\\TestData\\"+fileName+".xlsx";
		System.out.println("inside excelreader");
		DataFormatter format=new DataFormatter();
			FileInputStream file = new FileInputStream(testDataPath);
			//System.out.println(testDataPath);
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet(sheetName);
			Row HeaderRow = sheet.getRow(0);
			System.out.println("physical rows"+sheet.getPhysicalNumberOfRows());
			for (int i = 1; i<sheet.getPhysicalNumberOfRows(); i++) {
				Row currentRow = sheet.getRow(i);			
				HashMap<String, String> currentHash = new HashMap<String, String>();				
				for (int j = 1; j <currentRow.getPhysicalNumberOfCells(); j++) {
					Cell currentCell1 = currentRow.getCell(0);
					credentials = format.formatCellValue(currentCell1);
					//System.out.println(credentials);
					Cell currentCell = currentRow.getCell(j);
					currentHash.put(HeaderRow.getCell(j).getStringCellValue(),format.formatCellValue(currentCell));
					}
				hashmap1.put(credentials, currentHash);
				//System.out.println("hashMap"+hashmap1);
			}
			System.out.println("hashMap"+hashmap1);
			workbook.close();
			return hashmap1;
	}
	
	//Get the Column Header from the Excel
	
	public static  ArrayList<String> SameNameColumns(String fileName,String sheetName,String ColumnName) throws IOException {
		
		ArrayList<String> ColumnsWithSameName = new ArrayList<String>() ;
	
		String testDataPath=System.getProperty("user.dir")
				+ "\\src\\test\\resources\\TestData\\"+fileName+".xlsx";
		System.out.println("inside excelreader");		
			FileInputStream file = new FileInputStream(testDataPath);		
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet(sheetName);				
			int lastcell=sheet.getRow(0).getPhysicalNumberOfCells();
			for(int i=1;i<lastcell;i++){		         
		          Cell value = sheet.getRow(0).getCell(i);
		          if (value.toString().contains(ColumnName)){
		        	  ColumnsWithSameName.add(value.toString());
		  			}         
		         
			 } 	  		
			 file.close();
			return ColumnsWithSameName;
	
	}
	

	public static  HashMap<String, String> ReadDBCredentials(String fileName,String dbNameParam) throws IOException {
		HashMap<String, HashMap<String, String>> hashmap1 = new HashMap<String, HashMap<String, String>>();
		String dbName=null;
		String testDataPath=System.getProperty("user.dir")
				+ "\\src\\test\\resources\\TestData\\"+fileName;
		System.out.println("inside excelreader");
		DataFormatter format=new DataFormatter();
			FileInputStream file = new FileInputStream(testDataPath);
			System.out.println(testDataPath);
			XSSFWorkbook workbook = new XSSFWorkbook(file);
			XSSFSheet sheet = workbook.getSheet("Sheet1");
			Row HeaderRow = sheet.getRow(0);
			for (int i = 1; i <sheet.getPhysicalNumberOfRows(); i++) {
				Row currentRow = sheet.getRow(i);
				HashMap<String, String> currentHash = new HashMap<String, String>();
				for (int j = 1; j < currentRow.getPhysicalNumberOfCells(); j++) {
	
					Cell currentCell1 = currentRow.getCell(0);
					dbName = format.formatCellValue(currentCell1);
					System.out.println(dbName);
					Cell currentCell = currentRow.getCell(j);
					currentHash.put(HeaderRow.getCell(j).getStringCellValue(),format.formatCellValue(currentCell));
					}
				
				hashmap1.put(dbName, currentHash);
				System.out.println(hashmap1);
			}
			workbook.close();
			System.out.println("inside datareader"+hashmap1.get(dbNameParam));
			return hashmap1.get(dbNameParam);
	}
}



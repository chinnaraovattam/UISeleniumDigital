package com.rogers.myrogers.wrappers;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.joda.time.DateTime;

import com.rogers.myrogers.utilities.DB_Statuses_Enum;
import com.rogers.myrogers.utilities.DataInputReader;
import com.rogers.myrogers.utilities.DatabaseConnectivity;

public class DateFormat {
	static List<String> MaxTenjobids = new ArrayList<String>();
	public static void main(String[] args) throws IOException, ParseException {
	

		
		DatabaseConnectivity.openDBConnection("DashBoard");
    	//MaxTenjobids.clear();
    	String query = "select * from jobs order by id desc limit 10";    	
    	MaxTenjobids = DatabaseConnectivity.retrievingListofStringValuesfromDB(query, "id");
    	System.out.println("new are" + MaxTenjobids);
	    
	
	}

}

package com.rogers.myrogers.utilities;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import org.apache.log4j.Logger;

import cucumber.api.Scenario;

public class APIFunctionalUtilities {

	BaseUtil baseUtil;

	public Scenario  scenario;
	HashMap<String, String> Data = new HashMap<String, String>();
	static List<String> id2 =new ArrayList<String>();
	static List<String> id1 =new ArrayList<String>();

	String requestedtime="";
	String createdtime="";
	String updatedtime="";
	String requestedtime_db="";
	String createdtime_db="";
	String updatedtime_db="";
	public static Logger logger = Logger.getLogger(APIFunctionalUtilities.class);


	public APIFunctionalUtilities(BaseUtil baseUtil ){
		this.baseUtil	 = baseUtil;
		this.scenario=baseUtil.getScenario();

	}


	public void datavalue(String query,String columnname){
		DatabaseConnectivity.openDBConnection("DashBoard");

		String actualquery = DatabaseConnectivity.gettingQuery(query)+" order by " +columnname+" desc limit 10";
		List<String> list  = DatabaseConnectivity.retrievingListofStringValuesfromDB(actualquery,columnname);
		List<String> value1 = ((List) ((ArrayList) list).clone());
		if (columnname.equalsIgnoreCase("id")){
			id1.clear();
			id1 = value1;

		}
		if (columnname.equalsIgnoreCase("documents_id")){
			id2.clear();
			id2 = value1 ;

		}


	}


	public void date(String query,String DateColumnName) throws ParseException{
		DatabaseConnectivity.openDBConnection("DashBoard");
		List<String> value =new ArrayList<String>();
		value.clear();
		String datevalue = null;
		String actualquery = DatabaseConnectivity.gettingQuery(query)+" where "+ DateColumnName +" IS NOT NULL order by "+ DateColumnName +" desc limit 10";
		List<String> list1 = DatabaseConnectivity.retrievingListofStringValuesfromDB(actualquery, DateColumnName);
		value = ((List) ((ArrayList) list1).clone());
		int count = value.size();

		if (count!=0){
			String[] date =value.get(count-1).split(" ");
			System.out.println(date[0].toString());

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			Date dt = sdf.parse(date[0].toString());
			sdf = new SimpleDateFormat("dd/MM/yyyy");
			datevalue = sdf.format(dt);
			if (DateColumnName.equalsIgnoreCase("when_requested")){
				requestedtime_db = date[0]+" 00:00:00";
				requestedtime = datevalue;
			}
			if (DateColumnName.equalsIgnoreCase("when_created")){
				createdtime_db = date[0]+" 00:00:00";
				createdtime= datevalue;
			}
			if (DateColumnName.equalsIgnoreCase("when_updated")){
				updatedtime_db = date[0]+" 00:00:00";
				updatedtime = datevalue;
			}
		}


	}



	public String jobvalueformation(String value,String SheetName,String TestData) throws IOException{
		Data = DataInputReader.ReadTestData("DashBoard_APITestData", SheetName).get(TestData);

		if (value.contains("{label}")){
			value= value.replace("{label}", Data.get("PrinterName"));
		}
		if (value.contains("{documentName}")){
			value= value.replace("{documentName}", Data.get("DocumentTitle"));
		}
		if (value.contains("{explaination}")){
			value= value.replace("{explaination}", Data.get("Description"));
		}
		if (value.contains("{number}")){
			value= value.replace("{number}",id1.get(0));
		}
		if (value.contains("{noteqnum}")){
			value = value.replace("{noteqnum}", id1.get(3));
		}
		if (value.contains("{lessnum}")){
			value = value.replace("{lessnum}", id1.get(0));
		}
		if ( value.contains("{greatnum}")){
			value = value.replace("{greatnum}", id1.get(id1.size()-1));
		}
		if (value.contains("{documentposition}")){
			value= value.replace("{documentposition}",id2.get(0));
		}
		if ( value.contains("{requestedDay}")){
			value = value.replace("{requestedDay}",requestedtime);
		}
		if ( value.contains("{requestedDate}")){
			value = value.replace("{requestedDate}",requestedtime_db);
		}
		if ( value.contains("{updatedDay}")){
			value = value.replace("{updatedDay}",updatedtime);
		}
		if ( value.contains("{updatedDate}")){
			value = value.replace("{updatedDate}",updatedtime_db);

		}
		if ( value.contains("{createdDay}")){
			value = value.replace("{createdDay}",createdtime);
		}
		if ( value.contains("{createdDate}")){
			value = value.replace("{createdDate}",createdtime_db);
		}

		System.out.println("Final value is" + value );
		return value;
	}
}
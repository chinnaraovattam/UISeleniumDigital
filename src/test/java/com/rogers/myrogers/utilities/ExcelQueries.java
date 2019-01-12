package com.rogers.myrogers.utilities;


import java.sql.ResultSet;
import java.sql.SQLException;

	
public enum ExcelQueries {
	fullset("SELECT  *  from {sheetname}"),
	rowset("select  * from {sheetname} where TCID='{testcaseid}'"),		
	simulatorip("select * from {sheetname} where TCID='{testcaseid}' and SimulatorIP='{simulatorip}'");
	
	
    private String constants;

    private  ExcelQueries(String constants){
        this.constants=constants;	        
    }	    
    public String getconstants() {
        return constants;
    }

	}
	

	


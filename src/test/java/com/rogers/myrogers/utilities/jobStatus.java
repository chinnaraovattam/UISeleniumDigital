package com.rogers.myrogers.utilities;

public class jobStatus {
	
	public static Integer getJobStatusID(String status)
	{
	    Integer statusID = 0;
	        switch (status) {
	            case "InPQ":  statusID = 0;
	                     break;
	            case "Held":  statusID = 1;
	                     break;
	            case "Releasing":  statusID = 2;
	                     break;
	            case  "Queued":  statusID = 3;
	                     break;
	            case "Printing":  statusID =4;
	                     break;
	            case "Delivered":  statusID = 5;
	                     break;
	            case "Complete": statusID = 6;
	                     break;
	            case "Error":  statusID = 7;
	                     break;
	          
	        }
	        System.out.println(statusID);
	        return statusID;
	    }
	/**JobName***/
	
	public static String getJobStatusName(String status)
	{
	    String statusName = null;
	        switch (status) {
	            case "0":  statusName = "InPQ";
	                     break;
	            case "1":  statusName = "Held";
	                     break;
	            case "2":  statusName = "Releasing";
	                     break;
	            case  "3":  statusName = "Queued";
	                     break;
	            case "4":  statusName ="Printing";
	                     break;
	            case "5":  statusName = "Delivered";
	                     break;
	            case "6": statusName = "Complete";
	                     break;
	            case "7":  statusName = "Error";
	                     break;
	          
	        }
	        System.out.println(statusName);
	        return statusName;
	    }
}
		
		
	

package com.rogers.myrogers.utilities;

public class DB_Statuses_Enum {

	public static String getPrinterLanguageID(String language)
	{
		String languageID = "0";
		switch (language) {
			case "Postscript_L2":  languageID = "1";
				break;
			case "PCL_6" : languageID="2";
				break;
		}
		return languageID;

	}

	public static String getPrinterStateID(String printerState)
	{
		String printerStateID="0";
		switch(printerState)
		{

	        	case "UNKNOWN" : printerStateID="0";
				break;

			case "IDLE" : printerStateID="1";
				break;

			case "PRINTING" : printerStateID="2";
				break;

			case "OFFLINE" : printerStateID="3";
				break;

			case "BUSY" : printerStateID = "4";
				break;
		}
		return printerStateID;
	}

	public static String getQueueStatusID(String queueStatus)
	{
		String queueStatusID="0";
		switch(queueStatus)
		{
			case "READY": queueStatusID="1";
				break;

			case "SUSPENDED": queueStatusID="2";
				break;

			case "FAULTED" :queueStatusID="3";
				break;

		}
		return queueStatusID;
	}

	public static String getPrinterProtocolID(String printerProctocol)
	{
		String printerProctocolID="0";
		switch(printerProctocol)
		{
			case "SOCKET_IO": printerProctocolID="1";
				break;

			case "LPD_O": printerProctocolID="2";
				break;

		}
		return printerProctocolID;
	}


	public static String getError(String position)
	{
		String errorvalue="";
		switch(position)
		{
			case "0": errorvalue ="Low Paper";
				break;
			case "1": errorvalue ="No Paper";
				break;
			case "2": errorvalue ="Low Toner";
				break;
			case "3": errorvalue ="No Toner";
				break;
			case "4": errorvalue ="Door Open";
				break;
			case "5": errorvalue ="Jammed";
				break;
			case "6": errorvalue ="Offline";
				break;
			case "7": errorvalue ="Service Reqeusted";
				break;
			case "8": errorvalue ="Input Tray Missing";
				break;
			case "9": errorvalue ="Output Tray Missing";
				break;
			case "10": errorvalue ="Ink/Toner Missing";
				break;
			case "11": errorvalue ="Output Near Full";
				break;
			case "12": errorvalue ="Output full";
				break;
			case "13": errorvalue ="Input tray empty";
				break;
			case "14": errorvalue ="Overdue Maintenance";
				break;
			case "15": errorvalue ="";
				break;

		}
		return errorvalue;
	}


	public static String getJobStatusID(String jobStatus)
	{
		String jobStatusID="0";
		switch(jobStatus)
		{
			case "READY": jobStatusID="1";
				break;

			case "COMPLETED": jobStatusID="2";
				break;

			case "FAULTED": jobStatusID="3";
				break;

			case "QUEUED": jobStatusID="4";
				break;

			case "PRINTING": jobStatusID="5";
				break;

			case "SCHEDULED": jobStatusID="6";
				break;

			case "SUSPENDED": jobStatusID="7";
				break;

		}
		return jobStatusID;
	}



}

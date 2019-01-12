package com.rogers.myrogers.utilities;


import java.sql.SQLException;
import java.text.ParseException;
import java.util.List;

public class JobsDBValidationForCreateJobs {

	BaseUtil baseUtil;
	RestSupport restObj=null;
	public String printerName=null;
	private String printerID=null;
	private List<String> documentIDs=null;
	private String description=null;
	private String creatorID= null;
	private String stopPage=null;
	private String status=DB_Statuses_Enum.getJobStatusID("READY");

	private String whenRequested=null;

	private String whenCompleted=null;
	private String priority="50";
	private String copiesPrinted="0";
	private String copiesToBePrinted="1";
	private String startPage="1";
	//This is a computed value
	// private ArrayList stopPage = new List();
	//This is a computed value
	private String lastPrintedPage="0";
	//private ArrayList<String> titles=new ArrayList<String>();
	private String title=null;

	String module = "DashBoard";
	private String documentName=null;

   /* public JobsDBValidationForCreateJobs(BaseUtil baseUtil ){
        this.baseUtil	 = baseUtil;
       this.restObj=new RestSupport(baseUtil);
        PropertyConfigurator.configure("log4j.properties");

    }*/

	//Getter Setter methods for job properties
	public void setPrinterID(String printerName)
	{
		String query = DatabaseConnectivity.gettingQuery("db_printers");
		String finalQuery =query.replace("{columnvalue}",printerName).replace("{columnname}", "name");
		System.out.println("final query is" + finalQuery);
		try	{
		printerID= DatabaseConnectivity.queryConditionReturnSpecificStringValueFromColumn(finalQuery,"id");
	} catch (SQLException e) {
		e.getMessage();
	}
		System.out.println("Printer ID"+printerID);

	}

	public String getPrinterID()
	{
		return printerID;
	}

	public void setDescription(String description) {
		if (!(description.equalsIgnoreCase("null"))) {
			this.description = description;

		}
		System.out.println("description"+description);
	}

	public String getDescription()
	{
		return description;
	}

	public String getCreator()
	{
		String query = DatabaseConnectivity.gettingQuery("db_users");
		String finalQuery =query.replace("{columnvalue}",RestSupport.loggedinuser).replace("{columnname}", "name");
		System.out.println("final query in creator is" + finalQuery);
		try{
		creatorID= DatabaseConnectivity.queryConditionReturnSpecificStringValueFromColumn(finalQuery,"id");
	} catch (SQLException e) {
		e.getMessage();
	}
		System.out.println("creator ID"+creatorID);
		return creatorID;
	}
	public void setStatus(String status,String whenRequested) {
		if ((status.equalsIgnoreCase("") || (status.equalsIgnoreCase("null")))) {
			if (!(whenRequested.equalsIgnoreCase("null") || whenRequested.equalsIgnoreCase("")))
				if (Integer.parseInt(whenRequested) > 0) {
					this.status = DB_Statuses_Enum.getJobStatusID("scheduled".toUpperCase());
				}

			System.out.println("status in set" + this.status);
		}
		else
		{
			this.status = DB_Statuses_Enum.getJobStatusID(status.toUpperCase());;
		}
	}

	public String getStatus()
	{
		return status;
	}



	public void setWhenRequested(String whenRequested,String status,String whenRequestedDays ) throws ParseException
	{
		System.out.println("entered set of when requested date"+whenRequestedDays);
		// System.out.println("entered set of when requested"+whenRequested+"and status"+status+"integer"+Integer.parseInt(whenRequestedDays));
		if(status.equalsIgnoreCase("Scheduled")||status.equalsIgnoreCase("")||(status.equalsIgnoreCase("null")))
		{
			if(!(whenRequested.equalsIgnoreCase("null")||whenRequested.equalsIgnoreCase("")))
				if(Integer.parseInt(whenRequestedDays)>0) {
					System.out.println("inside if");
					this.whenRequested = whenRequested;
				}

		}
		System.out.println("when requested"+this.whenRequested);
	}

	public String getWhenRequested()
	{

		System.out.println(" get when requested"+this.whenRequested);
		return this.whenRequested;
	}

/* public static void main(String[] args)
 {
     JobsDBValidationForCreateJobs create= new JobsDBValidationForCreateJobs();
    create.setWhenRequested("2018-08-29 17:53:08.008");
     create.getWhenRequested();
 }*/
    /*public String getWhenUpdated()
    {
        return whenUpdated;
    }*/

	public String getWhenCompleted()
	{
		return whenCompleted;
	}

	public void setPriority(String priority)
	{
		if(!(priority.equalsIgnoreCase("null")|| priority.equalsIgnoreCase("")))
		{
			System.out.println("inside if in priority");
			this.priority=priority;
			System.out.println(" last inside if in priority");
		}
		System.out.println("set priority"+this.priority);
	}

	public String getPriority()
	{
		return priority;
	}

	public String getCopiesPrinted()
	{
		return copiesPrinted;
	}

	public void setCopiesToBePrinted(String copies)
	{
		if(!(copies.equalsIgnoreCase("null") ||copies.equalsIgnoreCase("")))
		{
			copiesToBePrinted=copies;
		}
		System.out.println("copies printed"+ copiesToBePrinted);
	}

	public String getCopiesToBePrinted()
	{
		return copiesToBePrinted;
	}

	public String getStartPage()
	{
		return startPage;
	}




	public void setDocumentID(String documentName)
	{
		DatabaseConnectivity.openDBConnection(module);
		String query = DatabaseConnectivity.gettingQuery("db_documents");
		String finalQuery =query.replace("{columnvalue}",documentName).replace("{columnname}", "name");
		System.out.println("final query is" + finalQuery);
		documentIDs= DatabaseConnectivity.retrievingListofStringValuesfromDB(query,"id");
		System.out.println("documentName"+documentName);
		System.out.println("document IDs"+documentIDs);

	}

	public List<String> getDocumentIDs()
	{
		return documentIDs;
	}

	public void setDocumentName(String documentName)
	{
		this.documentName=documentName.split("\\.")[0];
		System.out.println("document name in set "+this.documentName);

	}

	public String getDocumentName()
	{
		System.out.println("document name in get "+this.documentName);
		return this.documentName;
	}


	public void setStopPage(int i)
	{
		this.stopPage=String.valueOf(restObj.pageCount.get(i));
		// this.stopPage="1";
		System.out.println("stop page in set"+stopPage);

	}

	public String getStopPage()
	{
		return stopPage;
	}

	public String getLastPrintedPage()
	{
		return lastPrintedPage;
	}

	public void setDocumentTitle(String title,String fileName)
	{
		if(title.equalsIgnoreCase("null") || title.equalsIgnoreCase("")) {
			this.title = fileName.split("\\.")[0];
		}
		else
		{
			this.title=title;
		}
		System.out.println("titles"+this.title);
	}
	public String getDocumentTitle()
	{
		return title;
	}


}
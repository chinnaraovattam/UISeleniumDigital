package com.rogers.myrogers.utilities;

import java.sql.ResultSet;
import java.sql.SQLException;
	
	public enum DBQueries {

		alldevices_backends("select * from device,backend where device.backendid=backend.backendid"),		
		job("select * from job where {columnname}='{columnvalue}'"), 		
		device("select * from device where {columnname}='{columnvalue}'"),
        jobcontent("select * from job_content where {columnname}='{columnvalue}'"),
        jobstatus("select * from job_status where {columnname}='{columnvalue}'"),
		definition("select * from definition where {columnname}='{columnvalue}'"),
		backend ("select * from backend where {columnname}='{columnvalue}'"),
		backend_device ("select * from backend where {columnname}=(select backendid from device where deviceid='{columnvalue}')"),
		device_backend("select * from device where backendid=(select backendid from backend where backend_name='{columnvalue}')and device_name='{columnvalue2}'"),
		device_attribute("select * from device_attribute where {columnname}='{columnvalue}'"),
		device_attribute_key("select distinct attributes->> '{keyname}' As result  from device_attribute WHERE attributes->>'{keyname}' IS NOT NULL"),
		device_attribute_key_filterparam("Select distinct cast(da.attributes ->> '{keyname}' as varchar) result from device_attribute da  inner join device d on d.deviceid = da.deviceid where {condition}"),
		device_attribute_definition("select * from definition where id in (select definitionid from device_attribute where {columnname}='{columnvalue}')"),
		job_status_user("select * from job where jobid IN(select jobid from job_status where job_status IN ({uniquekey1})) AND creatorid IN(select userid from public.\"user\" where name='{uniquekey2}')"),
		job_status("select * from job where jobid IN(select jobid from job_status where job_status IN ({uniquekey1}))"),
		device_job("select * from device where deviceid=(select deviceid from job where {columnname}='{columnvalue}')"),
		user_jobstatus("select * from public.\"user\" where userid = (select userid from job_status where {columnname}='{columnvalue}')"), 
		user_job("select * from public.\"user\" where userid = (select creatorid from job where {columnname}='{columnvalue}')"),
		statusUpdate("UPDATE job_status SET job_status ='{uniquekey1}' WHERE jobid ='{uniquekey2}'"),
		backend_list("select backend_endpoint, backend_name from public.backend where active = true order by backend_endpoint"),
		user_definition("select u.name,u.display_name,u.email,u.roles,d.name ruleName,u.default_attributes from public.user u,definition d where definitionid =id and u.{columnname}='{columnvalue}'"),
		user("select * from public.user where {columnname}='{columnvalue}'"),
		user_contains("select * from public.user where {columnname} LIKE '%{columnvalue}%'"),
		//DashBoard
        db_users("select * from users where {columnname}='{columnvalue}'"),
		db_printers("select * from printers where {columnname}='{columnvalue}'"),
        db_jobs_printers("select * from jobs,printers where jobs.printer_id=printers.id and jobs.{columnname}='{columnvalue}'"),
        db_jobs("select * from jobs where {columnname}='{columnvalue}'"),
		db_printers_non_status("select * from printers where {columnname}<>'{columnvalue}'"),
		db_printers_all("select * from printers"),
		db_printers_delete_status("Delete from printers where {columnname}='{columnvalue}'"),
		db_printers_delete_all("Delete from printers"),
        db_jobs_delete_all("Delete from jobs"),
        db_jobs_printers_delete("Delete from jobs where printer_id IN(Select id from printers where {columnname}='{columnvalue}')"),
        db_documents("select * from documents where {columnname}='{columnvalue}'"),
		deletesubnetprinters("Delete from printers where address like '{columnvalue}%'"),
		getprintercount("Select count(*) from printers where address = '{columnvalue}'"),
		getprinter("Select * from printers where address = '{columnvalue}'"),
		getSubnet("Select * from subnets where name like '{columnvalue}%'"),
		deletetemplate ("Delete from templates where model like '{columnvalue}%'"),
		gettemplatecount ("Select count(*) from templates where model = '{columnvalue}'"),
		getconfigstring ("Select config from templates where model = '{columnvalue}'"),
		deletesubnet("Delete from subnets where {columnname} = '{columnvalue}'"),
		Inssubnet("INSERT INTO subnets (description,name,pattern)  values ('{colval1}', '{colval2}', '{colval3}');"),
		subnet("Select * from subnets where {columnname}='{columnvalue}'"),
		subnet_all("Select * from subnets"),
		subnet_delete_all("Delete from subnets"),
		template_all("select * from templates"),
		template("select * from templates where {columnname}='{columnvalue}'"),
    template_delete("Delete from templates where {columnname}='{columnvalue}'"),
    db_jobs_all("select * from jobs"),
     db_users_jp("select u.* from jobs j, printers p, users u where j.printer_id=p.id and j.creator=u.id"),
    db_jobs_pu("select j.* from jobs j, printers p, users u where j.printer_id=p.id and j.creator=u.id"),
    db_printers_ju("select p.* from jobs j, printers p, users u where j.printer_id=p.id and j.creator=u.id");

	    private String constants;

	    private  DBQueries(String constants){
	        this.constants=constants;	        
	    }	    
	    public String getconstants() {
	        return constants;
	    }
	}
	

	

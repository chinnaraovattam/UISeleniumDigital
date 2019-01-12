package com.rogers.myrogers.utilities;


	import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
	import java.io.IOException;
	import java.io.InputStream;
	import java.io.OutputStream;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Properties;

import javax.net.ssl.SSLContext;
import javax.ws.rs.client.Client;
	import javax.ws.rs.client.ClientBuilder;
	import javax.ws.rs.client.Invocation;
	import javax.ws.rs.client.WebTarget;
	import javax.ws.rs.core.Response;

	import org.glassfish.jersey.client.ClientConfig;
	import org.glassfish.jersey.media.multipart.MultiPartFeature;
	
	import javax.net.ssl.*;

import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import com.rogers.myrogers.stepdefinitions.Hooks;
import com.rogers.myrogers.wrappers.GenericWrappers;


	public class fileDownload extends GenericWrappers{
			
		               public static final String DOWNLOAD_FILE_LOCATION = System.getProperty("user.dir")+ "\\src\\test\\resources\\downloads\\";
		                 	static Properties prop=new Properties();
		            	static String  APIBaseUrl=null;
		            	static HashMap<String,String> fileDetails=new HashMap<String,String>();
		            	static String responseType;
		            	public static void createDirectory() throws FileNotFoundException, IOException
		            	{
		            		File directory = new File(DOWNLOAD_FILE_LOCATION);
		            	    if (! directory.exists()){
		            	        directory.mkdir();
		            	      	    }

			            		
			            	}
		            			            	
		            	public static void readAPIUrl() throws FileNotFoundException, IOException
		            	{
		            		createDirectory();
		            		File f=new File("./src/test/resources/config/config.properties");
		                	prop.load(new FileInputStream(f));
		        			 String Environment = prop.getProperty("Env");

		        			 String ExpectedBaseurl ="OMService_"+Environment +"_API";       			

		        			 APIBaseUrl = prop.getProperty(ExpectedBaseurl);	
		            		System.out.println("API Base url"+APIBaseUrl);
		            	}
		            	
		            	public static String getIDofJobIDFromDB(String jobID) throws SQLException
		            	{
	            		Integer id=null;
//		            		String exepectedquery = DBQueries.valueOf("jobcontent").getconstants(); 
//		            		System.out.println("expected Query"+exepectedquery);
//		        		    String query1 = exepectedquery.replace("{id}", jobID.toString());
//		            		System.out.println("job ID to be passed"+jobID);
//		            		System.out.println(query1+"query");
		            		DatabaseConnectivity.openDBConnection("OMService");

		            		String query = DatabaseConnectivity.gettingQuery("jobcontent");
		            		String query1= query.replace("{columnname}", "jobid");
		            		String actualquery =query1.replace("{columnvalue}", jobID.toString());
		        		    id=DatabaseConnectivity.retrievingIntegervaluefromDB(actualquery, "id");  		
		        		    DatabaseConnectivity.closeDBConnection();
		        		    System.out.println("job id"+id);
		            		return id.toString();
		            		
		            	}
		            	
		            	 public static Client disableCertificateValidation() throws NoSuchAlgorithmException, KeyManagementException {
		            		    // Create a trust manager that does not validate certificate chains
		            		  System.out.println("entering disable certification");
		            		 SSLContext sslcontext = SSLContext.getInstance("TLS");

		            		    sslcontext.init(null, new TrustManager[]{new X509TrustManager() {
		            		        public void checkClientTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {}
		            		        public void checkServerTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {}
		            		        public X509Certificate[] getAcceptedIssuers() { return new X509Certificate[0]; }
		            		    }}, new java.security.SecureRandom());

		            		    return ClientBuilder.newBuilder()
		            		                        .sslContext(sslcontext)
		            		                        .hostnameVerifier((s1, s2) -> true)
		            		                        .build();
		            		}

		            	
		                @SuppressWarnings("resource")
						public static HashMap<String, String> fileDownloadUsingScript(String jobID,String fileName,String role) throws IOException, SQLException, KeyManagementException, NoSuchAlgorithmException 
		                {
		                	               	
		                	ClientConfig clientConfig = null;
		                    Client client = null;
		                    WebTarget webTarget = null;
		                    Invocation.Builder invocationBuilder = null;
		                    Response response = null;
		                    InputStream inputStream = null;
		                    OutputStream outputStream = null;
		                    int responseCode;
		                    String responseMessageFromServer = null;
		                    String responseString = null;
		                    String qualifiedDownloadFilePath = null;
		                    String httpURL =APIBaseUrl+"AsgOMService/api/documents/"+getIDofJobIDFromDB(jobID);
		                    System.out.println("httpURL"+httpURL);
		                     disableCertificateValidation();

		                     new RestSupport(new BaseUtil()).baseURL("OMService");

		                    String token=new RestSupport(new BaseUtil()).tokenGeneration(role,"OMService");
		                                System.out.println("httpURL"+httpURL);
		        
	                                        // invoke service after setting necessary parameters
	                                        clientConfig = new ClientConfig();
	                                        clientConfig.register(MultiPartFeature.class);
	                                       // client =  ClientBuilder.newClient(clientConfig);
	                                        client=disableCertificateValidation();
	                                        client.property("accept", "application/pdf");
	                                        webTarget = client.target(httpURL);

	                                        // invoke service
	                                        invocationBuilder = webTarget.request();
	                                        invocationBuilder.header("authorization",token);
	                                      
	                                        response = invocationBuilder.get();
	                                        System.out.println(response);
	                                        // get response code
	                                        
	                                        responseCode = response.getStatus();
	                                        responseType=response.getMediaType().toString();
	                                        System.out.println("Response code: " + responseCode);

	                                        if (response.getStatus() != 200) {
	                                        	System.out.println("inside error code exception");
	                                                        throw new RuntimeException("Failed with HTTP error code : " + responseCode);
	                                        }

	                                        // get response message
	                                        responseMessageFromServer = response.getStatusInfo().getReasonPhrase();
	                                        System.out.println("ResponseMessageFromServer: " + responseMessageFromServer);

	                                        // read response string
	                                        inputStream = response.readEntity(InputStream.class);
	                                        
	                                        qualifiedDownloadFilePath = DOWNLOAD_FILE_LOCATION +fileName;
	                                        System.out.println( qualifiedDownloadFilePath+"downloadpath");
	                                        outputStream = new FileOutputStream(qualifiedDownloadFilePath);
	                                        byte[] buffer = new byte[1024];
	                                        int bytesRead;
	                                        while ((bytesRead = inputStream.read(buffer)) != -1) {
	                                                        outputStream.write(buffer, 0, bytesRead);
	                                                        System.out.println("inside while loop");
	                                        }

	                                        // set download SUCCES message to return
	                                        responseString = "downloaded successfully at " + qualifiedDownloadFilePath;
	                                        System.out.println(responseString+"responseString final");
	                                        fileDetails.put(fileName,responseType);
	                        return fileDetails;
	                      
	        }
		                               // String responseString = testDownloadService(httpURL);
		                         // System.out.println("responseString : " + responseString);
		              
}

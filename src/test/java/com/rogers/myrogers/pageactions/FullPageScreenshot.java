package com.rogers.myrogers.pageactions;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
//import org.testng.Assert;

import com.rogers.myrogers.utilities.BaseUtil;

//import code_gen_engine.KeywordsCoreFunctions;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
 
public class FullPageScreenshot {
	
 public static void main(String args[]) throws Exception{
	 
	 /*BaseUtil baseUtil;
	 WebDriver driver=null;*/
     //Modify the path of the GeckoDriver in the below step based on your local system path
	 System.setProperty("webdriver.chrome.driver", "./src/test/resources/drivers/chromedriver.exe");
	   
/*	 ChromeOptions options = new ChromeOptions();
	 options.addArguments("start-maximized");
	 options.addArguments("start-fullscreen");*/
	 WebDriver driver=new ChromeDriver();
		System.out.println("after cap");
		driver.manage().window().maximize();
            // To oepn URL "http://softwaretestingmaterial.com"
		driver.get("https://www.qa03.rogers.com/consumer/easyloginriverpage");
     Thread.sleep(2000); 
     XWPFDocument docx = new XWPFDocument();
     XWPFParagraph paragraph = docx.createParagraph();    
     XWPFRun run = paragraph.createRun();
     String screenshot_name = System.currentTimeMillis() + ".png";
    

     Screenshot fpScreenshot = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(1000)).takeScreenshot(driver);
     ImageIO.write(fpScreenshot.getImage(),"PNG",new File("C://D-Drive/FullPageScreenshot.png"));
     InputStream pic = new FileInputStream("C://D-Drive/FullPageScreenshot.png");
     //docx.addPictureData(pic, Document.PICTURE_TYPE_PNG);
     run.addBreak();
     run.addPicture(pic, XWPFDocument.PICTURE_TYPE_JPEG, screenshot_name, Units.toEMU(350), Units.toEMU(350));
     pic.close();
     FileOutputStream out = new FileOutputStream("C://D-Drive/doc1.docx");
     docx.write(out);
     out.flush();
     out.close();

     TimeUnit.SECONDS.sleep(1);
	
 }
 
 
	
}

package com.rogers.myrogers.wrappers;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Testcode {

	public static void main(String[] args) {
		System.out.println("inside chrome");
	//ownloadFilepath=System.getProperty("user.dir")+ "\\src\\test\\resources\\downloads";
		
		System.setProperty("webdriver.chrome.driver", "./src/test/resources/drivers/chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.qa04bss.rogers.com/web/smb/new-wireless-activation/#/choose-phone");	
		driver.manage().window().maximize();
	//driver.findElement(By.xpath(".//input[@name='searchTerm']")).sendKeys("iPhone X");
		driver.findElement(By.xpath(".//span[contains(text(),'iPhone X')]/following::div[@class='col-xs-12 button-style']/a/div")).click();
	}

}

package com.rogers.myrogers.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.rogers.myrogers.wrappers.GenericWrappers;

import java.util.List;

public class DB_UI_Login_PageObjects extends GenericWrappers  {

	@FindBy(how = How.XPATH, using = "//input[@name='username']")
	public WebElement userNameFieldInDBLoginPage;

	@FindBy(how = How.XPATH, using = "//span[text()='Username is required']")
	public List<WebElement> userNameReqdTextInDBLoginPage;

	@FindBy(how = How.XPATH, using = "//password-input/div[contains(@class,'input-group mb')]/input[contains(@class,'form-control')]")
	public WebElement passwordFieldInDBLoginPage;

	@FindBy(how = How.XPATH, using = "//span[text()='Password is required']")
	public List<WebElement> passwordReqdTextInDBLoginPage;

	@FindBy(how = How.XPATH, using = "//button/span[@class='mat-button-wrapper'][contains(text(),'LOGIN')]")
	public WebElement loginButtonInDBLoginPage;

	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='LOGIN']")
	public List<WebElement> loginHeaderInDBLoginPage;

	@FindBy(how = How.XPATH, using ="//span[text()='Logout']")
	public WebElement signOutLink;

	@FindBy(how = How.XPATH, using = "//button/span[@class='mat-button-wrapper'][contains(text(),'LOGIN')]")
	public List<WebElement> loginButtonInDBLoginPageForList;

}

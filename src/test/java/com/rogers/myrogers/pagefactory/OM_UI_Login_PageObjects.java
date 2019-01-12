package com.rogers.myrogers.pagefactory;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.rogers.myrogers.wrappers.GenericWrappers;

public class OM_UI_Login_PageObjects extends GenericWrappers  {
	
	@FindBy(how = How.XPATH, using = "//input[@name='username']")
	public WebElement userNameFieldInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//span[text()='Username is required']")
	public List<WebElement> userNameReqdTextInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//password-input/div[contains(@class,'input-group mb')]/input[contains(@class,'form-control')]")
	public WebElement passwordFieldInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//span[text()='Password is required']")
	public List<WebElement> passwordReqdTextInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//div[@class='sn-title'][text()='Error']")
	public List<WebElement> errorInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//div[@class='sn-content'][text()='401 : Unauthorized']")
	public WebElement errorMessageInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//button/span[@class='mat-button-wrapper'][contains(text(),'LOGIN')]")
	public WebElement loginButtonInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='LOGIN']")
	public List<WebElement> loginHeaderInLoginPage;
	
	@FindBy(how = How.XPATH, using = "//button/span[@class='mat-button-wrapper'][contains(text(),'LOGIN SSO')]")
	public WebElement loginSSOButtonInLoginPage;
	
	@FindBy(how=How.XPATH,using="//header/img[@alt='Replace or remove this logo']")
	public List<WebElement> identityProviderHeader;
	
	@FindBy(how=How.XPATH,using="//input[@type='submit'][@value='Accept']")
	public WebElement acceptButtonInSSO;
	
	@FindBy(how=How.XPATH,using="//input[@type='submit'][@value='Reject']")
	public List<WebElement> rejectButtonInSSO;
	
	@FindBy(how = How.ID, using = "username")
	public WebElement userNameFieldInSSOPage;
	
	@FindBy(how = How.ID, using = "password")
	public WebElement passwordFieldInSSOPage;
	
	@FindBy(how = How.XPATH, using ="//span[text()='Logout']")
	public WebElement signOutLink;
	
	@FindBy(how = How.XPATH, using = "//button/span[@class='mat-button-wrapper'][contains(text(),'LOGIN')]")
	public List<WebElement> loginButtonInLoginPageForList;
	
	@FindBy(how = How.XPATH, using = "//button[@type='submit'][text()='Login']")
	public WebElement loginButtonInSSOPage;
	
	
	/*****Dynamic objects
	 * 
	 */
	
	public String usernamePath="//md-toolbar-row/span[contains(text(),'userName')]";
	
}

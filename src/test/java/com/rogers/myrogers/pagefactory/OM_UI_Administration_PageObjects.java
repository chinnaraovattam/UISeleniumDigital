package com.rogers.myrogers.pagefactory;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.rogers.myrogers.wrappers.GenericWrappers;

public class OM_UI_Administration_PageObjects extends GenericWrappers {
		
	@FindBy(how = How.XPATH, using = "//span[@class='mat-button-wrapper']/md-icon[text()='settings_applications']")
	public WebElement administrationView;
	
	@FindBy(how = How.XPATH, using = "//span[@class='mat-button-wrapper']/md-icon[text()='settings_applications']")
	public List<WebElement> administrationViewForList;
		
	@FindBy(how = How.XPATH, using = "//label[text()='RULES']")
	public WebElement rulesLabel;
	
	@FindBy(how = How.XPATH, using = "//label[text()='BACKENDS']")
	public WebElement backendsLabel;
	
	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='RULE EDITOR']")
	public List<WebElement> ruleEditorLabel;
	
	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='DEVICE DETAILS']")
	public List<WebElement> deviceDetailsLabel;
	
	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='DEVICE DETAILS']/following::button[contains(@class,'close-panel-button')]")
	public WebElement closeButtonInDeviceDetailsPane;
	
	@FindBy(how = How.XPATH, using = "//span[@class='panel-title-custom-label'][text()='DEVICE DETAILS']/following::button[contains(@class,'close-panel-button')]")
	public List<WebElement> closeButtonInDeviceDetailsPaneForList;
	
	@FindBy(how = How.XPATH, using = "//div[@class='group-label']/span[text()='Details']")
	public List<WebElement> detailsLabelInDeviceDetailsPane;
	
	@FindBy(how = How.XPATH, using = "//div[@class='group-label']/span[text()='Rules']")
	public List<WebElement> rulesLabelInDeviceDetailsPane;
	
	@FindBy(how = How.XPATH, using = "//div[@class='group-label']/span[text()='Other']")
	public WebElement otherLabelInDeviceDetailsPane;
		
	@FindBy(how = How.XPATH, using = "//button[@class='create-new-rule mat-raised-button']")
	public WebElement createNewRuleButton;
	
	@FindBy(how = How.XPATH, using = "//input[contains(@class,'mat-input-element')][@placeholder='Enter Rule Name']")
	public WebElement ruleNameFieldInRuleEditorScreen;
	
	//@FindBy(how = How.XPATH, using = "//md-icon[@class='mat-icon material-icons'][text()='done']")
	//public WebElement applyIconInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//button[@class='circle apply mat-icon-button']")
	public WebElement applyIconInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//button[@class='circle cancel mat-icon-button']")
	public WebElement cancelIconInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//button[@class='circle cancel mat-icon-button']")
	public List<WebElement> cancelIconInRuleEditorScreenForList;
	
	@FindBy(how = How.XPATH, using = "//md-error[contains(text(),'Should start from letter, no special symbols')]")
	public List<WebElement> errorMessageForSpecialCharactersInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//div[@class='dev-name']/span[@class='key']")
	public List<WebElement> elementKeyLabel;
	
	@FindBy(how = How.XPATH, using = ".//input[@placeholder='Key']")
	public List<WebElement> keyFieldsInEditMode;
	
	@FindBy(how = How.XPATH, using = "//div[@class='group-label']/span[@class='key']")
	public List<WebElement> ruleNameLabel;
	
	@FindBy(how = How.XPATH, using = "//md-icon[@class='mat-icon material-icons'][text()='add_box']")
	public WebElement addIconInRuleEditorScreen;
	
//	@FindBy(how = How.XPATH, using = "//div[@class='dev-component']/following::span/md-icon[text()='add_box']")
//	public List<WebElement> addIconInRootElementOnRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Enter Key Name']")
	public WebElement enterKeyNameFieldInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//span[@class='mat-button-wrapper']/md-icon[text()='mode_edit']")
	public WebElement editIconOfRuleNameInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Enter Value']")
	public WebElement enterValueFieldInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//div[@class='dev-name']/span[text()='']/preceding::span[@class='key']")
	public List<WebElement> newRootElementInRuleEditorScreen;

	@FindBy(how = How.XPATH, using = "//button[contains(@class,'apply-button')]")
	public WebElement applyButtonInRuleEditorScreen;
	
	@FindBy(how = How.XPATH, using = "//button/span[text()='Cancel']")
	public WebElement cancelButtonInRuleEditorScreen;
		
	@FindBy(how = How.XPATH, using = "//div/span[@class='panel-title-custom-label'][text()='RULES']")
	public List<WebElement> rulesHeaderInRulesScreen;
	
	@FindBy(how = How.XPATH, using = "//div/span[@class='panel-title-custom-label'][text()='USER PERMISSIONS']")
	public List<WebElement> userPermissionsHeaderInPermissionsScreen;
	
	@FindBy(how = How.XPATH, using = "//label[text()='PERMISSIONS']")
	public WebElement permissionsLabel;
 
	@FindBy(how = How.XPATH, using = "//div[@class='ui-select-container dropdown open']/div[@class='ui-select-match']/span[@class='btn btn-default btn-secondary form-control ui-select-toggle']/span[@class='ui-select-placeholder text-muted']")
   	public WebElement searchFieldOnAdministration;
		
	@FindBy(how = How.XPATH, using = "//div[@class='ui-select-container dropdown open']/input[@class='form-control ui-select-search']")
	public WebElement searchFieldOnAdministrationAfterClickOnIt;
	
	@FindBy(how = How.XPATH, using = "//div[@class='ui-select-container dropdown open']/div[@class='ui-select-match']/span[@class='btn btn-default btn-secondary form-control ui-select-toggle']/span[@class='ui-select-match-text pull-left ui-select-allow-clear']")
   	public WebElement searchFieldWithSelectedUserOnAdministration;	
	
	@FindBy(how = How.XPATH, using ="//ul[@class='ui-select-choices dropdown-menu']/li[1]/div/a[@class='dropdown-item']/div" )
	public WebElement searchResult_1;
	
	@FindBy(how = How.XPATH, using ="//ul[@class='ui-select-choices dropdown-menu']" )
	public WebElement searchResults;
	
	@FindBy(how = How.XPATH, using ="//ul[@class='ui-select-choices dropdown-menu']" )
	public List<WebElement> searchResultsAsList;
	
	@FindBy(how = How.XPATH, using ="//div[@class='role-selection-part']/ng-select/div/div[@class='ui-select-match']/span/span")
	public WebElement roleDropDown;
		
	@FindBy(how = How.XPATH, using ="//div[@class='role-selection-part']/ng-select/div[@class='ui-select-container dropdown open']/ul[@class='ui-select-choices dropdown-menu']/li[1]/div/a/div")
	public WebElement adminRoleFromDropDown;
	
	@FindBy(how = How.XPATH, using ="//div[@class='ui-select-match']//span[text()='Admin']")
	public List<WebElement> AdminTextInRoleDropdown;
	
	@FindBy(how = How.XPATH, using ="//button[@class='add-role mat-raised-button']")
	public WebElement AddButtonInUserPermissionsTab;
	
	@FindBy(how = How.XPATH, using ="//table[@class='users-table']")
	public WebElement tableWithAdminsInUserPermissionsTab;
	
	@FindBy(how = How.XPATH, using ="//table[@class='users-table']/tbody/tr[@class='users-table-row']/td[1]") 
	public WebElement adminUserInTableInUserPermissionsTab;
	
	@FindBy(how = How.XPATH, using = "//asg-app-devices-view//asg-app-devices-panel//span[text()='DEVICES']")
	public List<WebElement> devicesLabelInDevicesPanel;
	
	@FindBy(how = How.XPATH, using = "//button[contains(@class,'btn-default')]/span[contains(text(),'Not associated')]")
	public WebElement notAssociatedButtonInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//button[contains(@class,'btn-primary')]/span[contains(text(),'Not associated')]")
	public List<WebElement> notAssociatedButtonSelectedInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//button[@class='mat-icon-button']/span/md-icon[text()='autorenew']")
	public WebElement refreshButtonInDevicesPaneInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//button[@ng-reflect-dialog-result='yes']")
	public WebElement yesButtonInRulesMessagePopup;
	
	@FindBy(how = How.XPATH, using = "//div[@class='message']")
	public List<WebElement> messagePopupInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//div[@class='dev-component element-for-moving']//div[@class='dev-name']/a/span")
	public List<WebElement> devicesInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//div[@class='panel-title-custom']/span[text()='DEVICE DETAILS']")
	public List<WebElement> deviceDetailsPaneInRulesPage;
	
	@FindBy(how = How.XPATH, using = "//input")
	public List<WebElement> inputFieldsInRuleEditorPage;
	
	@FindBy(how = How.XPATH, using = "//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]")
	public List<WebElement> expandIconsInRuleEditorPage;
	
	@FindBy(how = How.XPATH, using = "//input[@placeholder='Enter the URL value']")
	public WebElement txtbackendURL;

	@FindBy(how = How.XPATH, using = "//input[@placeholder='Enter the Name value']")
	public WebElement txtbackendName;

	@FindBy(how = How.XPATH, using = "//button[@class='add-role mat-raised-button']")
	public WebElement btnAddbackend;

	@FindBy(how = How.XPATH, using = "//div/span[@class='panel-title-custom-label'][text()='BACKEND URLS']")
	public List<WebElement> backendURLinbackendTab;

	@FindBy(how = How.XPATH, using = "//table[@class='users-table']/tbody/tr[@class='users-table-row']")
	public List<WebElement> backendTable;

	@FindBy(how = How.XPATH, using = "//asg-app-confirmation-dialog/div/button[contains(text(),'Yes')]")
	public WebElement backendconfirmationYes;

	@FindBy(how = How.XPATH, using = "//div/span[@class='help-block']")
	public List<WebElement> URLandNameError;
	/***
	 *  Dynamic Objects 
	 */

	public String deleteButtonPath="//span[text()='ruleName']/following::button[@class='delete-button mat-button']";
	
	public String rulePath="//div[@class='rule-title']/div[@class='group-label']/span[text()='ruleName']";
	
	public String editButtonPath="//span[text()='ruleName']/following::button[@class='edit-button mat-button']";
	
	public String errorMessageForLeavingFieldsBlank="//div/span[contains(text(),'errorMessage')]";
	
	public String errorMessageForLeavingRuleFieldBlank="//md-error[contains(text(),'errorMessage')]";
	
	public String expandIconInRulesPage="//div/app-asg-app-rules-treenode//div[contains(@name,'ruleName|keyName:valueOfRootElement')]//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]";
	
	public String elementFollowedByexpandIconInRulesPage="//div/app-asg-app-rules-treenode//div[contains(@name,'ruleName|keyName:valueOfRootElement')]//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]/following-sibling::div[@class='dev-name']/span[text()='valueOfRootElement']";
	
    public String expandIconInRuleEditorPage="//div/app-asg-app-rules-treenode//div[contains(@name,'ruleName|keyName:valueOfRootElement')]//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]";
	
	public String elementFollowedByexpandIconInRuleEditorPage="//div/app-asg-app-rules-treenode//div[contains(@name,'ruleName|keyName:valueOfRootElement')]//md-icon[@class='collapse-icon mat-icon material-icons'][contains(text(),'keyboard_arrow_right')]/following-sibling::div[@class='dev-name']/span[text()='valueOfRootElement']";
	
	public String errorMessageForSpecialCharsInNonKeyFields="//md-error[contains(text(),\"errorMessage\")]";
	
	public String errorMessageForSpecialCharsInKeyField="//div/span[contains(text(),\"errorMessage\")]";
	
	public String ruleNameInDeviceDetailsPane="//div[@class='rule']//span[text()='ruleName']";
	
	/***
	 * Through Excel
	 */
	
	@FindBy(xpath=".//md-icon[contains(text(),'done')]")
	public WebElement setIcon;	
	//add
	public String ruleattributeaddicon = ".//span[contains(text(),'RuleKeyName')]/following::span[contains(text(),'RuleKeyValue')]/following::span/md-icon[contains(text(),'add_box')]";
	public String rulenameaddicon = ".//span[contains(text(),'Rule name')]/following::span[contains(text(),'TRuleName')]/following::span/md-icon[contains(text(),'add_box')]";
	public String setruleattributeicon = ".//span[contains(text(),'RuleKeyName')]/following::span[contains(text(),'RuleKeyValue')]/following::span/md-icon[contains(text(),'done')]";
		
    //Edit
	public String ruleediticon = ".//span[text()='RuleName']/following::span/i[text()='mode_edit']";
	public String rulenamekeyediticon = ".//span[contains(text(),'Rule name')]/following::span[contains(text(),'TRuleName')]/following::span/md-icon[contains(text(),'mode_edit')]";
	public String ruleattributeediticon = ".//span[contains(text(),'RuleKeyName')]/following::span[contains(text(),'RuleKeyValue')]/following::span/md-icon[contains(text(),'mode_edit')]";
    public String expandicon = " .//asg-app-rules-edit-treenode[@ng-reflect-node='KeyName:KeyValue']/div/div/div/md-icon[@class='collapse-icon mat-icon material-icons']";

}


	


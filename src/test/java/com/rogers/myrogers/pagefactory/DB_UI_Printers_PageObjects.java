package com.rogers.myrogers.pagefactory;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;

import com.rogers.myrogers.wrappers.GenericWrappers;

import java.util.List;

public class DB_UI_Printers_PageObjects extends GenericWrappers {

	@FindBy(how = How.XPATH, using = "//span[@class='mat-button-wrapper']/mat-icon[text()='print']")
	public WebElement printersView;

	@FindBy(how = How.XPATH, using = "//div[@class='title-label']/span[text()='Printers']")
	public List<WebElement> printersHeaderInPrintersScreen;

	@FindBy(how = How.XPATH, using = "//div[contains(@class,'table-container')]/mat-table/mat-row")
	public List<WebElement> printersTableRow;

	@FindBy(how = How.XPATH, using = "//div[contains(@class,'table-container')]/mat-table/mat-row")
	public WebElement printersTableRow2;

	@FindBy(how = How.XPATH, using = "//div[contains(@class,'mat-menu-content')]/div/button")
	public WebElement DeleteOption;

	@FindBy(how = How.XPATH, using = "//div/button[contains(@class,'mat-paginator-navigation-next mat-icon-button')]")
	public WebElement paginationNext;

	@FindBy(how = How.XPATH, using = "//div[contains(@class,'indicators-panel')]/div/asg-app-printer-indicator")
	public List<WebElement> widgetElementList;

	@FindBy(how = How.XPATH, using = "//span[@class='mat-content']/mat-panel-description")
	public WebElement filterHeader;

//	Dynamic Contents

	public String widgetcountPath = "mat-card/div[contains(@class,'content-part')]/div/div[contains(@class,'count')]/span";
	public String widgetStatusPath = "mat-card/div[contains(@class,'content-part')]/div/div[contains(@class,'printers-issue-type-label')]/span";
	public String widgetElement = "//div[contains(@class,'printers-issue-type-label')]/span[contains(text(),'status')]/ancestor::mat-card";

}
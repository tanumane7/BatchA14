package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Dashboard {
	@FindBy(xpath = "//button[@title='Assign Leave']")
	private WebElement assignLeave; 
	@FindBy(xpath = "//button[@title='']")
	private WebElement leaveList;
	@FindBy(xpath="//button[@title='Timesheets']")
	private WebElement timeSheet;
	@FindBy(xpath="//button[@title='Apply Leave']")
	private WebElement applyLeave;
	@FindBy(xpath="//button[@title='My Leave']")
	private WebElement myLeave;
	@FindBy(xpath="//button[@title='Timesheet']")
	private WebElement mytimeSheet;
	public Dashboard (WebDriver driver) {
		PageFactory.initElements( driver,this);}
	
		public WebElement assignLeave() {
			return assignLeave;
		}
		public WebElement leaveList() {
			return leaveList;
		}
		public WebElement timeSheet() {
			return timeSheet;
		}
		public WebElement applyLeave() {
			return applyLeave;
		}
		public WebElement myLeave() {
			return myLeave;
		}
		public WebElement mytimeSheet() {
			return mytimeSheet;
		}
		
		

}

package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Leave {
	@FindBy(xpath="//button[@title='Apply Leave']")
	private WebElement applyLeave;
	@FindBy(xpath="//button[@title='My Leave']")
	private WebElement myLeave;
	@FindBy(xpath = "//button[@title='Assign Leave']")
	private WebElement assignLeave; 
	
	@FindBy(xpath = "//button[@title='']")
	private WebElement leaveList;
	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
	private WebElement fromDate;
	@FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
	private WebElement toDate;
	@FindBy(linkText = "Apply")
	private WebElement apply;
	
	public Leave (WebDriver driver) {
		PageFactory.initElements( driver,this);}
	
		public WebElement assignLeave() {
			return assignLeave;
		}
		public WebElement leaveList() {
			return leaveList;}
		public WebElement myLeave() {
			return myLeave;
		}
		public WebElement applyLeave() {
			return applyLeave;
		}
	
		public WebElement fromDate() {
			return fromDate;
		}
		public WebElement toDate() {
			return toDate;
		}
		public WebElement apply() {
			return apply;
		}
	

}
package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIM{
	@FindBy(xpath = "//input[@placeholder='Type for hints...']")
	private WebElement empname;
	@FindBy(className = "oxd-input oxd-input--active")
	private WebElement empid;
	
	public PIM(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	public WebElement empname() {
		return empname;
	}
	
	public WebElement empid() {
		return empid;
	}

}

package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminModule {
	@FindBy(linkText = "Admin")
	private WebElement admin;
	@FindBy(xpath = "//nav[@aria-label='Topbar Menu']/ul/li/span/i")
	private WebElement userManagement;
	@FindBy(linkText = "Users")
	private WebElement user;
	@FindBy(css = ".oxd-input.oxd-input--active")
	private WebElement username;
	@FindBy(className = "oxd-select-text--after")
	private WebElement userRole;
    @FindBy(xpath = "(//div[@class='oxd-form-actions']/button)[1]")
    private WebElement reset;
    @FindBy(xpath = "(//div[@class='oxd-form-actions']/button)[2]")
   private WebElement search;
    @FindBy(xpath = "(//div[@class='orangehrm-header-container']/button)[1]")
   private WebElement add;
    public AdminModule (WebDriver driver) {
    	PageFactory.initElements( driver,this);
    }
    public WebElement admin() {
    	return admin;
    }
    public WebElement userManagement() {
    	return userManagement;
    }
    public WebElement user() {
    	return user;
    }
    public WebElement username() {
    	return username;
    }
    public WebElement userRole() {
    	return userRole;
    }
    public WebElement  reset() {
    	return  reset;
    }
    public WebElement search() {
    	return search;
    	
    }
    public WebElement add() {
    	return add;
    }
}

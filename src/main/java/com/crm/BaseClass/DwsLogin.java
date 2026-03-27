package com.crm.BaseClass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;


public class DwsLogin {
	public static WebDriver driver = null;
	@BeforeClass    
	
	public static void preCondition() {
		String browser = "chrome";
		if(browser.equals("chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equals("edge")) {
			driver = new EdgeDriver();
		}
		else if(browser.equals("firefox")) {
			driver = new FirefoxDriver();
		}
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
	}
	@BeforeMethod   
	public static void login() {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("megha.mane@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("!Megha7");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	@AfterMethod
	public static void logOut() {
		driver.findElement(By.linkText("Log out")).click();
	}
	@AfterClass
	public static void postCondition() {
		driver.close();
	}
	
	

}

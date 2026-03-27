package AssertionTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BaseClass {
public static ChromeDriver driver=null;
	
	public static void preCondition() throws InterruptedException {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demowebshop.tricentis.com/");
		
	}
	public static void Login()  {
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("megha.mane@gmail.com");
		driver.findElement(By.name("Password")).sendKeys("!Megha7");
		driver.findElement(By.cssSelector(".button-1.login-button")).click();
	}
	
	public static void logout() {
		driver.findElement(By.linkText("Log out")).click();
	}
	public static void postCondition() {
		driver.close();
	}

}

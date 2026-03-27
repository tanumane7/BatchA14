package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Softassert {
	public static WebDriver driver= null;
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		//assertNull and NotNull
		soft.assertNull(driver,"It doesnt contain null");
		System.out.println("It contains null"); 
		
		String expected_url="https://demowebshop.tricentis.com";
		WebDriver driver = new ChromeDriver();
		//NotNull
		soft.assertNotNull(driver, "contains null");
		System.out.println("It doesnt contain null");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_url = driver.getCurrentUrl();
		
		//aseertEquals and notEquals
//		soft.assertEquals(actual_url, expected_url);
		soft.assertNotEquals(actual_url, expected_url);  
		System.out.println("I am in dws");        
		
		
		//assertTrue and false method
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();    
//		soft.assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
		
		soft.assertFalse(excellent.isSelected(), "Excellent radio button is selected");  //if we cmt out click statement it will fail and execute printing statement
		System.out.println("Excellent radio button is not selected");
		
		soft.assertAll();
		
		
	}
	

}

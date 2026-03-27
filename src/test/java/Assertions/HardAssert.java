package Assertions;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertNotEquals;
import static org.testng.Assert.assertNotNull;
import static org.testng.Assert.assertNull;
import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class HardAssert {
	public static WebDriver driver= null;
	@Test
	public void main() throws InterruptedException {
		//assertNull and NotNull
		assertNull(driver,"It doesnt contain null");
		System.out.println("It contains null"); //in above statm driver contains null so the printing statm will execute
		
		String expected_url="https://demowebshop.tricentis.com/";
		WebDriver driver = new ChromeDriver();
		//NotNull
		assertNotNull(driver, "contains null");
		System.out.println("It doesnt contain null");
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		Thread.sleep(2000);
		String actual_url = driver.getCurrentUrl();
		
		//aseertEquals and notEquals
		assertEquals(actual_url, expected_url);
//		assertNotEquals(actual_url, expected_url);  //if both the url r not same them it will execute 
		System.out.println("I am in dws");        //will execute if both the url r same or else we get AssertionError
		
		
		//assertTrue and false method
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();     // if we cmt out this line it will not execute the printing statement becoz condition remains false for assertTrue
//		assertTrue(excellent.isSelected(), "Excellent radio button is not selected");
		
		assertFalse(excellent.isSelected(), "Excellent radio button is selected");  //if we cmt out click statement it will fail and and execute printing statement
		System.out.println("Excellent radio button is not selected");
		
		
	}

}

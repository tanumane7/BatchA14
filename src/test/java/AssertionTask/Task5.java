package AssertionTask;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;


public class Task5 extends BaseClass {
	@Test
	public void main() throws InterruptedException {

		preCondition();
		Login();
		SoftAssert soft = new SoftAssert();
	
	    driver.findElement(By.linkText("Gift Cards")).click();
	    Thread.sleep(2000);
	    WebElement ele1=  driver.findElement(By.xpath("(//input[@value='Add to cart'])[1]"));
	    ele1.click();
            Thread.sleep(2000);
         	driver.findElement(By.className("recipient-name")).sendKeys("simi");
			driver.findElement(By.className("recipient-email")).sendKeys("Simi@gmail.com");
			driver.findElement(By.id("add-to-cart-button-1")).click();;
			
			driver.navigate().back();

			
			WebElement ele2=  driver.findElement(By.xpath("(//input[@value='Add to cart'])[2]"));
			ele2.click();
             Thread.sleep(2000);
			driver.findElement(By.className("recipient-name")).sendKeys("sadhna");
			driver.findElement(By.className("recipient-email")).sendKeys("Sadhna@gmail.com");
			driver.findElement(By.id("add-to-cart-button-2")).click();;
			
			driver.navigate().back();


			WebElement ele3=   driver.findElement(By.xpath("(//input[@value='Add to cart'])[3]"));
			ele3.click();
                Thread.sleep(1000);
			driver.findElement(By.className("recipient-name")).sendKeys("megha");
		    driver.findElement(By.id("add-to-cart-button-3")).click();;
		
			driver.navigate().back();

	           WebElement ele4= driver.findElement(By.xpath("(//input[@value='Add to cart'])[4]"));
	           ele4.click();
               Thread.sleep(2000);
			
			    driver.findElement(By.className("recipient-name")).sendKeys("neha");
				driver.findElement(By.id("add-to-cart-button-4")).click();;
			
			driver.navigate().back();
			driver.findElement(By.className("ico-cart"));
			
			 List<WebElement> list = driver.findElements(By.className("product-name"));
			 for(WebElement ele :list){
			soft.assertEquals(ele.getText(), "$100 Virtual Gift Card");
			soft.assertEquals(ele.getText(), "$5 Virtual Gift Card");
			soft.assertEquals(ele.getText(), "$50 Virtual Gift Card");
			soft.assertEquals(ele.getText(), "$25 Virtual Gift Card");

			 }
			soft.assertAll();
			logout();
			postCondition();
	}

	

}

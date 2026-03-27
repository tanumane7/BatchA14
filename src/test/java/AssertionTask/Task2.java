package AssertionTask;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task2 extends BaseClass {
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		preCondition();
		Login();
	    driver.findElement(By.linkText("Digital downloads")).click();
	   List<WebElement> addproduct = driver.findElements(By.xpath("//input[@value='Add to cart']"));
	   for (WebElement web : addproduct) {
		   web.click();
		   Thread.sleep(2000);
		
	}
	   driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();

	   WebElement element=driver.findElement(By.className("ico-cart"));
		element.click();
		List<WebElement> list2 = driver.findElements(By.xpath("//td[@class='unit-price nobr']"));
	  double max=0;
	  WebElement maxEle = null ;
	         for(WebElement ele : list2) {
				  String text = ele.getText();
				  System.out.println(text);
				  Double price = Double.parseDouble(text);
				  if(price>max) { 
					  max=price;
					  maxEle = ele;  
				  }
				  soft.assertTrue(price<=max, "found highest  price product ");
				  }
			  WebElement tr = maxEle.findElement(By.xpath("parent::tr/td"));
			  tr.click();
			  driver.findElement(By.xpath("//input[@name='updatecart']")).click();
			  driver.findElement(By.className("ico-cart")).click();
			  Thread.sleep(1000);

	  
	   
		
	}

}

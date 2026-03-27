package AssertionTask;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task4 extends BaseClass {
	@Test
	public void main() throws InterruptedException {
		SoftAssert soft = new SoftAssert();
		preCondition();
		Login();
		String parent = driver.getCurrentUrl();
		Actions act = new Actions(driver);
		act.keyDown(Keys.PAGE_DOWN).keyDown(Keys.PAGE_DOWN).perform();
		
		List<WebElement> footerlinks = driver.findElements(By.xpath("//div[@class='column follow-us']/ul/li/a"));
		System.out.println();
		for (WebElement web : footerlinks) {
			Thread.sleep(2000);
			if(web.getText().equalsIgnoreCase("RSS")) continue;
			web.click();
		}
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		wait.until(ExpectedConditions.numberOfWindowsToBe(5));
			 Set<String>child= driver.getWindowHandles();
			 
			 List<Set<String>> expectedUrl = Arrays.asList(driver.getWindowHandles());
			 
	    for(String windows:child) {
	    	   soft.assertNotEquals(parent, child);
	    
			  driver.switchTo().window(windows);}
		     String url = driver.getCurrentUrl();
		     soft. assertTrue(expectedUrl.contains(url),"unexpected"+url);
		    soft.assertAll();
		    logout();
		    postCondition();
		
	}

}

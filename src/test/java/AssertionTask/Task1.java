package AssertionTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task1 extends BaseClass {
	@Test
	public void main() throws InterruptedException {
		preCondition();
		Login();
		SoftAssert soft = new SoftAssert();
		WebElement excellent = driver.findElement(By.id("pollanswers-1"));
		excellent.click();
		soft.assertTrue(excellent.isSelected());
		
		WebElement good = driver.findElement(By.id("pollanswers-2"));
		good.click();
		soft.assertTrue(good.isSelected());
		
		WebElement poor = driver.findElement(By.id("pollanswers-3"));
		poor.click();
		soft.assertTrue(poor.isSelected());
		
		WebElement bad = driver.findElement(By.id("pollanswers-4"));
		bad.click();
		soft.assertTrue(bad.isSelected());
		
		logout();
		postCondition();
	}

}

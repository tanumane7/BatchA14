package AssertionTask;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Task3 extends BaseClass {
	@Test
	public void main() throws InterruptedException {
		preCondition();
		Login();
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_RecipientName")).sendKeys("Shreya");
		Thread.sleep(1000);
		driver.findElement(By.id("giftcard_2_RecipientEmail")).sendKeys("shreya@gmail.com");
		Thread.sleep(1000);
		SoftAssert soft = new SoftAssert();
		driver.findElement(By.xpath("//input[@value='Add to cart']")).click();
		driver.findElement(By.xpath("//span[text()='Shopping cart']")).click();
		String product= driver.findElement(By.className("cart-item-row")).getText();
        String exc = "$25 Virtual Gift Card";
	    soft.assertEquals(product,exc ,"product not found");
	    soft.assertAll();
	    logout();
	    postCondition();
	}

}

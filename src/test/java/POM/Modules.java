package POM;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.BaseClass.OrangeLoginBaseClass;
import com.crm.pom.Login;
import com.crm.pom.PIM;

public class Modules extends OrangeLoginBaseClass {
	WebDriver driver;
	

	@Test
	public void pim() throws IOException {
		login();
		
		driver.findElement(By.className("oxd-main-menu-item")).click();
		PIM pim = new PIM(driver);
		Thread.sleep(1000);
		pim.empname().sendKeys("Sir Jadeja");
		pim.empid().sendKeys("0376");

}
	public void leave() throws InterruptedException {
		driver.findElement(By.className("oxd-text oxd-text--span oxd-main-menu-item--name")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("Apply")).click();
		Thread.sleep(2000);
		driver.findElement(By.linkText("My Leave")).click();
	}
}
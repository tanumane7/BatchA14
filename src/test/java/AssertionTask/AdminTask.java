package AssertionTask;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class AdminTask {
	@Test
	public void login() throws InterruptedException {
		String username = "TestUser123";
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.findElement(By.name("username")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.linkText("Admin")).click();
		driver.findElement(By.xpath("(//button[@type='button'])[6]")).click();
		driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
		Thread.sleep(2000);
		Actions act = new Actions(driver);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys(username);
		act.keyDown(Keys.TAB);
		act.keyDown(Keys.ARROW_DOWN).keyDown(Keys.ENTER).perform();
		act.keyDown(Keys.TAB);
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("@aishwarya");
		act.keyDown(Keys.TAB);
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys("Megha07");
		driver.findElement(By.xpath("(//input[@type='password'])[2]")).sendKeys("Megha07");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	

}

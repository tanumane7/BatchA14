package Basic;

import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Launch {
	@Test
	public void main() {
		ChromeDriver driver = new ChromeDriver();
		System.out.println("Welcome To TestNG");
		
	}

}

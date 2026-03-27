package Listeners;

import static org.testng.Assert.fail;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.BaseClass.DwsLogin;
@Listeners(com.crm.Listeners.TakeScreenShotWithListeners.class)
public class DwsScreenShot extends DwsLogin {
	@Test(priority = 0)
	public void main1() {
		System.out.println("i am main1");
		
	}
	
	@Test(priority = 1)
	public void main2() {
		System.out.println("i am main2");
		fail();
	}
	
	@Test(priority = 2, dependsOnMethods = "main2")
	public void main3() {
		System.out.println("i am main1");
		
	}

}

package com.crm.Listeners;

import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.crm.BaseClass.DwsLogin;

public class TakeScreenShotWithListeners extends DwsLogin implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		System.out.println("OnTestStart");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		System.out.println("OnTestSuccess");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		try {
			Thread.sleep(1000);
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		System.out.println("OnTestFailure");
		TakesScreenshot ts =(TakesScreenshot)driver;
		String date = LocalDateTime.now().toString().replaceAll(":", "-");
		File from = ts.getScreenshotAs(OutputType.FILE);
		File to = new File("C:\\Users\\Tanu\\eclipse-workspace\\com.crm.AdvanceA14\\src\\test\\resources\\ScreenShot");
		
		try {
			Thread.sleep(2000);
			FileHandler.copy(from, to);
			Thread.sleep(1000);
		} 
	    catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		System.out.println("OnTestSkipped");
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("OnStart");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("OnFinish");
	}
	


}

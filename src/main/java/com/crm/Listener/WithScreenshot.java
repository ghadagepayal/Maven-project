package com.crm.Listener;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestContext;
import org.testng.ITestListener;
import ListenerMethods.BaseClass;
import org.testng.ITestResult;
import org.testng.Reporter;

public class WithScreenshot implements ITestListener {


	@Override
	public void onTestFailure(ITestResult result) {
		String name=result.getMethod().getMethodName();
		WebDriver driver = BaseClass.driver;

		System.out.println("Name of the method getting fail:"+name);
		
		Reporter.log("onTestFailure",true);
		TakesScreenshot ts=(TakesScreenshot)driver;
		File from=ts.getScreenshotAs(OutputType.FILE);
		String dynamicName=name;
		File to=new File(".\\src\\test\\resources1\\screenshot\\"+dynamicName+".png");
		try {
			FileHandler.copy(from, to);
		}catch(IOException e) {
			e.printStackTrace();
			
		}
		
		
		
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log("onTestSkipped",true);
		
			}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log("onStart",true);

	}

}

package com.crm.BaseClass;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Data.Path;

class Screenshot1 {
	@Test
	public void takeScreenshot1() throws IOException, InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.selenium.dev/");
		Screenshot1.takeScreenshot(driver,Path.getFilePath(),Screenshot1. filename());
		Thread.sleep(2000);
		driver.close();
	}
}

	
	
	

	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	



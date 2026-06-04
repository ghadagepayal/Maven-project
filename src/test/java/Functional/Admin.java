package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

class Admin {
	@Test(priority=0,groups="Integration")
	public void tc_003() {
		Reporter.log("i am tc_003",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
				
		driver.close();
	}
	@Test(priority=1,groups="Integration")
	public void tc_004() {
		Reporter.log("i am tc_004",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.bata.com/");
		driver.close();
		
		
		
	}


}

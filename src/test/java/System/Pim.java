package System;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

class Pim {
	@Test(priority=0)
	public void tc_009() {
		System.out.println("i am tc_009");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.naukri.com/");
		driver.close();
	}
	@Test(priority=1)
	public void tc_0010() {
		System.out.println("i am tc_0010");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://qspiders.com/");
		driver.close();
		
		
		
	}

}



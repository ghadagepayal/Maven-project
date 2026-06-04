package System;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

class Leave {
	@Test(priority=0)
	public void tc_007() {
		System.out.println("i am tc_007");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.zomato.com/");
		driver.close();
	}
	@Test(priority=1)
	public void tc_008() {
		System.out.println("i am tc_008");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.linkedin.com");
		driver.close();
		
		
		
	}

}


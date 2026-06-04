package Functional;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.Test;

class Homepage {
	@Test(priority=0,groups="Sanity")
	public void tc_005() {
		Reporter.log("i am tc_005",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.nike.in/");
				
		driver.close();
	}
	@Test(priority=1,groups="Sanity")
	public void tc_006() {
		Reporter.log("i am tc_006",true);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.woodlandworldwide.com/");
		driver.close();
		
		
		
	}


}




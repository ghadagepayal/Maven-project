package DWSTextScript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

class Testscript2 {
	@Test(priority=0)
	public void tc_003() {
		System.out.println("i am tc_003");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://chat.qspiders.com/");
				
		driver.close();
	}
	@Test(priority=1)
	public void tc_004() {
		System.out.println("i am tc_004");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.linkedin.com/feed/");
		driver.close();
		
		
		
	}


}










package DWSTextScript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

class Testscript3 {
	@Test(priority=0)
	public void tc_005() {
		System.out.println("i am tc_005");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.swiggy.com/");
				
		driver.close();
	}
	@Test(priority=1)
	public void tc_006() {
		System.out.println("i am tc_006");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.amazon.in/");
		driver.close();
		
		
		
	}


}



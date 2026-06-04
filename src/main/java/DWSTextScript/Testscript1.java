package DWSTextScript;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

 public class Testscript1 {
	@Test(priority=0,groups="Sanity")
	public void tc_001() {
		System.out.println("i am tc_001");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.nike.in/");
				
		driver.close();
	}
	@Test(priority=1,groups="Sanity")
	public void tc_002() {
		System.out.println("i am tc_002");
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.woodlandworldwide.com/");
		driver.close();
		
		
		
	}


}







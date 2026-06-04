package ListenerMethods;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import com.crm.BaseClass.BaseClass;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

public class BaseClass {
	public static WebDriver driver;
	@BeforeClass
	public static void preCondition()
	{
       String browser="chrome";
       if(browser.equalsIgnoreCase("chrome"))
       {
    	   driver=new ChromeDriver();
       }
       
       else if(browser.equalsIgnoreCase("firefox"))
       {
    	   driver=new FirefoxDriver();
       }
       
       else if(browser.equalsIgnoreCase("edge"))
       {
    	   driver=new EdgeDriver();
       }
       else
       {
    	   driver=new ChromeDriver();
       }
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	driver.get("https://demowebshop.tricentis.com/");
	System.out.println("precondition");
    }
	@BeforeMethod
	
	public static void login() throws InterruptedException
	{
		driver.findElement(By.className("ico-login")).click();
		driver.findElement(By.id("Email")).sendKeys("ghadagepayal60@gmail.com");
		driver.findElement(By.id("Password")).sendKeys("Payal@123");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@id='RememberMe']")).click();


		driver.findElement(By.cssSelector(".button-1.login-button")).click();
		System.out.println("Log in");
			
	}
	@AfterMethod
	
	public static void logout()
	{
		driver.findElement(By.cssSelector("ico-logout")).click();
		System.out.println("Log out");
		
	}
	@AfterClass
	public static void postCondition()
	{
		System.out.println("postcondition");
		driver.close();
	}
	
	
	

	
		
		
		






}





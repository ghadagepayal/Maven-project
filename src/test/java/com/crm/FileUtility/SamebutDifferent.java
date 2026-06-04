package com.crm.FileUtility;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import com.crm.Data.Path;

class SamebutDifferent {
	@DataProvider(name="dwsLogin")
	public Object[][]sender() throws EncryptedDocumentException, IOException{
		//Object[][]obj=new Object[3][2];
		//FileInputStream fis=new FileInputStream(Path.getDwsLogin());
		//Workbook wb=WorkbookFactory.create(fis);
	//	Sheet sh=wb.getSheet("Login");
		//obj[0][0]="ghadagepayal50@gmail.com";
		//obj[0][1]="Payal@123";
		//obj[1][0]="ghadagepayal40@gmail.com";
	//	obj[1][1]="Payal@124";
	//	obj[2][0]="ghadagepayal90@gmail.com";
	//	obj[2][1]="Payal@126";
		String[][]obj=ReadFromExcel.multipleData(Path.getDwsLogin(),"Login");
		return obj;
	}
	
	@Test(dataProvider="dwsLogin")
	public void receiver(String username,String password) {
		System.out.println(username);
		System.out.println(password);
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://demowebshop.tricentis.com/");
		driver.findElement(By.className("ico=login")).click();
		driver.findElement(By.id("Email")).sendKeys(username);
		driver.findElement(By.id("Password")).sendKeys(password);
		driver.close();
		



		
		



	}
	

}

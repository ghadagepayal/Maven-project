package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import com.crm.Data.Path;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

class RealTimeExcel {
@Test
public void main1() throws EncryptedDocumentException,IOException{
	//String username1=ReadFromExcel.singleData(Path.getDwsLogin(),"sheet1",0,0);
	//System.out.println(username1);
	//String password1=ReadFromExcel.singleData(Path.getDwsLogin(),"sheet1",0,1);
	//System.out.println(password1);
	//String username2=ReadFromExcel.singleData(Path.getDwsLogin(),"sheet1",1,0);
	//System.out.println(username2);
	//String password2=ReadFromExcel.singleData(Path.getDwsLogin(),"sheet1",1,1);
	//System.out.println(password2);
FileInputStream fis=new FileInputStream("c:\\Selenium\\DwsLogin.xlsx");
Workbook wb=WorkbookFactory.create(fis);
Sheet sh=wb.getSheet("Login");
int row=sh.getPhysicalNumberOfRows();
int colom=sh.getRow(0).getPhysicalNumberOfCells();
System.out.println("row:"+row);
System.out.println("colom:"+colom);
String[][]str=new String[row][colom];
for(int i=0;i<row;i++) {
	for(int j=0;j<colom;j++) {
		str[i][j]=sh.getRow(i).getCell(j).toString();
	}
}
System.out.println(str[1][0]);
System.out.println(str[1][1]);
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
driver.get("https://demowebshop.tricentis.com/");
driver.findElement(By.className("ico-login")).click();
driver.findElement(By.id("Email")).sendKeys(str[1][0]);
driver.findElement(By.id("Password")).sendKeys(str[1][1]);




	}



	

	




}


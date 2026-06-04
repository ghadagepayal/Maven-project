package com.crm.FileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

class MultipleExcelData {
	@Test
	public void main() throws EncryptedDocumentException,IOException {
		FileInputStream fis=new FileInputStream("c:\\Selenium\\DwsLogin.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Login");
		String [][]str=new String[10][2];
		for(int i=0;i<10;i++) {
		for(int j=0;j<2;j++)
		{		}
		str[i][j]=sh.getRow(i).getCell(j).toString();
		System.out.println(str[i][j]);
		}
		System.out.println("          ");
		
		
	}
	}



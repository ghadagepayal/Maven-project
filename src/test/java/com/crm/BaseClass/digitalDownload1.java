package com.crm.BaseClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

class digitalDownload1 extends BaseClass {
	@Test
	public void testCase() throws InterruptedException{
		driver.findElement(By.linkText("Digital downloads")).click();
		Thread.sleep(2000);
		WebElement sortBy=driver.findElement(By.id("products-orderby"));
		if(sortBy.isEnabled()) {
			System.out.println("Sort By dropdown is enabled");
		}
		Select s1=new Select(sortBy);
		List<WebElement>sortOptions=s1.getOptions();
		for(WebElement ele : sortOptions) {
			System.out.println(ele.getText());
            s1.selectByVisibleText(ele.getText());
            Thread.sleep(1000);
		}
        WebElement viewAs = driver.findElement(By.id("products-viewmode"));
        if(viewAs.isEnabled())
        {
            System.out.println("View As dropdown is enabled");
        }
        Select s2 = new Select(viewAs);
        List<WebElement> viewOptions = s2.getOptions();
        for(WebElement ele : viewOptions)
        {
            System.out.println(ele.getText());
            s2.selectByVisibleText(ele.getText());

            Thread.sleep(1000);
        }
        WebElement display = driver.findElement(By.id("products-pagesize"));
        if(display.isEnabled())
        {
            System.out.println("Display dropdown is enabled");
        }
        Select s3 = new Select(display);
        List<WebElement> displayOptions = s3.getOptions();
        for(WebElement ele : displayOptions)
        {
            System.out.println(ele.getText());
            s3.selectByVisibleText(ele.getText());
            Thread.sleep(1000);







		


		}
	}

}

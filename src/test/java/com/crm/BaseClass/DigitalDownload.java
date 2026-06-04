package com.crm.BaseClass;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

class DigitalDownload extends BaseClass {
	@Test
	public void digitalDownloadPage() throws InterruptedException{
		driver.findElement(By.linkText("Digital downloads"));
		Thread.sleep(2000);
	List<WebElement>addToCartButtons=driver.findElements(By.xpath("//input[@value='Add to cart']"));
	for(WebElement button:addToCartButtons) {
		button.click();
		Thread.sleep(2000);
	}
	driver.findElement(By.linkText("Shopping cart")).click();
	Thread.sleep(2000);
	List<WebElement>prices=driver.findElements(By.xpath("//span[@class='product-unit-price']"));
	double maxPrice=0;
	int maxIndex=0;
	for(int i=0;i<prices.size();i++) {
		String priceText=prices.get(i).getText().replace("$", "");
		double price=Double.parseDouble(priceText);
		if(price>maxPrice) {
			maxPrice=price;
			maxIndex=i;
		}
	}
	List<WebElement>products=driver.findElements(By.xpath("//td[@class='product']/a"));
	String highestPriceProduct =
            products.get(maxIndex).getText();
	System.out.println("Highest Price Product : "+ highestPriceProduct);


	List<WebElement> removeCheckbox =
	        driver.findElements(By.name("removefromcart"));

	removeCheckbox.get(maxIndex).click();

	driver.findElement(By.name("updatecart")).click();

	Thread.sleep(2000);

	String pageSource = driver.getPageSource();

	if(pageSource.contains(highestPriceProduct))
	{
	    System.out.println("Product is not removed");
	}
	else
	{
	    System.out.println("Product removed successfully");
	}
	}
	}

    
		
			
			
	

	
		
	
		
		
				
	
	
	


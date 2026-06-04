package Basic;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

class ConfigurationAnnotation {
	@BeforeSuite
	public void beforeSuite() {
		System.out.println("BeforeSuite");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("BeforeTest");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("BeforeClass");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("BeforeMethod");
	}
	@Test
	public void main1() {
		System.out.println("Main1");
	}
	
		
		
	
		
		
	
		
	}



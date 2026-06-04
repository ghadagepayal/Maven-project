package ListenerMethods;

import static org.testng.Assert.fail;

import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
@Listeners

class BasicExecution {
	@Test(priority=0)
	public void main1() {
		Reporter.log("I am Main1",true);
	}
	@Test(priority=1)
	public void main2() {
		Reporter.log("I am main2",true);
		fail();
	}
	@Test(priority=2,dependsOnMethods="main2")
	public void main3() {
		Reporter.log("I am main3",true);
		
	}
	
	
		
	
	
	

}

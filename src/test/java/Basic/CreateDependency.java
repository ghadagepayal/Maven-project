package Basic;

import static org.testng.Assert.fail;

import org.testng.annotations.Test;

class CreateDependency {
	@Test(priority=0)
	public void register() {
		fail("defect in register");
		System.out.println("I am Register");
	}
	@Test(priority=1,dependsOnMethods="register")
	public void login() {
		System.out.println("I am Login");
	}
	@Test(priority=2,dependsOnMethods= {"register","login"})
      public void HomePage() {
	System.out.println("I am homepage");
	

		
	
		
		
	}

	
		// TODO Auto-generated method stub

	}



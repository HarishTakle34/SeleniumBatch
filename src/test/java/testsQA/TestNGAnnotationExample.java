package testsQA;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/*
 * @BeforeSuite- Exceutes before all tests in the suite (1)
 * @AfterSuite- Exceutes after all the tests in the suite(9)
 * @BeforeTest- Exceute before any test method in the <test> tag(2) 
 * @After Test- Execute after all test methods in the >test>(8)
 * @BeforeClass - Exceute before the first method in the current class(3)
 * @AfterClass-Execute after all methods in the current class(7)
 * @BeforeMethod - Execute before each test method(4)
 * @AfterMethod- Exceute after each test method(6)
 * @Test- marks a method as a test cases(5)
 */

public class TestNGAnnotationExample {
	
	@BeforeSuite
	public void beforesuite()
	{
		System.out.println("Before suite: setup system properties");
	}
	
	@AfterSuite
	public void aftersuite()
	{
		System.out.println("After suite: Generate Reports");
	}
	
	@BeforeTest
	public void beforetest()
	{
		System.out.println("Before Test- open Browser");
	}
	
	@AfterTest
	public void aftertest()
	{
		System.out.println("After Test- close Browser");
	}
	
	@BeforeClass
	public void beforeClass()
	{
		System.out.println("Before class- Login to application");
	}
	
	

	@AfterClass
	public void afterClass()
	{
		System.out.println("After class- Logout to application");
	}
	
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Before Method: Navigate to the home Page");
	}
	
	
    @AfterMethod
	public void afterMethod()
	{
		System.out.println("After Method: clean up data");
	}
    
    @Test(priority=1)
    public void Addcustomerdetails()
    {
    	System.out.println("Add the customer details");
    }
    
    
    @Test(priority=3)
    public void DashboardList()
    {
    	System.out.println("view dashboard");
    }
    
    @Test(priority=2)
    public void UserDetails()
    {
    	System.out.println("Add the User details");
    }
  
   

}

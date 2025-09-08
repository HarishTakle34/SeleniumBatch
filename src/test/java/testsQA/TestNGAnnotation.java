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

public class TestNGAnnotation {
	
	
	//Sequence of our annotation execution
	//BS--->BT--->BC--->BM--->TEST--->AM--->AC---->AT--->AS
	/*RemoteTestNG] detected TestNG version 7.4.0
	BS---Connecting with DB (1)
	BT---Create User  (2)
	BC---Launch Browser (3)
	BM--- logintoApp (4)
	add to the cart test (5)
	logout(6)
	BM--- logintoApp(7)
	Checkout the test(8)
	logout(9)
	BM--- logintoApp(10)
	search for the test(11)
	logout(12)
	close the browser(13)
	Delete User(14)
	Disconnect DB(15)
     */
	@BeforeSuite
	public void connectWithDB()
	{
		System.out.println("BS---Connecting with DB");
	}
	
	@BeforeTest
	public void createUser()
	{
		System.out.println("BT---Create User");
	}
	
	@BeforeClass
	public void launchBrowser()
	{
		System.out.println("BC---Launch Browser");
	}
	
	@BeforeMethod
	public void logintoApp()
	{
		System.out.println("BM--- logintoApp");
	}
	
	@Test
	public void searchTest()
	{
		System.out.println("search for the test");
	}
	
	@Test
	public void addToCart()
	{
		System.out.println("add to the cart test");
	}
	
	@Test
	public void checkOutTest()
	{
		System.out.println("Checkout the test");
	}
	
	@AfterMethod
	public void logout()
	{
		System.out.println("logout");
	}
	
	@AfterClass
	public void closeBrowser()
	{
		System.out.println("close the browser");
	}
	
	@AfterTest
	public void deleteUser()
	{
		System.out.println("Delete User");
	}
	
	@AfterSuite
	public void disconnectwithDB()
	{
		System.out.println("Disconnect DB");
	}
}

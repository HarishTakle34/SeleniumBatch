package testsQA;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class OrangeHRMTest {
	
	protected WebDriver driver;
	
	
	@BeforeTest()
	public void setup()
	{
		driver = new ChromeDriver();
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
	}
	
	
	//Assertions are basically used to validate the actual output  of the test against the expected output
	//1.Soft Assertion
	//2.Hard Assertion
	
	/*
	 * @Test public void isOrangeHRMLogoIsVisibleTest() { boolean flag=
	 * driver.findElement(By.xpath("//img[@alt='company-branding']")).isDisplayed();
	 * Assert.assertEquals(flag, true); }
	 */
	
	@Test(priority=0)
	public void OrangeTitleTest()
	{
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "OrangeHRM");
	}
	
	
	@Test(priority=-2)
	public void isOrangeURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("orange"));
	}
	
	@Test
	public void atest()
	{
		System.out.println("atest");
	}
	
	@Test
	public void btest()
	{
		System.out.println("btest");
	}
	
	@AfterTest()
	public void tearDown()
	{
	driver.quit();	
	}

}

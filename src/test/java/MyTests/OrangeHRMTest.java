package MyTests;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OrangeHRMTest extends BaseTest{
	 	
	@Test
	public void OrangeTitleTest()
	{
		
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "OrangeHRM");
	}
	
	
	@Test
	public void isOrangeURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("orange"));
	}
	
	
	
	

}

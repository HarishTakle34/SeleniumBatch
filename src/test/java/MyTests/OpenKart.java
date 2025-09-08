package MyTests;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class OpenKart extends BaseTest{
	 	
	@Test
	public void OpenKartTitleTest()
	{
		
		String actualTitle=driver.getTitle();
		System.out.println(actualTitle);
		Assert.assertEquals(actualTitle, "Account Login");
	}
	
	
	@Test
	public void isOpenKartURLTest()
	{
		String actualURL=driver.getCurrentUrl();
		System.out.println(actualURL);
		Assert.assertTrue(actualURL.contains("My Account"));
	}
	
	
	
	

}

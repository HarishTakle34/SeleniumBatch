package WaitConcepts;

import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CustomWait {
   static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		
		By forgotpassword = By.linkText("Forgot password?");
		
		retryingElement(forgotpassword, 20);
	}
	
	public static  WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	
	public static WebElement retryingElement(By locator, int timeout)
	{
		WebElement element = null;
		int attempts =0;
		
		while(attempts < timeout)
		{
			try {
				element = getElement(locator);
				System.out.println("Element is found........." + locator);
				break;
				
			} catch(NoSuchElementException e) {
				System.out.println("Element not found......" + locator);
				try {
					Thread.sleep(500);//polling time
				} catch (InterruptedException e1) {
					// TODO Auto-generated catch block
					e1.printStackTrace();
				}
			}
			attempts++;
		}
		
		if(element == null)
		{
			System.out.println("element is not found.. tried for " + timeout + "times "
		+ "with the interrval " +  500 + "milli seconds" );
		}
		
		return element;
	}
	

}

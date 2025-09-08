package WaitConcepts;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * @author hp
 *
 */
/**
 * @author hp
 *
 */
/**
 * @author hp
 *
 */
/**
 * @author hp
 *
 */
public class ExplicitlyWaitConcept {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Explicit wait: 
		//Concept of dynamic wait for the specific element/non web element
		//on the basis of some expected condition
		
		//wait(I) until(); <-----Fluent wait (Class)(Parent class) until(){} + other methods  <---- WebDriver wait (Class) (Child class)		

		 driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		By emailid= By.name("Email");
		By password= By.name("Password");
		By loginbutton= By.xpath("//input[@value='Log in']");
		By register= By.name("Register");
		
	//	WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
	//	WebElement email_ele= wait.until(ExpectedConditions.presenceOfElementLocated(emailid));
	//	email_ele.sendKeys("Admin");
		
		//10 sec:
		//2 secs:
		//8 secs: Ignored
		
		//after secs also elso is not present: Time out Expection + Nosuch element exception
		//driver.findElement(password).sendKeys("admin123");
		//driver.findElement(loginbutton).click();
		
		doSendKeys(emailid, "Admin", 10);
		doSendKeys(password, "admin123", 5);
		doClick(loginbutton, 5);
		doClick(register, 2);
		
	}

	
	//An expectation for checking that an element is present on the DOM of a page. 
	//This does not necessarily mean that the element is visible.
	public static WebElement waitforPresenceOfElement(By locator,int timeout)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		
	}
	
	//It will check if the element is present in the DOM or not
	public static List<WebElement> waitforPresenceOfElements(By locator,int timeout)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		
	}
	
	
	//*** Visibility of Element*****//
	
//An expectation for checking that an element is present on the DOM of a page and visible.
//Visibility means that the element is not only displayed but also has a height and width that is greater than 0.
	public static WebElement waitforVisibilityOfElement(By locator,int timeOut)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	
	//to fetch or to dispaly all the elements in the UI
	public static List<WebElement> waitforVisibilityOfElements(By locator,int timeOut)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeOut));
	    return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		
	}
	
	
	
	/**
	 * 
	 * @param locator
	 * @param timeOut
	 */
public static void doClick(By locator,int timeOut)
	{
		waitforPresenceOfElement(locator, timeOut).click();
	}
	
	public static void doSendKeys(By locator, String value, int timeOut)
	{
		waitforPresenceOfElement(locator, timeOut).sendKeys(value);
	}
	
	
}

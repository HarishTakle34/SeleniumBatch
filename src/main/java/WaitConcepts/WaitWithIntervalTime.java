package WaitConcepts;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitWithIntervalTime {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	
		
		By emailid= By.name("username");
		By password= By.name("password");
		By loginbutton= By.xpath("//button[@type='submit']");
		
		By OrangeHRMLink = By.linkText("OrangeHRM, Inc");
		
		//Explicit wait
		
		//By default the pollingperiod is 0.5 milliseconds
		//WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(10));
		//wait.until(ExpectedConditions.visibilityOfElementLocated(emailid)).sendKeys("Admin");
		
		//10/2= 5 times (check whether the element is visible)
		
		
		/*
		 * WebDriverWait wait1= new WebDriverWait(driver, Duration.ofSeconds(10),
		 * Duration.ofSeconds(2));
		 * wait1.until(ExpectedConditions.visibilityOfElementLocated(emailid)).sendKeys(
		 * "Admin");
		 * wait1.until(ExpectedConditions.visibilityOfElementLocated(OrangeHRMLink)).
		 * click();
		 */
		
		waitforVisibilityOfElement(emailid, 10, 5).sendKeys("Admin");
		doSendKeys(password, 10, 5, "admin123");
		doClick(loginbutton, 10, 5);
		
	}

	public static WebElement waitforVisibilityOfElement(By locator, int timeout,int intervaltime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofSeconds(intervaltime));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	public static void doSendKeys(By locator,int timeout,int intervaltime, String value)
	{
		waitforVisibilityOfElement(locator, timeout, intervaltime).sendKeys(value);
	}
	
	public static void doClick(By locator, int timeout, int intervaltime) {
	  waitforVisibilityOfElement(locator, timeout, intervaltime).click();
	}
}

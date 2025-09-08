package WaitConcepts;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FluentWaitConcept {
	static WebDriver driver;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//wait(I) until(); <-----Fluent wait (Class)(Parent class) until(){} + other methods 
		//<---- WebDriver wait (Class) (Child class)		
		
		
		//difference: 
		//Fluent Wait :
		//1.Generic wait class
		//2.You can customize it(Thread.sleep(2000);
		//3.More complex but flexible;(Simplicity)
		//4.Customize the exception
		//5.Advanced custom waiting needed
		//6.Fully customizable(Custom messages)
		
		
		//WebDriverwait:
		//1.Subclass of the FluentWait
		//2.Fixed(By default 500 ms)- polling Interval
		//3.Easy to use(simplicity)
		//4.Exception ignored - predefined
		//5.Most common wait scenarios
		//6.Limited(custom messages)
		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		//System.out.println(driver.getTitle());
	
		
		By emailid= By.name("Email");
		By password= By.name("password");
		By loginbutton= By.xpath("//button[@type='submit']");
		
		/*
		 * Wait<WebDriver> wait= new FluentWait<WebDriver>(driver)
		 * .withTimeout(Duration.ofSeconds(10)) .pollingEvery(Duration.ofSeconds(2))
		 * .withMessage("---- time out is done...element is not found")
		 * .ignoring(NoSuchElementException.class);
		 * 
		 * wait.until(ExpectedConditions.visibilityOfElementLocated(emailid)).sendKeys(
		 * "admin");
		 */
		
		WebDriverWait wait= (WebDriverWait) new WebDriverWait(driver,Duration.ofSeconds(15))
				            .pollingEvery(Duration.ofSeconds(2))
				            .withMessage("time out is done")
				            .ignoring(NoSuchElementException.class);
	
		
		
		waitforElementwithFluentWait(emailid, 10, 2).sendKeys("admin");
		
	}
	
	public static WebElement waitforElementwithFluentWait(By locator, int timeout, int intervalwait)
	{
		
		Wait<WebDriver> wait= new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofSeconds(intervalwait))
                .withMessage("---- time out is done...element is not found")
                .ignoring(NoSuchElementException.class);

      return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
		
	}
	
	
	public void waitforFramewithFluentWait(By FrameIDName, int timeout, int intervalwait)
	{
		
		Wait<WebDriver> wait= new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofSeconds(intervalwait))
                .withMessage("---- time out is done...frame is not found")
                .ignoring(NoSuchFrameException.class);

       wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(FrameIDName));
		
	}
	
	
	public Alert waitforJSAlertwithFluentWait(int timeout, int intervalwait)
	{
		
		Wait<WebDriver> wait= new FluentWait<WebDriver>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofSeconds(intervalwait))
                .withMessage("---- time out is done...frame is not found")
                .ignoring(NoAlertPresentException.class);

     return wait.until(ExpectedConditions.alertIsPresent());
		
	}
	
	
	
	

}

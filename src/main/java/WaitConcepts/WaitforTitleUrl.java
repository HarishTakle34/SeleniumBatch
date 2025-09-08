package WaitConcepts;

import java.time.Duration;
import java.util.concurrent.TimeoutException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitforTitleUrl {
 
	static WebDriver driver;
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/login");
		//System.out.println(driver.getTitle());
	
		
		By emailid= By.name("username");
		By password= By.name("password");
		By loginbutton= By.xpath("//button[@type='submit']");
		
		//By OrangeHRMLink = By.linkText("OrangeHRM, Inc");
		By registerbutton= By.xpath("//input[@value='Register']");
		driver.findElement(registerbutton).click();
		
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * if(wait.until(ExpectedConditions.titleContains("Human"))) {
		 * System.out.println(driver.getTitle()); } else {
		 * System.out.println("title value is not present"); }
		 */
		
		String title=waitforTitleContains("Demo", 10);
		System.out.println(title);
		System.out.println("******************");
		String title1= waitforTitleIs("Demo Web Shop. Register", 10);
		System.out.println(title1);
		
	      String urlcontains= waitforUrlContains("demowebshop", 10);
	      System.out.println(urlcontains);
	}
	//An expectation for checking that the title contains a case-sensitive substring
	public static String waitforTitleContains(String titlecontains, int timeout)
	{
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		 try {
		 if(wait.until(ExpectedConditions.titleContains(titlecontains)))
		 {
			 return driver.getTitle(); 
		 }
		 }catch(Exception e) {
		 System.out.println(titlecontains+ "title value is not present"); 
		 e.printStackTrace();
		
	}
		 return null; 
	}
	
	//An expectation for checking the title of a page.
	public static String waitforTitleIs(String title, int timeout)
	{
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		 try {
		 if(wait.until(ExpectedConditions.titleIs(title)))
		 {
			 return driver.getTitle(); 
		 }
		 }catch(Exception e) {
		 System.out.println(title + "title value is not present"); 
		 e.printStackTrace();
		
	}
		 return null; 
	}
	
	
	
	public static String waitforURLToBe(String url, int timeout)
	{
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		 try {
		 if(wait.until(ExpectedConditions.urlToBe(url)))
		 {
			 return driver.getCurrentUrl(); 
		 }
		 }catch(Exception e) {
		 System.out.println(url+ "title value is not present"); 
		 e.printStackTrace();
		
	}
		 return null; 
	}

	
	public static String waitforUrlContains(String urlcontains, int timeout)
	{
		
		 WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		 try {
		 if(wait.until(ExpectedConditions.urlContains(urlcontains)))
		 {
			 return driver.getCurrentUrl(); 
		 }
		 }catch(Exception e) {
		 System.out.println(urlcontains+ "url value is not present"); 
		 e.printStackTrace();
		
	}
		 return null; 
	}
}

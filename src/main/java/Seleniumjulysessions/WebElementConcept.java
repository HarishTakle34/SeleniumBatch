package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementConcept {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		
		//Webelement:
		//Create the webElement +perform the actions(click,sendkeys,getText,isDisplayed)
		
	    driver = new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		//DOM: Document Object Model: HTML Code
		//driver.findElement(By.name("username")).sendKeys("Admin");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//1st:
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.name("password")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[text()=' Login ']")).click();

		//2nd:Create a webElement:
		//WebElement emailID =driver.findElement(By.name("username"));
		//WebElement password = driver.findElement(By.name("password"));
		
		//emailID.sendKeys("Admin");
		//password.sendKeys("admin123");
		
		
		//3rd: By Locator 
		//By eID= By.name("username");
		//By pID = By.name("password");
		
		//WebElement emailID1= driver.findElement(eID);
		//WebElement passID= driver.findElement(pID);
		
		//emailID1.sendKeys("Admin");
		//passID.sendKeys("admin123");
		
		
		//4th:By Locator + generic method
		//By eID1= By.name("username");
		//By pID1 = By.name("password");
		By loginbutton= By.xpath("//input[@name='username']");
		
		//getElement(eID1).sendKeys("Admin");
		//getElement(pID1).sendKeys("admin123");
		doClick(loginbutton);
		
		
		
		
	
		//5th: By Locator +generic method + actions 
		//By eID2= By.name("username");
		//By pID2 = By.name("password");
		
		//doSendKeys(eID2,"Admin");
		//doSendKeys(pID2,"admin123");
		
		//6th: By locator + generic method + actions in another element util class
		//By eID3 = By.name("username");
		//By pID3 = By.name("password");
	
		//ElementUtil eleUtil = new ElementUtil(driver);
		//eleUtil.doSendKeys(eID3, "Admin");
		//eleUtil.doSendKeys(pID3, "admin123");
		
		
		//7th. Browserutil(class) + ElementUtil(class)
		
		//8th: POM + Framework
	}

	public static void doClick(By locator)
	{
		getElement(locator).click();
	}
	
	public static void doSendKeys(By locator, String value)
	{
		getElement(locator).sendKeys(value);
	}
	
	
	public static WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	
	
}

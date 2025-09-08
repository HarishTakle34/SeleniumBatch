package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FacebookLocatorClass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

	WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.facebook.com/");
	
	//Maximize the browser window
	driver.manage().window().maximize();
	
	String facebookTitle= driver.getTitle();
	System.out.println("Facebook title " + facebookTitle);
	driver.navigate().forward();
	driver.navigate().back();
	driver.navigate().refresh();
	driver.manage().window().fullscreen();
	
	/**
	 * Locator:
	 * 1.ID (faster)
	 * 2.Name 
	 * 3.Class (Not unique)
	 * 4.tagname
	 * 5.Linktext
	 * 6.Partial link text
	 * 7.Xpath
	 * 8.CSS selector
	 * 
	 */
	
	//Locators:
	//1.ID - Faster than all the locators
	//2.Name: Locate elements using the name attribute
	//3.Class: Locate the element using the class attribute (always Not unique)
	//4.Tagname: Locate the elements by their tags HTML name(input,button,a,href,spam,div)
	//5.Link Text:  Locate hyperlink(<a>)by exact visible text.
	//6.Partial Link Text: Locate hyperlink by partial match of the visible test
	//7.Xpath: Locate element using Xpath expressions(Absolute and relative)
	//8.Css selector " Powerfull and faster than xpath - selector.name/div
	
	//1.ID - Faster than all the locators
	//driver.findElement(By.id("email")).sendKeys("harish.takle24@gmail.com");
	//driver.findElement(By.id("pass")).sendKeys("Harish@1234");
	
	
	//2.Name: Locate elements using the name attribute
	
	//driver.findElement(By.name("email")).sendKeys("harish.takle24@gmail.com");
	//driver.findElement(By.name("pass")).sendKeys("Harish@1234");
	
	
	//3.Class: Locate the element using the class attribute (always Not unique)
	//driver.findElement(By.className("inputtext_55r1_6luy")).sendKeys("harish.takle24@gmail.com");
	//driver.findElement(By.className("inputtext_55r1_6luy_9npi")).sendKeys("Harish@1234");
	
	
	//4.Tagname: Locate the elements by their tags HTML name(input,button,a,href,spam,div)
	//driver.findElement(By.tagName("input")).sendKeys("harish.takle24@gmail.com");
	//driver.findElement(By.tagName("input")).sendKeys("Harish@1234");
	
	
	/*
	 * //5.Link Text: Locate hyperlink(<a>)by exact visible text.
	 * driver.findElement(By.linkText("Forgotten password?")).click(); String
	 * forgotpassword =driver.getTitle(); System.out.println(forgotpassword);
	 * driver.navigate().back(); driver.navigate().refresh();
	 * System.out.println("Facebook title " + facebookTitle);
	 */
	
	
	//6.Partial Link Text: Locate hyperlink by partial match of the visible test
		driver.findElement(By.partialLinkText("Forgotten")).click();
		String forgotpassword =driver.getTitle();
		System.out.println(forgotpassword);
		driver.findElement(By.id("identify_email")).sendKeys("9449031581");
		driver.findElement(By.xpath("//button[@name='did_submit']")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		driver.navigate().refresh();
		System.out.println("Facebook title " + facebookTitle);
		
		
	//7.Xpath: Locate element using Xpath expressions(Absolute and relative)
		//tagname[@attribute="value"]
		
		driver.findElement(By.xpath("//input[@id='email']")).sendKeys("harish.takle24@gmail.com");
		driver.findElement(By.xpath("//input[@name='pass']")).sendKeys("harish1234");
		
		
	//8. Css selector: Locate eleemnt using css sleector rule
		//driver.findElement(By.cssSelector("a[href='/Create new account']")).click();
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		
		driver.quit();
		
		
		
		
	
	
	}

}

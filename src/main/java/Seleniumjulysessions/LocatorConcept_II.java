package Seleniumjulysessions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorConcept_II {
	
	static WebDriver driver;

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		 driver = new ChromeDriver();
		driver.get("https://practicetestautomation.com/practice-test-login/"); //not overloaded method
		//driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);
		driver.manage().window().maximize();
		
		//driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login"); //overloaded method
		
	//1.ID:It is an unique attribute	
		//driver.findElement(By.xpath("//inpupt[@name='username']")).sendKeys("Admin");
		//driver.findElement(By.xpath("//inpupt[@name='password']")).sendKeys("admin123");
		
	//2.name: is an attribute:Can be duplicate	
		//driver.findElement(By.name("username")).sendKeys("Admin");
		//driver.findElement(By.name("password")).sendKeys("admin123");
		
		
	//3.classname: is an attribute and can hold duplicate class names:
		//driver.findElement(By.className("oxd-input oxd-input--active")).sendKeys("Admin");
		//c1
		//c1,c2,c....cn
	
	//4.Xpath: not an attribute. Address of the element in the HTML /DOM
		//driver.findElement(By.xpath("//inpupt[@name='username']")).sendKeys("Admin");
		//driver.findElement(By.xpath("//inpupt[@name='password']")).sendKeys("admin123");
		//driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		//getElement = driver.findElement(By.id)
		//dosendkeys= getelelement(driver.findElement(by.id).sendkeys("")=string(value)
		//GetElement=driver.findElement(by.id).click();

		
		
		/*
		 * By username = By.xpath("//input[@id='username']"); By
		 * password=By.xpath("//input[@id='password']"); By
		 * loginbutton=By.xpath("//button[@id='submit']");
		 * 
		 * doSendKeys(username, "student"); Thread.sleep(2000);
		 * doSendKeys(password,"Password123"); Thread.sleep(2000); doClick(loginbutton);
		 */
		  //(#): id, (.):name,class
		
		//5.Css Selector
		/*
		 * driver.findElement(By.cssSelector("#username")).sendKeys("student");
		 * driver.findElement(By.cssSelector("#password")).sendKeys("Password123");
		 * driver.findElement(By.cssSelector("#submit")).click();
		 * driver.findElement(By.xpath("//a[text()='Log out']")).click();
		 */
		
		/*
		 * By username = By.cssSelector("#username"); By password =
		 * By.cssSelector("#password"); By loginbutton=By.cssSelector("#submit"); By
		 * logout = By.xpath("//a[text()='Log out']");
		 * 
		 * 
		 * doSendKeys(username,"student"); doSendKeys(password,"Password123");
		 * doClick(loginbutton); doClick(logout);
		 */
		 

		//6.Link Text: Only for links and its not an attribute, this is the text of the link
		//html: <a> anchor tag
		//driver.findElement(By.linkText("Log out")).click();
		//By logoutlink= By.linkText("Log out");
		//doClick(logoutlink);
		
		//7.Partial link text: only for links //forgot password
		//driver.findElement(By.partialLinkText("Log")).click();
		
		//8.Tagname
		String header = driver.findElement(By.tagName("h2")).getText();
		System.out.println(header);
		
		By header1=By.tagName("h2");
		
		String headervalue = DoElementGetText(header1);
		if(headervalue.equals("login"))
		{
			System.out.println("Header is correct-- PASS");
		}
		else 
		{
			System.out.println("FAIL");
		}
		
		
	}
	
	public static String DoElementGetText(By locator)
	{
		return GetElement(locator).getText();
	}
	
	public static void doClick(By locator)
	{
		GetElement(locator).click();
	}
	
	public static void doSendKeys(By locator, String value)
	{
		GetElement(locator).sendKeys(value);
	}
	
     public static WebElement GetElement(By locator)
     {
    	return driver.findElement(locator);
     }
}

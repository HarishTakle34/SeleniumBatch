package Seleniumjulysessions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MovetoElementConcept {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		//Action class: 
		//User actions: mouse and keyword
		
		 driver = new ChromeDriver();
		driver.get("http://mrbool.com/search/");
		driver.manage().window().maximize();
		
	/*	Actions act = new Actions(driver);
		By ParentMenu= By.cssSelector("a.menulink");
		
	WebElement parentmenuelement=	driver.findElement(ParentMenu);
	
	act.moveToElement(parentmenuelement).build().perform();
	Thread.sleep(1000);
	driver.findElement(By.linkText("ARTICLES")).click();
	*/
	
	//act.a1.a2.a3.a4.build().perform();
	
	//act.a1.build().perform(); - valid
	//act.a1.perform(); - valid
	//act.a1.build(); - Invalid
	
	
	
	//driver.quit();
	
	By ParentMenu= By.cssSelector("a.menulink");
	By ChildMenu= By.linkText("ARTICLES");
	
	parentchildMenu(ParentMenu, ChildMenu);
	
	driver.quit();
	
	}

	public static WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	
	public static void parentchildMenu(By parentMenulocator, By childMenulocator) throws InterruptedException
	{
		Actions act = new Actions(driver);
		act.moveToElement(getElement(parentMenulocator)).build().perform();
		Thread.sleep(2000);
		driver.findElement(childMenulocator).click();
	}
}

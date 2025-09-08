package Seleniumjulysessions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.util.Set;

public class WindowHandlesFunctions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		
		//Set the global implicit wait
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		
		//Store the parent window handle
		String parentWindow= driver.getWindowHandle();
		System.out.println("Parent window handles: "+ parentWindow);
		
		
		//Open a new window
		driver.findElement(By.id("newWindowBtn")).click();
		
		
		//Switch to the child window
		switchToChildWindow(driver, parentWindow);
		driver.findElement(By.id("firstName")).sendKeys("harish");
		Thread.sleep(2000);
		
		//close the child window
		driver.close();
		
		driver.switchTo().window(parentWindow);
		driver.findElement(By.id("name")).sendKeys("parent window");
		Thread.sleep(2000);
		
		//close the parent window
				driver.quit();
		
 
	}

	
	/*
	 * Switching webdriver window from parent to child browser
	 * @param driver WebDriver driver
	 * @param ParentWindowHandles: this will handle to the parent window
	 */
	public static void switchToChildWindow(WebDriver driver, String ParentWindowHandle)
	{
		Set<String> allWindowsHandles= driver.getWindowHandles();
		
		for(String handle:allWindowsHandles)
		{
			if(!handle.equals(ParentWindowHandle))
			{
				driver.switchTo().window(handle);
				System.out.println("Switch to child windows"+ handle);
				break;
			}
		}
	}
}

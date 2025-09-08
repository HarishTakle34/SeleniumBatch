package Seleniumjulysessions;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Windowshandles {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		/*
		 * Set windows
		 * 1.Window handle - present window or the parent window
		 * 2.Get window handles - going to the child window or the child pages Set<String> = unique
		 */

		WebDriver driver = new ChromeDriver();
		//Set implicit wait globally
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
		driver.get("https://www.hyrtutorials.com/p/window-handles-practice.html");
		driver.manage().window().maximize();
		
		//Parent window
		String parentwindowhandle=driver.getWindowHandle();
		System.out.println("Printing the parent window"+parentwindowhandle);
		driver.findElement(By.id("newWindowBtn")).click();
		
		//Move to the child window
		Set<String> allWindowsHandles=driver.getWindowHandles();
		
		for(String handle:allWindowsHandles)
		{
			if(!handle.equals(parentwindowhandle)){
				Thread.sleep(4000);
				driver.switchTo().window(handle);
				driver.findElement(By.id("firstName")).sendKeys("harish");
				Thread.sleep(4000);
				driver.close();
				
			}
		}
		
		driver.switchTo().window(parentwindowhandle);
		driver.findElement(By.id("name")).sendKeys("My Notes");
		Thread.sleep(2000);
		driver.quit();
		
	}

}

package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Iframes {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//IFrames:
		//1.Switch to iframe by index value (0)
		//2.Switch to iframe by Name or ID
		//3.Switch to iframe by Webelement
		//4.Switch to Parent frame();
		//Switch to main page defaultcontent();
		
		//Expection: Nosuch element Exception
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/frames");
		Thread.sleep(1000);
		//Switch by index
		//driver.switchTo().frame(0);
		
		//Frame-1
		//Switch by name or ID
		//driver.switchTo().frame("frame1");
		
		//Webelement way:
		WebElement frame=driver.findElement(By.id("frame1"));
		
		driver.switchTo().frame(frame);
		//
		String text=driver.findElement(By.tagName("h1")).getText();
		System.out.println("frame1"+text);
		
		driver.switchTo().parentFrame();
		
		
		
		
		
		
		//Frame -2
		
		//driver.switchTo().frame("frame2");
		
		WebElement frame2= driver.findElement(By.id("frame2"));
		driver.switchTo().frame(frame2);
		String text1=driver.findElement(By.tagName("h1")).getText();
		System.out.println("frame2" +text1);
		System.out.println("*****FRAME2**********");
		
		//driver.switchTo().parentFrame();
		
		driver.switchTo().defaultContent();
		
		
		
		
		
		
		
		
		
		
		

	}

}

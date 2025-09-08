package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SearchFunctionality {

	public static void main(String[] args) throws InterruptedException
	{
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demowebshop.tricentis.com/login");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Books");
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("(//input[@type='submit'])[1]")).click();
		
		Thread.sleep(2000);
		
		driver.quit();		
	}
}

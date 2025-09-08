package Seleniumjulysessions;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ActionsScrolling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/");
		driver.findElement(By.xpath("//button[contains(text(),'Continue shopping')]")).click();
		driver.manage().window().maximize();
		
		//Selenium 4.X
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(3000);
		act.sendKeys(Keys.PAGE_UP).perform();
		Thread.sleep(3000);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		Thread.sleep(3000);
		
		//act.sendKeys(Keys.END).perform();
		
		
		//scroll to the respective element:
		act.scrollToElement(driver.findElement(By.linkText("Help")))
		.click(driver.findElement(By.linkText("Help"))).perform();
		Thread.sleep(2000);
		
		//refresh the page
		//driver.navigate().refresh();
		//ctrl+F5
		act.keyDown(Keys.CONTROL).sendKeys(Keys.F5).keyUp(Keys.CONTROL).build().perform();
	}

}

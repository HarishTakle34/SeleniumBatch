package Seleniumjulysessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebPaginationII {

	

		static WebDriver driver;

		public static void main(String[] args) throws InterruptedException {

			driver = new ChromeDriver();
			driver.get("https://selectorshub.com/xpath-practice-page/");
			
			Thread.sleep(5000);

			// Scroll to the table section
			WebElement header = driver.findElement(By.xpath("//h2[@id='tablepress-1-name']"));
			//WebElement header = driver.findElement(By.xpath("//h2[text()='System Distribution Details']"));
			Actions action = new Actions(driver);
			action.moveToElement(header).perform();

			// Scroll down using JS if needed
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("window.scrollBy(500,500);");
			
			driver.manage().window().maximize();
			
			
				while(true)
				{
				// Check if the country exists on this page
				if (driver.findElements(By.xpath("//td[text()='Denmark']")).size() > 0) {
					
					//scrollToElement(driver, denmark);
					selectCountry("Denmark");
					break;
				}
				
				
				  else {
				    
				  WebElement pageButton = driver.findElement(By.xpath("//button[@class='dt-paging-button current']"));
				  pageButton.click();
				  Thread.sleep(4000); 
				  driver.quit();
				  }
				 
		

				
	}
}


		// Scroll helper
		public static void scrollToElement(WebDriver driver, WebElement element) {
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		}

		// Country selection logic
		public static void selectCountry(String countryName) {
			driver.findElement(By.xpath("//td[text()='" + countryName + "']/preceding-sibling::td/input[@type='checkbox']")).click();
		}

}

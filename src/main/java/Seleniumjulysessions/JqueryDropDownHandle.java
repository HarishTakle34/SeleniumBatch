package Seleniumjulysessions;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class JqueryDropDownHandle {
	
	//

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
  
		driver = new ChromeDriver();
		driver.get("https://jqueryui.com/selectmenu/");
		driver.manage().window().maximize();
		
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		
		driver.findElement(By.cssSelector("span#speed-button")).click();
		Thread.sleep(2000);
		
		List<WebElement> optionslist=driver.findElements(By.cssSelector("ul#speed-menu div"));
		System.out.println(optionslist.size());
		
		for(WebElement e:optionslist)
		{
			String text=e.getText();
			System.out.println(text);
			if(text.equals("Fast"))
			{
				e.click();
				break;
			}
		}
		
		driver.quit();

}
}
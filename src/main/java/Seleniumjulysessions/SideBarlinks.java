package Seleniumjulysessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class SideBarlinks {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://demowebshop.tricentis.com/login");
		
		By sidelink=By.xpath("//div[@class='listbox']//a");
		
		List<WebElement> sidelinks=driver.findElements(sidelink);
		System.out.println(sidelinks.size());
		
		for(WebElement e:sidelinks)
		{
		String text=e.getText();
		System.out.println(text);
		}
			
		
		
	}

}

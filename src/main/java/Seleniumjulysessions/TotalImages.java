package Seleniumjulysessions;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalImages {

	/*
	 * 1.Get the list of all the webelements
	 * 2.store the elements in List<Weblement>
	 * get the size of the list
	 * We need to add a for loop to getext and the attribute value linked with that image/link
	 * 
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/?affid=admitad&affExtParam1=202779&affExtParam2=93558f16ddded22c95af41f270fcddb2");
		
		List<WebElement> imageslist= driver.findElements(By.tagName("img"));
		
		System.out.println(imageslist.size());
		
		for(WebElement e:imageslist )
		{
			String altvalue=e.getAttribute("alt");
			String srcvalue=e.getAttribute("src");
			System.out.println(altvalue+ "====" +srcvalue);
		}
	}

}

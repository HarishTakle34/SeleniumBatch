package Seleniumjulysessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TotalLinks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//get the total links on the page
		//get the text of each link
		//Ignote the blank text links
		
		WebDriver driver = new ChromeDriver();
		driver.navigate().to("https://www.flipkart.com/?affid=admitad&affExtParam1=202779&affExtParam2=93558f16ddded22c95af41f270fcddb2");
		
		//findelement: to find a single element
		//findelements: to find multiple no of elements on the page
		
		List<WebElement> linklist= driver.findElements(By.tagName("a"));
		
		System.out.println("total links: " + linklist.size());
		
		/*
		 * for(int i=0;i<linktext.size();i++) { String text= linktext.get(i).getText();
		 * if(text.length()!=0) System.out.println(i+ ":" + text);//i value indicates
		 * that it will fetch the index value along with text value. }
		 */
		
		for(WebElement e:linklist )
		{
			String text= e.getText();
			if(text.length()!=0)
			{
				String hrefvalue= e.getAttribute("href");
				System.out.println(text+ "=======" +hrefvalue);
			}
		}
		
		driver.quit();
	}

}

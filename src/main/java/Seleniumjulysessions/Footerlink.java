package Seleniumjulysessions;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Footerlink {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.navigate().to("https://demowebshop.tricentis.com/login");
		
		By footerlinks=By.xpath("//div[@class='footer-menu-wrapper']//a");
		
		ElementUtil eleUtil= new ElementUtil(driver);
		int count = ElementUtil.getElementsCount(footerlinks);
		System.out.println(count);
		
		
	  List<String> actFootertextlink= ElementUtil.getElementsTextList(footerlinks);
	  System.out.println(actFootertextlink);
	  
		
		  List<String> expectedFooters=Arrays.asList("My account");
		  
		  if(actFootertextlink.containsAll(expectedFooters)) {
		  System.out.println("important footer links ----- PASS"); }
		 
		  
	
		
		
		
		
		
		//Getting the link from the footer section
		/*
		 * List<WebElement> Footerlinklist=driver.findElements(footerlinks);
		 * System.out.println(Footerlinklist.size());
		 * 
		 * for(WebElement e:Footerlinklist) { String text = e.getText();
		 * System.out.println(text); }
		 */
		  
		driver.quit();
		
	}

}

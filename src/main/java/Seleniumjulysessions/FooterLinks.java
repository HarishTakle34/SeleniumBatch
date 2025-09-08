package Seleniumjulysessions;

import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FooterLinks {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/login");
		//By footerxpathlink=By.xpath("//div[@class='footer-menu-wrapper']//a");
		//By leftmenu=By.className(".inactive");
		By leftmenu=By.xpath("//div[@class='listbox']//a");
		
		
		  //List<WebElement> footerlinks = driver.findElements(footerxpathlink);
		  List<WebElement> leftlist=  driver.findElements(leftmenu);
		 // System.out.println(footerlinks.size());
		  System.out.println(leftlist.size());
		  Thread.sleep(2000);
		 
		/*
		 * ElementUtil eleUtil = new ElementUtil(driver); int
		 * count=eleUtil.getElementsCount(footerxpathlink); System.out.println(count);
		 * 
		 * List<String> actfooterlink=eleUtil.getElementsTextList(footerxpathlink);
		 * 
		 * List<String> expectedfooter= Arrays.asList("About Us","return");
		 * if(actfooterlink.containsAll(expectedfooter)); {
		 * System.out.println("important footer link"); }
		 */
		
		
		/*
		 * for(WebElement e:footerlinks) { String linkstext=e.getText();
		 * System.out.println(linkstext); }
		 */
		  for(WebElement e:leftlist) {
			  String leftmenulist=e.getText(); 
			  System.out.println(leftmenulist); }
			
		driver.quit();
	}

}

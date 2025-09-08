package Seleniumjulysessions;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class FindElementsFunction {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		driver = new ChromeDriver();
		driver.get("https://www.flipkart.com/");
		
		By links = By.tagName("a");
		By images = By.tagName("img");

		//links
		int linkscount = getElementsCount(links);
		System.out.println("Linkcount + ----" +linkscount);
		
		//images
		int imagescount=getElementsCount(images);
		System.err.println("imagescount + ----" +imagescount);
		
		
		
		List<String> actualLinkTextlist= getElementsTextList(links);
		System.out.println(actualLinkTextlist);
		
		
		/*
		 * if(actualLinkTextlist.contains("Home & Kitchen")) {
		 * System.out.println("Home & Kitchen is -----PASS"); }
		 */ 
		
		
		List<String> hreflist= getElementAttributes(links,"href");
		for(String e:hreflist)
		{
			System.out.println(e);
		}
		
	}
	
	//Capture the text of all the link from the pages and return it in a List<String>
	public static List<String> getElementsTextList(By locator)
	{
		List<WebElement> eleList=getElements(locator);
		List<String> eleTextList = new ArrayList<String>(); //pc==0,vc=0;
		
		for(WebElement e: eleList)
		{
			String text = e.getText();
			
			if(text.length()!=0)
			{
				eleTextList.add(text);
			}
		}
		return eleTextList;
		
	}
	
	// capture specific attribute from the list:
	public static  List<String> getElementAttributes(By locator, String AttrName)
	{
		List<WebElement> elelist = getElements(locator);
		List<String> eleAttributeList= new ArrayList<String>();
		for(WebElement e: elelist)
		{
			String attrvalue= e.getAttribute(AttrName);
			eleAttributeList.add(attrvalue);
		}
		return eleAttributeList;
	}
	
	
	
	//Get element count
	public static int getElementsCount(By locator)
	{
		return getElements(locator).size();
	}
	
	//get the list of WebElements
	public static List<WebElement> getElements(By locator)
	{
		return driver.findElements(locator);
	}

}

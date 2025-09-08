package Seleniumjulysessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropdownOptions {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		By Country= By.id("Form_getForm_Country");
		
		//WebElement country_ele=driver.findElement(Country);
		/*
		 * Select select = new Select(country_ele); List<WebElement>
		 * countrylist=select.getOptions(); System.out.println(countrylist.size());
		 * 
		 * for(WebElement e: countrylist) { String text=e.getText();
		 * System.out.println(text);
		 * 
		 * if(text.equals("India")) { e.click(); break;
		 * 
		 * }
		 * 
		 * }
		 */
		
		  SelectDropDownOptions(Country,"India"); 
		  Thread.sleep(2000);
		  SelectDropDownOptions(Country,"Brazil"); 
		  Thread.sleep(2000);
		  SelectDropDownOptions(Country,"Iceland"); 
		 		  
			/*
			 * if(getDropDownOptions(Country).contains("India")) {
			 * System.out.println("India---PASS"); }
			 */
		
		  
		 int countrycount= getDropDownOptionscount(Country)-1;
		 if(countrycount==232)
		 {
			 System.out.println("PASS");
		 }
	
		
		
	}
	
	public static WebElement GetElement(By locator)
	{
		return driver.findElement(locator);
	}
	
	public static int getDropDownOptionscount(By locator)
	{
		Select select = new Select(GetElement(locator));
		return select.getOptions().size();
	}
	
	public static List<String> getDropDownOptions(By locator)
	{
		Select select = new Select(GetElement(locator));
		List<WebElement> OptionList=select.getOptions();
		List<String> OptionTextList = new ArrayList<String>();
		
		System.out.println(OptionList.size());
		
		for(WebElement e: OptionList)
		{
			String text=e.getText();
			OptionTextList.add(text);
			
		}	
		return OptionTextList;
	}
	
	public static void SelectDropDownOptions(By locator, String dropDownvalue)
	{
		Select select = new Select(GetElement(locator));
		List<WebElement> OptionList=select.getOptions();
		
		
		System.out.println(OptionList.size());
		
		for(WebElement e: OptionList)
		{
			String text=e.getText();
			System.out.println(text);
			if(text.equals(dropDownvalue))
			{
				e.click();
			}
			
		}	
		
	}

}

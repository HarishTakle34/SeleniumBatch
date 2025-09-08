package Seleniumjulysessions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SelectDropDownHandling {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//dropdown- html tag: <select>--<options>
		//Use Select Class - three methods(Visible text,index, and the value)
		//Single Selection 
		//Multiple Selection
		
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		By Country= By.id("Form_getForm_Country");
		
		doSelectDropDownByindex(Country,5);
		Thread.sleep(2000);
		doSelectDropDownByvisibletext(Country, "India");
		Thread.sleep(2000);
		doSelectDropDownByvalue(Country,"Afghanistan");
		
		/*
		 * WebElement country_ele=driver.findElement(Country);
		 * 
		 * System.out.println("*******COUNTRYLIST***************"); Select select = new
		 * Select(country_ele); select.selectByIndex(2);//Months,days,year
		 * Thread.sleep(2000); select.selectByVisibleText("Belgium");
		 * Thread.sleep(2000); select.selectByValue("India");
		 * 
		 * System.out.println("*******EMPLOYEE LIST***************"); By
		 * Employees=By.id("Form_getForm_NoOfEmployees"); WebElement
		 * employeelist=driver.findElement(Employees); Select select1= new
		 * Select(employeelist); select1.selectByIndex(2); Thread.sleep(2000);
		 * select1.selectByVisibleText("200 - 1,000"); Thread.sleep(2000);
		 * select1.selectByValue("11 - 50");
		 */
		
		
	}
	
	
     public  static WebElement getElement1(By locator)
     {
    	 return driver.findElement(locator);
     }
	
     public static void doSelectDropDownByindex(By locator,int index)
     {
    	 
    	Select select = new Select(getElement1(locator));
    	select.selectByIndex(index);
     }
     
     public static void doSelectDropDownByvisibletext(By locator,String visibleText)
     {
    	 
    	Select select = new Select(getElement1(locator));
    	select.selectByVisibleText(visibleText);
     }
     
     public static void doSelectDropDownByvalue(By locator,String value)
     {
    	 
    	Select select = new Select(getElement1(locator));
    	select.selectByValue(value);
     }
	
	
}

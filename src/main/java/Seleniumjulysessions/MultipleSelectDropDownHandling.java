package Seleniumjulysessions;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class MultipleSelectDropDownHandling {
	
	//Multiple dropdown: https://html.com/attributes/select-multiple/
	//Jquery dropdown: https://jqueryui.com/selectmenu/
	//Combo Dropdown tree: https://www.jqueryscript.net/demo/Drop-Down-Combo-Tree/

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
  
		driver = new ChromeDriver();
		driver.get("https://html.com/attributes/select-multiple/");
		driver.manage().window().maximize();
		
		//Select select = new Select(driver.findElement(By.xpath("//select")));
		
		/*
		 * if(select.isMultiple()) {
		 * System.out.println("Yes, this is the mulitple select"); Thread.sleep(2000);
		 * select.selectByVisibleText("American flamingo");
		 * select.selectByVisibleText("Greater flamingo");
		 * select.selectByVisibleText("Lesser flamingo"); }
		 * 
		 * Thread.sleep(2000); select.deselectByVisibleText("American flamingo");
		 * Thread.sleep(2000); select.selectByVisibleText("Chilean flamingo");
		 * Thread.sleep(2000); select.deselectAll();
		 */
		
		By dropDownLocator = By.xpath("//select");
		SelectDropDownMultipleValues(dropDownLocator, "all");
		
	}
	
	public static WebElement getElement(By locator)
	{
		return driver.findElement(locator);
	}
	
	public static boolean isDropDownMultiple(By locator)
	{
		Select select = new Select(getElement(locator));
		return select.isMultiple() ? true :false;
	}
	
	/*
	 * This method is used to select the values from the dropdown. It can select;
	 * 1.Single selection
	 * 2.Multiple selection
	 * 3.All selections" Please pass "all" is used  to select all the values
	 * @param locator
	 * @param values
	 */
	
	public static void SelectDropDownMultipleValues(By locator, String...values)
	{
		Select select = new Select(getElement(locator));
		
		if(isDropDownMultiple(locator))
			
		{
			if(values[0].equalsIgnoreCase("all")) {
				List<WebElement> optionList=driver.findElements(By.xpath("//select/option"));
			for(WebElement e: optionList)
			{
				e.click();
				String text= e.getText();
				System.out.println(text);
				e.click();
			}
			}
			else {
			for(String e:values)
			{
				select.selectByVisibleText(e);
			}
			}
		}
		
	}
	
	

}

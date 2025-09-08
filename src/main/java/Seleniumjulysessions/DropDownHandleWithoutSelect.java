package Seleniumjulysessions;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
public class DropDownHandleWithoutSelect {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		driver = new ChromeDriver();
		driver.get("https://www.orangehrm.com/en/book-a-free-demo");
		By country = By.cssSelector("select#Form_getForm_Country > Option");
		
		selectdropdownvalue(country,"India");

	}
	
	public static void selectdropdownvalue(By locator, String value)
	{
		List<WebElement> optionslist=driver.findElements(locator);
		System.out.println(optionslist.size());
		for(WebElement e:optionslist)
		{
			String text=e.getText();
			System.out.println(text);
			if(text.equals(value))
			{
				e.click();
				break;
			}
		}
		
		
	}

}

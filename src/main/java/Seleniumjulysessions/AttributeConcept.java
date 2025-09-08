package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AttributeConcept {

	static WebDriver driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		driver = new ChromeDriver();
		//driver.get("https://demowebshop.tricentis.com/login");
		driver.get("https://www.facebook.com/");
		/*
		 * By username= By.xpath("//input[@name='username']");
		 *  String placeholdervalue=driver.findElement(username).getAttribute("placeholder");
		 * System.out.println(placeholdervalue);
		 */
		//Webelement + perform actions(GetAttribute)
		
		/*
		 * By register= By.linkText("Register"); String hrefvalue =
		 * driver.findElement(register).getAttribute("href");
		 * System.out.println(hrefvalue);
		 */
		
		/*
		 * By emailid= By.className("name"); String
		 * emailid1=driver.findElement(emailid).getAttribute("class");
		 * System.out.println(emailid1);
		 */
		
		By EmailAddress = By.name("email");
		String emailaddvalue=driver.findElement(EmailAddress).getAttribute("placeholder");
		System.out.println(emailaddvalue);
		
		
		
		
	}

}

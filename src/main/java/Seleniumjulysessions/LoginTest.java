package Seleniumjulysessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		//Webelement:
		//Create an webelement + perform the actions (click,sendkeys,gettext)
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://demowebshop.tricentis.com/login");
		String email_id= "Email";
		String pass_id="Password";
		String login_xpath="//input[@class='button-1 login-button']";
		
		String Shoppingcart_linktext="Shopping cart";
		
		//Locatortype="id","xpath","class","name","linktext","partiallinktext","css","tagname".
		//Locatorvalue = "Email","password", "//input[@class='button-1 login-button']".
		//value="harish@gmail.com","Harry@1234"
		
		ElementUtil eleUtil = new ElementUtil(driver);
		eleUtil.doSendKeys("id", email_id, "rgs123@gmail.com");
		eleUtil.doSendKeys("id", pass_id, "rgs123");
		eleUtil.clickbutton("xpath", login_xpath);
		
		String shoppingcartvalue= eleUtil.DoElementGetText("linkText", Shoppingcart_linktext);
		System.out.println(shoppingcartvalue);
		
	}

}

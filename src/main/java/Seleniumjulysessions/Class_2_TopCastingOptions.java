package Seleniumjulysessions;

import org.openqa.selenium.SearchContext;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

public class Class_2_TopCastingOptions {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//Local Machine but only for the specific browser
		//1. ChromeDriver  driver = new ChromeDriver();
		
		//Valid+recommended: Local machine + cross browser
		//2. Webdriver driver = new Chromedriver();
		
		//Valid +Recommended
		//3.RemoteWebDriver driver = new ChromeDriver();
		
		//valid + recommended
		//4.SearchContext driver = new ChromeDriver();
		
		//Valid + recommended : to run tests on grid /remote machines /cloud.
		//5.WebDriver driver = new RemoteWebDriver(null, null, false)	
		
		//Valid + not recommended
		//6.ChromiumDriver driver = new Chromedriver();

	}

}

package Seleniumjulysessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

public class HeadlessBrowsers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Headbrowser browser testing:
		//no active browser window
		//no active UI
		//testing is being carried out behind the scene
		//faster than UI mode
		//but might not interact with complex application
		//When to use:
		//Ci - CD: Jenkins= AWS= Linux
		ChromeOptions co = new ChromeOptions();
		//co.addArguments("--headless");
		co.addArguments("--incognito");
		
		
		  WebDriver driver = new ChromeDriver(co);
		  driver.get("https://www.orangehrm.com/");
		  System.out.println(driver.getTitle());
		 
		
		/*
		 * FirefoxOptions fo = new FirefoxOptions(); fo.addArguments("--headless");
		 * 
		 * WebDriver driver = new FirefoxDriver(fo);
		 * driver.get("https://demowebshop.tricentis.com/login");
		 * System.out.println(driver.getTitle());
		 */
		
	}

}

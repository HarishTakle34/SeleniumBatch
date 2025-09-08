package Seleniumjulysessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * 
 * @author hp
 *BrowserUtil is having multiple generic methods to handle various methods
 */

public class BrowserUtil {

	private WebDriver driver;
	
	
	/**
	 * 
	 * @param browserName
	 * @return this returns the driver instance and we can call any browser
	 * If the browser doesn't exist will throw an error message
	 * It will create its custom exception
	 */
	
	public WebDriver launchBrowser(String browserName)
	{
		System.out.println("Browser name: "+ browserName );
		
		switch (browserName.toLowerCase().trim()) {
		case "chrome":
			driver = new ChromeDriver();
			
			break;
			
		case "firefox":
			driver = new FirefoxDriver();
			break;
			
		case "Edge":
			driver = new EdgeDriver();
			break;

		default:
			System.out.println("Please pass the right browser......." +browserName); 
			throw new AutomationException("INVALID BROWSER");
			
		}
		return driver;
	}
	
	/**
	 * Add the url and then validate the conditions
	 * @param url
	 */
	public void launchURL(String url)
	{
		if(url == null)
		{
			System.out.println("URL is NULL");
			throw new AutomationException("NULL URL");
		}
		//https://www.google.com
		if(url.indexOf("http")==0)
		{
			driver.get(url);
		}
		else
		{
			throw new AutomationException("HTTP is missing");
		}
		
	}
	
	public String getPageTitle()
	{
		String title = driver.getTitle();
		System.out.println("Page title is ....." + title);
		return title;
	}
	
	
	public String getPageURL()
	{
		String url = driver.getCurrentUrl();
		return url;
	}
	
	public boolean getPageSource(String value)
	{
		String pageSource = driver.getPageSource();
		 if(pageSource.contains(value))
		 {
			return true;
		 }
		 return false;
		 
	}
	
	public void closeBrowser()
	{
		driver.close();
	}
	

	public void quitBrowser()
	{
		driver.quit();
	}
}

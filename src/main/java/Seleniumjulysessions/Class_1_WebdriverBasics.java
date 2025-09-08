package Seleniumjulysessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class Class_1_WebdriverBasics {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
 
		//1.Launch the browser
		//2.Enter the URL
		//3.Get the Title
		//4.validate the URL
	    //5.Quit the browser
		
		//ChromeDriver driver = new ChromeDriver();//chromedriver -->constructor will be called
		//FirefoxDriver driver = new FirefoxDriver();//FirefoxDriver -->constructor will be called
		//EdgeDriver driver = new EdgeDriver();//EdgeDriver -->constructor will be called
		
		String browser="chrome";
		//cross browser testing with top casting: parallel testing
		switch (browser.toLowerCase().trim()) {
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
			System.out.println("Please passs the right browser"); 
			break;
		}
		
		
		
	//	WebDriver driver = new ChromeDriver(); //top casting
		driver.get("https://www.google.com");
		String acttitle = driver.getTitle();
		System.out.println("Title is "+ acttitle);
		
		//verification point check point/act vs expected result
		if(acttitle.equals("google"))
		{
			System.out.println("title is correct ---->Pass");
		}
		else
		{
			System.out.println("Title is Incorrect---->Fail");
		}
		
		String appurl=driver.getCurrentUrl();
		System.out.println(appurl);
		
		  if(appurl.contains("google")) { System.out.println("URL is correct--PASS"); }
		  
		  
		 String pagesource = driver.getPageSource();
		 System.out.println(pagesource);
		 if(pagesource.contains("google"))
		 {
			 System.out.println("PASSSSS");
		 }
		 
		
		
		driver.getPageSource();
		Thread.sleep(2000);
		driver.quit(); //close the browser
		
	}

}

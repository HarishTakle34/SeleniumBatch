package Seleniumjulysessions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Class_3_QuitcloseMethod {
	
	

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com");//sid=123
		
		String acttitle = driver.getTitle();//sid=123
		System.out.println("title is: " +acttitle);//sid=123
		
		
		driver.quit();//sid=123
		driver.close();
		
        driver = new ChromeDriver();//sid=234
		
		driver.get("https://www.facebook.com");//sid=234
		
		String acttitle1 = driver.getTitle();//sid=234
		System.out.println("title is: " +acttitle1);
		
		
	}

}

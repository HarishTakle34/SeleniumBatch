package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrangeHRMTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		BrowserUtil brUtil = new BrowserUtil();
		WebDriver driver =brUtil.launchBrowser("chrome");
		brUtil.launchURL("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.manage().window().maximize();
		Thread.sleep(2000);
		String acttitle= brUtil.getPageTitle();
		System.out.println(acttitle);
		if(acttitle.equals("OrangeHRM"))
		{
			System.out.println("Title is Correct");
		}
		else
		{
			System.out.println("Title is wrong");
		}
		
		
		By eid = By.name("username"); //By locator
		By pid = By.name("password"); //by Locator
		By loginbutton = By.xpath("//button[text()=' Login ']");
		
		//ElementUtil Class
		ElementUtil eUtil = new ElementUtil(driver);
		eUtil.doSendKeys(eid, "Admin");
		eUtil.doSendKeys(pid, "Admin123");
		
		//Single method
		ElementUtil.clickbutton(loginbutton);
		//driver.findElement(By.xpath("//button[text()=' Login ']")).click();
		
		brUtil.quitBrowser();
		
		
		
	}

}

package WaitConcepts;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitlyWaitConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		
		//Implicitly wait:
		//dymnamic wait
		//global wait
		//applied after the driver initialization
		
		//driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS); //Deprecated Selenium = 3.X
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10)); //Selenium = 4.x
		
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		driver.findElement(By.name("username")).sendKeys("Admin");
		
		//Login page = 10 secs
		//e1--> 10 secs---> 2secs: 8 secs will be free out or cancelled
		//e1--->10 secs ---> 10 secs: np such element present
		
		//e2
		//e3
		//e50
		
		//Home Page= 20 sec
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		//e51,e52,e53,e54: 20 sec
		
		
		//Login Page: 10 sec:
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		//e1: 10 sec
		
		
		//Register page: 5 sec
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		//reg: 5 sec
		
		//username:  10 sec: 2 secs: 8 sec will be ignored
		//password: 10 secs: 0 secs: 10 sec will be ignored
		//Loginbutton: 10 sec: 0 secs: 10 secs will be ignored
		
		
		//to optimize the wait: explicit wait: for the specific element
		//username: 10 sec : 2 sec : 8 sec will be ignored
		//password: no wait applied
		//Login button: no wait applied
		
		
		//imp wait cannot be used with non web elements(alerts,title,url)
		//exp wait can be used with non web elements(alerts,title,url,frames)
		
		//alerts: 5 sec
		//driver.switchto().alerts();
	    
		
		
	}

}

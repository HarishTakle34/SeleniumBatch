package Seleniumjulysessions;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertJSPopUpHandling {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//alerts: JS popup //modal dialog popup
		//1.alerts
		//2.Prompts
		//3.confirm
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");//page
		
		//1.Alert JS popup:
		
		  driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
		  
		  Alert alert =driver.switchTo().alert(); String text=alert.getText();
		  System.out.println(text); Thread.sleep(2000);
		  
		  alert.accept(); //accept the alert
		 
       // alert.dismiss();//cancel gthe alert 
        // No alert means throw an error message of NoAlertPresent Exception
        
        //2.Confirm pop-up
		  driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
		
		Alert alert1 =driver.switchTo().alert();
		System.out.println(alert1.getText());
		Thread.sleep(3000);
		alert.dismiss();
		
		//3. Prompt pop-up:
		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();
		
		Alert alert2 =driver.switchTo().alert();
		System.out.println(alert1.getText());
		Thread.sleep(2000);
		alert.sendKeys("automation");
		Thread.sleep(2000);
		alert.accept();
		
	}

}

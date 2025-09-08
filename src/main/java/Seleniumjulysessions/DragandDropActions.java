package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragandDropActions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://jqueryui.com/resources/demos/droppable/default.html");
		
		WebElement srcEle= driver.findElement(By.id("draggable"));
		WebElement targetEle=driver.findElement(By.id("droppable"));
		Actions act= new Actions(driver);
		act
		   .clickAndHold(srcEle)
		                        .moveToElement(targetEle)
		                                                 .release()
		                                                           .perform();
		   
		
		
		Thread.sleep(2000);
		//Direct Method
		/*
		Actions act= new Actions(driver);
		Thread.sleep(2000);
		act.dragAndDrop(srcEle, targetEle).perform();
		Thread.sleep(2000);
		*/
	}

}

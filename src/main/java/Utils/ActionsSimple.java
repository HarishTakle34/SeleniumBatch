package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import java.time.Duration;
public class ActionsSimple {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Right click context()
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		driver.get("https://demoqa.com/buttons");

		Actions actions = new Actions(driver);
		WebElement rightClickBtn = driver.findElement(By.id("rightClickBtn"));
		actions.contextClick(rightClickBtn).perform();
		
		//Double click
		WebElement doubleClickBtn = driver.findElement(By.id("doubleClickBtn"));
		actions.doubleClick(doubleClickBtn).perform();
		
		//Hover to element
		driver.get("https://demoqa.com/menu");

		WebElement mainItem = driver.findElement(By.xpath("//a[text()='Main Item 2']"));
		WebElement subItem = driver.findElement(By.xpath("//a[text()='SUB SUB LIST »']"));
		WebElement subSubItem = driver.findElement(By.xpath("//a[text()='Sub Sub Item 1']"));

		actions.moveToElement(mainItem)
		       .moveToElement(subItem)
		       .moveToElement(subSubItem)
		       .click()
		       .build().perform();
		
		
		//Drag and drop
		
		driver.get("https://demoqa.com/droppable");

		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));

		actions.dragAndDrop(source, target).perform();
		
		
		/*
		 * String value="Mobile"; char val[]=value.toCharArray(); for(char c:val) {
		 * actions.sendKeys(input, String.valueOf(c).build().perform()); }
		 */
		
		//send keys woth shift
		driver.get("https://demoqa.com/text-box");

		WebElement input = driver.findElement(By.id("userName"));
		actions.moveToElement(input).click()
		       .keyDown(Keys.SHIFT)
		       .sendKeys("ashwini")
		       .keyUp(Keys.SHIFT)
		       .perform(); // Types "ASHWINI"
	}

}

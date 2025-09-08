package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MultipleSelectActions {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		/*
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
		By parentshopMenu= By.xpath("(//span[text()='Shop by'])[2]");
		By FashionSecondMenu = By.linkText("Fashion");
		By Footwearthirdelement= By.linkText("Footwear");
		By kidsfourthelement= By.linkText("Kids Footwear");
		*/
		/*
		Actions act = new Actions(driver);
		
		driver.findElement(parentshopMenu).click();
		Thread.sleep(1000);
		
		WebElement fashion= driver.findElement(FashionSecondMenu);
		act.moveToElement(fashion).build().perform();
		
		Thread.sleep(1000);
		
		WebElement footwear= driver.findElement(Footwearthirdelement);
		act.moveToElement(footwear).build().perform();
		
		Thread.sleep(1000);
		
		driver.findElement(kidsfourthelement).click();
		Thread.sleep(1000);
		
		driver.quit();
		*/
		
		driver = new ChromeDriver();
		driver.get("https://www.bigbasket.com/");
		driver.manage().window().maximize();
		By parentshopMenu= By.xpath("(//span[text()='Shop by'])[2]");
		By FashionSecondMenu = By.linkText("Fashion");
		By Footwearthirdelement= By.linkText("Footwear");
		By kidsfourthelement= By.linkText("Kids Footwear");
		
		MultiSelectMenuHandle(parentshopMenu, FashionSecondMenu, Footwearthirdelement, kidsfourthelement);
		
		
	}

	
	public static void MultiSelectMenuHandle(By ParentMenuLocator, By FirstChildMenuLocator,By SecondChildMenuLocator, By ThirdChildMenuLocator) throws InterruptedException
	{
		Actions act = new Actions(driver);
		
		driver.findElement(ParentMenuLocator).click();
		Thread.sleep(1000);
		
		WebElement fashion= driver.findElement(FirstChildMenuLocator);
		act.moveToElement(fashion).build().perform();
		
		Thread.sleep(1000);
		
		WebElement footwear= driver.findElement(SecondChildMenuLocator);
		act.moveToElement(footwear).build().perform();
		
		Thread.sleep(1000);
		
		driver.findElement(ThirdChildMenuLocator).click();
		Thread.sleep(1000);
		
	}
}

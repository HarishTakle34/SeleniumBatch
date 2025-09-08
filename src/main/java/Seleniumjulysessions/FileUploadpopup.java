package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUploadpopup {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/FileUpload.html");
		
		//<tag type='file'> should be there(99.99%)
		//1.we need to connect to developer 
		//3rd party tools: AutoIT(Windows- windows batch),Robot(Windows),sikuli(Image Based)
		driver.findElement(By.name("input4[]")).sendKeys("C:\\Users\\hp\\Desktop\\All About Harish\\Arrayconcept");
	}

}

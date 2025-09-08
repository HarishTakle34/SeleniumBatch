package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioCheckbox {

	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		 driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/radio.html");
		
		/*
		 * //Selecting the two radio buttons SelectRadioButton(By.id("vfb-7-1"));
		 * System.out.println("Selected the First radio button"); Thread.sleep(1000);
		 * SelectRadioButton(By.id("vfb-7-2"));
		 * System.out.println("Selected the Second radio button");
		 */
		
		//selecting the option as radio button 2
		By radioloactor= By.id("vfb-7-2");
	    SelectRadioButton(radioloactor); 
	    
	    //Fetch the value of the radio and validate
	    String actualvalue= getSelectedRadioValue(By.name("webform"));
	    String expectedvalue="Option 2";
	    
	    compareValues(actualvalue, expectedvalue);

		
		
		
		//Fetch the values
		  
		SelectCheckbox(By.id("vfb-6-0"));
		System.out.println("Selected the Checkbox one button");
		Thread.sleep(1000);
		SelectCheckbox(By.id("vfb-6-1")); 
		System.out.println("Selected the Checkbox two button");
		Thread.sleep(1000);
		DeSelectCheckbox(By.id("vfb-6-1"));
		System.out.println("DeSelect the Checkbox two button");
		 
		
		
		
		
	

	}
	//Select the radio button
	public static void SelectRadioButton(By locator)
	{
		WebElement radio = driver.findElement(locator);
		
		if(!radio.isSelected())
		{ radio.click();
		}
				
	}
	//Select the check box
	public static void SelectCheckbox(By locator)
	{
		WebElement checkbox = driver.findElement(locator);
		if(!checkbox.isSelected())
		{
			checkbox.click();
		}
	}

	
	public  static void DeSelectCheckbox(By locator)
	{
		WebElement checkbox = driver.findElement(locator);
		if(checkbox.isSelected())
		{
			checkbox.click();
		}
	}
	
	//Comparing the actual and expected names
	public static void compareValues(String actual, String Expected)
	{
		if(actual.equals(Expected))
		{
			System.out.println("test passed = " + actual + "  ,  Expected result" + Expected);
		}
		else
		{
			System.out.println("Test Failed");
		}
	}
	
	//Get the value of selected radio button by name
	
	public static  String getSelectedRadioValue(By grouplocator)
	{
		for(WebElement radio: driver.findElements(grouplocator))
		{
			if(radio.isSelected())
			{
				String value= radio.getAttribute("value");
				
				switch (value) {
				
				case "Option 1":
					return "Option 1";
							
				case "Option 2":
					return "Option 2";
							
				case "Option 3":
					return "Option 3";
							

				default:
				return value;
				}
			}
		}
		return "None Selected";
	}
	
}

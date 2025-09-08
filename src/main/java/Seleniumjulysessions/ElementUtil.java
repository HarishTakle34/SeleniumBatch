package Seleniumjulysessions;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class ElementUtil {
	
	  static WebDriver driver; //global variable//instance variable//class
	 
	 public ElementUtil(WebDriver driver)
	 {
		 this.driver= driver;
	 }
	 
	 public By GetBy(String LocatorType, String locatorvalue)
	 {
		 By by= null;
		 
		 switch (LocatorType.toLowerCase().trim()) {
		case "id":
			by = By.id(locatorvalue);
			break;
		case "name":
			by = By.name(locatorvalue);
			break;
		case "class":
			by = By.className(locatorvalue);
			break;
		case "xpath":
			by = By.xpath(locatorvalue);
			break;
		case "css":
			by = By.cssSelector(locatorvalue);
			break;
		case "linktext":
			by = By.linkText(locatorvalue);
			break;
		case "partiallinktext":
			by = By.partialLinkText(locatorvalue);
			break;
			
		case "tag":
			by = By.tagName(locatorvalue);
			break;
			

		default:
			System.out.println("Wrong locator type is Passed.......");
			throw new AutomationException("Wrong Locator type");
			
		}
		 return by;
		 
	 }

	 /*************************BY STRING CLASS METHODS*********************************/
		
	//Locatortype="id","xpath","class","name","linktext","partiallinktext","css","tagname".
	//Locatorvalue = "Email","password", "//input[@class='button-1 login-button']".
	//value="harish@gmail.com","Harry@1234"
	 
	 
	 public WebElement getElement(String LocatorType,String locatorvalue)
	 {
		 return driver.findElement(GetBy(LocatorType,locatorvalue));
	 }
	 
	 public void doSendKeys(String LocatorType,String locatorvalue, String value)
	 {
		 getElement(GetBy(LocatorType,locatorvalue)).sendKeys(value);
	 }
	 
	 
	 public void clickbutton( String LocatorType,String locatorvalue)
		{
		 getElement(LocatorType,locatorvalue).click();
		}
	 
	 
	 public String DoElementGetText(String LocatorType,String locatorvalue)
		{
		 return	 getElement(LocatorType,locatorvalue).getText();
		}
	 
	 /*************************BY CLASS METHODS*********************************/
	 
	//Find the locator method
	public WebElement getElement(By locator)
	{
	return driver.findElement(locator);
	}
	 
	 //Locator + value
	public void doSendKeys(By locator, String value)
	{
		getElement(locator).sendKeys(value);
	}
	
	public void DoElementGetText(By locator)
	{
		getElement(locator).getText();
	}

	
	//Click button method
	public static void clickbutton( By locator)
	{
		driver.findElement(locator).click();
	}
	
	//***************************GET THE ATTRIBUTE NAME AND THE GET TAG NAME**************************************//
	//Capture the text of all the link from the pages and return it in a List<String>
		public static List<String> getElementsTextList(By locator)
		{
			List<WebElement> eleList=getElements(locator);
			List<String> eleTextList = new ArrayList<String>(); //pc==0,vc=0;
			
			for(WebElement e: eleList)
			{
				String text = e.getText();
				
				if(text.length()!=0)
				{
					eleTextList.add(text);
				}
			}
			return eleTextList;
			
		}
		
		// capture specific attribute from the list:
		public static  List<String> getElementAttributes(By locator, String AttrName)
		{
			List<WebElement> elelist = getElements(locator);
			List<String> eleAttributeList= new ArrayList<String>();
			for(WebElement e: elelist)
			{
				String attrvalue= e.getAttribute(AttrName);
				eleAttributeList.add(attrvalue);
			}
			return eleAttributeList;
		}
		
		
		
		//Get element count
		public static int getElementsCount(By locator)
		{
			return getElements(locator).size();
		}
		
		//get the list of WebElements
		public static List<WebElement> getElements(By locator)
		{
			return driver.findElements(locator);
		}
		
		//*********************DROPDOWN OPTION FROM SELECT CLASS*****************//
		
		   public  static WebElement getElement1(By locator)
		     {
		    	 return driver.findElement(locator);
		     }
			
		  
		   public Select CreateSelect(By locator)
		  {
			  Select select = new Select(getElement1(locator));
			  return select;
		  }
		  
		     public void doSelectDropDownByindex(By locator,int index)
		     {
		    	 
		    	//Select select = new Select(getElement1(locator));
		    	//select.selectByIndex(index);
		    	 CreateSelect(locator).selectByIndex(index);
		    	 
		    	
		     }
		     
		     public void doSelectDropDownByvisibletext(By locator,String visibleText)
		     {
		    	 
					
					//  Select select = new Select(getElement1(locator));
					 // select.selectByVisibleText(visibleText);
					
		    	 CreateSelect(locator).selectByVisibleText(visibleText);
		     }
		     
		     public void doSelectDropDownByvalue(By locator,String value)
		     {
		    	 
		    	//Select select = new Select(getElement1(locator));
		    	//select.selectByValue(value);
		    	 CreateSelect(locator).selectByValue(value);;
		     }
			
		     //*****************Select Options Methods*****************//
		     
		     public static WebElement GetElement(By locator)
		 	{
		 		return driver.findElement(locator);
		 	}
		 	
		 	public static int getDropDownOptionscount(By locator)
		 	{
		 		Select select = new Select(GetElement(locator));
		 		return select.getOptions().size();
		 	}
		 	
		 	public static List<String> getDropDownOptions(By locator)
		 	{
		 		Select select = new Select(GetElement(locator));
		 		List<WebElement> OptionList=select.getOptions();
		 		List<String> OptionTextList = new ArrayList<String>();
		 		
		 		System.out.println(OptionList.size());
		 		
		 		for(WebElement e: OptionList)
		 		{
		 			String text=e.getText();
		 			OptionTextList.add(text);
		 			
		 		}	
		 		return OptionTextList;
		 	}
		 	
		 	public static void SelectDropDownOptions(By locator, String dropDownvalue)
		 	{
		 		Select select = new Select(GetElement(locator));
		 		List<WebElement> OptionList=select.getOptions();
		 		
		 		
		 		System.out.println(OptionList.size());
		 		
		 		for(WebElement e: OptionList)
		 		{
		 			String text=e.getText();
		 			System.out.println(text);
		 			if(text.equals(dropDownvalue))
		 			{
		 				e.click();
		 			}
		 			
		 		}	
		 		
		 	}

		     

    //*******Slect the Multiple Values from the dropdown list*****************//
		 	public static WebElement getElement2(By locator)
			{
				return driver.findElement(locator);
			}
			
			public static boolean isDropDownMultiple(By locator)
			{
				Select select = new Select(getElement2(locator));
				return select.isMultiple() ? true :false;
			}
			
			/*
			 * This method is used to select the values from the dropdown. It can select;
			 * 1.Single selection
			 * 2.Multiple selection
			 * 3.All selections" Please pass "all" is used  to select all the values
			 * @param locator
			 * @param values
			 */
			
			public static void SelectDropDownMultipleValues(By locator, String...values)
			{
				Select select = new Select(getElement2(locator));
				
				if(isDropDownMultiple(locator))
					
				{
					if(values[0].equalsIgnoreCase("all")) {
						List<WebElement> optionList=driver.findElements(By.xpath("//select/option"));
					for(WebElement e: optionList)
					{
						e.click();
						String text= e.getText();
						System.out.println(text);
						e.click();
					}
					}
					else {
					for(String e:values)
					{
						select.selectByVisibleText(e);
					}
					}
				}
				
			}

		 	
		 	/****************ACTIONS CLASS METHODS(Single Element)******************************/
			public static WebElement getElement3(By locator)
			{
				return driver.findElement(locator);
			}
			
			public static void parentchildMenu(By parentMenulocator, By childMenulocator) throws InterruptedException
			{
				Actions act = new Actions(driver);
				act.moveToElement(getElement3(parentMenulocator)).build().perform();
				Thread.sleep(2000);
				driver.findElement(childMenulocator).click();
			}
			
			/**************ACTIONS CLASS(MULTIPLE SELECT MENU OPTIONS)*****************/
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


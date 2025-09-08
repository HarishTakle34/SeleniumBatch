package Utils;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitsUtil {

	static WebDriver driver;

	public WaitsUtil(WebDriver driver) {
		this.driver = driver;
	}

	/**
	 * An expectation for checking that an element is present on the DOM of a page.
	 * This does not necessarily mean that the element is visible.
	 * 
	 * @param locator
	 * @param timeout
	 * @return
	 */
	public static WebElement waitforPresenceOfElement(By locator, int timeout) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}
	
	public static WebElement waitforPresenceOfElement(By locator, int timeout,int intervaltime) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeout), Duration.ofSeconds(intervaltime));
		return wait.until(ExpectedConditions.presenceOfElementLocated(locator));

	}

	

	// *** Visibility of Element*****//

	/**
	 * An expectation for checking that an element is present on the DOM of a page
	 * and visible. Visibility means that the element is not only displayed but also
	 * has a height and width that is greater than 0.
	 * 
	 * @param locator
	 * @param timeOut
	 * @return
	 */
	public static WebElement waitforVisibilityOfElement(By locator, int timeOut) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeOut));
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

	}
	
	public static List<WebElement> waitforPresenceOfElements(By locator,int timeout)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeout));
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
		
	}
	
	public static List<WebElement> waitforVisibilityOfElements(By locator,int timeOut)
	{
		WebDriverWait wait= new WebDriverWait(driver,Duration.ofSeconds(timeOut));
	    return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
		
	}
	

	/**
	 * 
	 * @param locator
	 * @param timeOut
	 */
	public static void doClick(By locator, int timeOut) {
		waitforPresenceOfElement(locator, timeOut).click();
	}

	public static void doSendKeys(By locator, String value, int timeOut) {
		waitforPresenceOfElement(locator, timeOut).sendKeys(value);
	}

}

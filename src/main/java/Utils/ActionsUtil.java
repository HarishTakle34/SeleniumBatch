package Utils;


import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtil {

    private WebDriver driver;
    private Actions actions;

    // Constructor
    public ActionsUtil(WebDriver driver) {
        this.driver = driver;
        this.actions = new Actions(driver);
    }

    
    // Right click on a given element
    public void rightClick(By locator) {
        WebElement element = driver.findElement(locator);
        actions.contextClick(element).perform();
    }

    // Double click on a given element
    public void doubleClick(By locator) {
        WebElement element = driver.findElement(locator);
        actions.doubleClick(element).perform();
    }

    // Hover and click multiple elements in sequence (e.g., Menu > Sub > SubSub)
    public void hoverAndClick(By... locators) {
        for (By locator : locators) {
            WebElement element = driver.findElement(locator);
            actions.moveToElement(element);
        }
        actions.click().build().perform();
    }

    // Drag one element and drop onto another
    public void dragAndDrop(By sourceLocator, By targetLocator) {
        WebElement source = driver.findElement(sourceLocator);
        WebElement target = driver.findElement(targetLocator);
        actions.dragAndDrop(source, target).perform();
    }

    // Send keys to an input field using modifier key (like SHIFT)
    public void sendKeysWithModifier(By locator, Keys modifierKey, String input) {
        WebElement element = driver.findElement(locator);
        actions.moveToElement(element).click()
               .keyDown(modifierKey)
               .sendKeys(input)
               .keyUp(modifierKey)
               .perform();
    }
}
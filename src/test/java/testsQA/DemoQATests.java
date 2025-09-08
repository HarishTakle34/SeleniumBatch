package testsQA;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

import Seleniumjulysessions.ActionsUtils;
import Utils.ActionsUtil;

import java.time.Duration;

public class DemoQATests {

    WebDriver driver;
    ActionsUtil actionsUtil;

    @BeforeClass
    public void setup() {
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        actionsUtil = new ActionsUtil(driver);
    }

    @Test
    public void testRightClick() {
        driver.get("https://demoqa.com/buttons");
        actionsUtil.rightClick(By.id("rightClickBtn"));
    }

    @Test
    public void testDoubleClick() {
        driver.get("https://demoqa.com/buttons");
        actionsUtil.doubleClick(By.id("doubleClickBtn"));
    }

    @Test
    public void testHoverMenu() {
        driver.get("https://demoqa.com/menu");
        actionsUtil.hoverAndClick(
                By.xpath("//a[text()='Main Item 2']"),
                By.xpath("//a[text()='SUB SUB LIST »']"),
                By.xpath("//a[text()='Sub Sub Item 1']")
        );
    }

    @Test
    public void testDragDrop() {
        driver.get("https://demoqa.com/droppable");
        actionsUtil.dragAndDrop(By.id("draggable"), By.id("droppable"));
    }

    @Test
    public void testSendKeysWithShift() {
        driver.get("https://demoqa.com/text-box");
        actionsUtil.sendKeysWithModifier(By.id("userName"), Keys.SHIFT, "ashwini");
    }

    @AfterClass
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
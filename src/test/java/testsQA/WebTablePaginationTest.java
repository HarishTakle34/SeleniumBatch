package testsQA;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import Utils.PaginationUtils;

public class WebTablePaginationTest {

    public static void main(String[] args) throws InterruptedException {
        WebDriver driver = new ChromeDriver();
        driver.get("https://datatables.net/examples/basic_init/alt_pagination.html");
        driver.manage().window().maximize();

        PaginationUtils.loopThroughTable(
            driver,
            "//table[@id='example']",                // Table XPath
            "//*[@id='example_info']",               // Pagination info XPath
            "//*[contains(@class,'dt-paging-button') and text()='%d']", // Page link template
            1, // First column number
            3  // Third column number
        );

        driver.quit();
    }
}

package Utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PaginationUtils {

    /**
     * Loops through all pages in a paginated web table and prints column data.
     * @param driver Selenium WebDriver instance
     * @param tableXpath XPath for the table
     * @param paginationInfoXpath XPath for pagination info text
     * @param pageLinkXpathTemplate XPath template for page links (use %d for page number)
     * @param col1 Column number for first column data
     * @param col2 Column number for second column data
     * @throws InterruptedException
     */
    public static void loopThroughTable(WebDriver driver,
                                        String tableXpath,
                                        String paginationInfoXpath,
                                        String pageLinkXpathTemplate,
                                        int col1,
                                        int col2) throws InterruptedException {

        // Get pagination info text
        String paginationInfo = driver.findElement(By.xpath(paginationInfoXpath)).getText();
        String[] parts = paginationInfo.split(" ");
        int totalEntries = Integer.parseInt(parts[5]); // index 5 = total entries
        int entriesPerPage = Integer.parseInt(parts[3]); // index 3 = entries per page
        int totalPages = (int) Math.ceil((double) totalEntries / entriesPerPage);

        System.out.println("Total Entries: " + totalEntries);
        System.out.println("Entries per Page: " + entriesPerPage);
        System.out.println("Total Pages: " + totalPages);

        for (int i = 1; i <= totalPages; i++) {
            System.out.println("Processing Page " + i);

            // Click page number if not first page
            if (i > 1) {
                String pageXpath = String.format(pageLinkXpathTemplate, i);
                driver.findElement(By.xpath(pageXpath)).click();
                Thread.sleep(2000);
            }

            // Get row count
            int rowCount = driver.findElements(By.xpath(tableXpath + "/tbody/tr")).size();

            for (int r = 1; r <= rowCount; r++) {
                String col1Value = driver.findElement(By.xpath(tableXpath + "/tbody/tr[" + r + "]/td[" + col1 + "]")).getText();
                String col2Value = driver.findElement(By.xpath(tableXpath + "/tbody/tr[" + r + "]/td[" + col2 + "]")).getText();
                System.out.println("Row " + r + " → " + col1Value + " | " + col2Value);
            }
        }
    }
}

package Seleniumjulysessions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class WebTablePagination {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://datatables.net/examples/basic_init/alt_pagination.html");
		driver.manage().window().maximize();
		
		
		
		// "Showing 1 to 10 of 57 entries (1090 Pages)"
		//Starting index: paginationInfo.indexOf("(")+1
		//Ending index: paginationInfo.indexOf("Pages")-1
		
		//paginationInfo.substring(paginationInfo.indexOf("(")+1, paginationInfo.indexOf("Pages")-1);
		//String text= driver.findElement(By.xpath("//div[@id='example_info']")).getText();
		//int totalpages= Integer.parseInt(text.substring(text.indexOf("(")+1, text.indexOf("Pages")-1));
		
		
		
		// Get the text of pagination info
				String paginationInfo = driver.findElement(By.id("example_info")).getText(); 

		// Example text: "Showing 1 to 10 of 57 entries"
				
		// Extract total number of entries
		String[] parts = paginationInfo.split(" ");
		int totalEntries = Integer.parseInt(parts[5]); // index 5 is "57"

		// Get page size
		int entriesPerPage = Integer.parseInt(parts[3]); // index 3 is "10"

		// Calculate total pages
		int totalPages = (int) Math.ceil((double) totalEntries / entriesPerPage);

		System.out.println("Total Entries: " + totalEntries);
		System.out.println("Entries per Page: " + entriesPerPage);
		System.out.println("Total Pages: " + totalPages);

		
		for (int i = 1; i <= totalPages; i++) {
		    System.out.println("Processing Page " + i);

		    // Click page number if not first page
		    if (i > 1) {
		        driver.findElement(By.xpath("//*[contains(@class,'dt-paging-button') and text()='" + i + "']")).click();
		        Thread.sleep(2000);
		    }

		    // Get only tbody rows=10 
		    int totalnoofrows = driver.findElements(By.xpath("//table[@id='example']/tbody/tr")).size();

		    for (int r = 1; r <= totalnoofrows; r++) {
		        String customername = driver.findElement(By.xpath("//table[@id='example']/tbody/tr[" + r + "]/td[1]")).getText();
		        String office = driver.findElement(By.xpath("//table[@id='example']/tbody/tr[" + r + "]/td[3]")).getText();

		        System.out.println("Customer: " + customername + " | Office: " + office);
		    }
		}
		driver.quit();
	}
}


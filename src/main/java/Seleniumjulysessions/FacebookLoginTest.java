package Seleniumjulysessions;

public class FacebookLoginTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		BrowserUtil brUtil = new BrowserUtil();
		brUtil.launchBrowser("chrome");
		brUtil.launchURL("https://www.facebook.com");
		
		
		 String actTitle = brUtil.getPageTitle();
		 
		 String expectedTitle="Facebook – log in or sign up";
		 
		 if(actTitle.equals(expectedTitle))
		 {
			 System.out.println("Title is correct---- PASS");
		 }
		 
		 else
		 {
			 System.out.println("Title is Incorrect---- FAIL");
		 }

		 
		 
		 brUtil.quitBrowser();
	}

}

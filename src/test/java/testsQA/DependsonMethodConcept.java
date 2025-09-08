package testsQA;

import org.testng.annotations.Test;

public class DependsonMethodConcept {

	@Test
	public void loginTest()
	{
		System.out.println("Login to the application");
		int i =9/0;
	}
	
	@Test(dependsOnMethods="loginTest")
	public void searchHomePageTest()
	{
		System.out.println("Search test");
		
	}
	
	@Test(dependsOnMethods="searchHomePageTest")
	public void addToCart()
	{
		System.out.println("Add tp the cart"); 
	}
	
	//AAA pattern: Arrange, Act and Assert
	//no dependency
	//no priority
	//test cases/Test methods shuold be indepenedent
	
	
	@Test
	public void searchTest()
	{
		//login(username,passsword)
		//search(macbook)
		//assertion: only one assertion
	}
	
}

package testsQA;

import org.testng.annotations.Test;

public class InvocationCountConcept {

	@Test(invocationCount=10)
	public void searchProductTest()
	{
		System.out.println("Searchproduct test");
	}
	
}

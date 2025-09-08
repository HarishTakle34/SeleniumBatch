package testsQA;

import org.testng.annotations.Test;

public class ExceptedExceptionConcept {

	String name;

	@Test(expectedExceptions = {ArithmeticException.class,NullPointerException.class})
	public void loginTest()
	{
		System.out.println("Login to the application");
		//int i =9/0;
		System.out.println("bye");
		
		ExceptedExceptionConcept obj =null;
		System.out.println(obj.name);
		System.out.println("bye");
	}
}

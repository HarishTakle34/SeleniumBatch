package WaitConcepts;

public class WaitConcept {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Selenium scripts-->Browser ---> application
		//--> sync btw the script and the application
		
		//waits:
		//1.Static wait: Thread.sleep(5000): pause the script for 5 seconds
		//2.Dynamic wait: wait(10 secs)--> 2 sec:---> 8 sec will be cancelled
		    //2.a: Implicitly wait:
		    //2.b: Explicitly wait: 
		          //2.b.1:WebDriver wait
		          //2.b.2: fluent wait
		
		
  //wait(I) until(); <-----Fluent wait (Class)(Parent class) until(){} + other methods  <---- WebDriver wait (Class) (Child class)		
	//imp(10) + exp(20) wait together: avoid
		//e1 2 + 5 = 7 sec
		//e1 10 + 2 = 12 sec
		//e1 0+20= sec
		//e1 10+20=30 sec
		
		//By default polling period is: 500 milliseconds. (0.5)
		//polling concept: Durations.ofSeconds(10), sleep(2); 10/2 = 5 
	}

}

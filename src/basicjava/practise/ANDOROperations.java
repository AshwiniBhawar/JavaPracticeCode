package basicjava.practise;

public class ANDOROperations {
	
	//&&, & - All conditions should be true;
	//|| ,| - One of the conditions should be true;
		
	public static void main(String[] args) {
		
		boolean c1=true;
		boolean c2=false;
		boolean c3=false;
		boolean c4=true;

		System.out.println("-------------------------------------------------------------");
		if(c1 && c2 && c3&& c4) {					//If the first condition is false, the rest are not checked (because the result will definitely be false). 
			System.out.println("Hello Selenium");
		}
		else{
			System.out.println("Bye Selenium");
		}
		
		System.out.println("-----------------------------------------"); 
		if(c1 & c2 & c3 & c4) {						//It will always check all conditions, even if the first is false.	 
			System.out.println("Hello Java");
		}
		else{
			System.out.println("Bye Java");
		}
		
		System.out.println("-------------------------------------------------------------");
		if(c1 || c2 || c3 || c4) {					//If the first condition is false, the rest are not checked (because the result will definitely be false). 
			System.out.println("Hello Selenium");
		}
		else{
			System.out.println("Bye Selenium");
		}
		
		System.out.println("-----------------------------------------"); 
		if(c1 | c2 | c3 | c4) {						//It will always check all conditions, even if the first is false.	 
			System.out.println("Hello Java");
		}
		else{
			System.out.println("Bye Java");
		}
		
		//three varibles: with three different values
		//find out the max value
		int a=500;
		int b=400;
		int c=600;
				
		if(a>b && a>c) {
			System.out.println(a+" is greater than "+b+","+c);
		}
		else if(b>c) {
			System.out.println(b+" is greater than "+a+","+c);
		}
		else {
			System.out.println(c+" is greater than "+a+","+b);
		}
	}

}

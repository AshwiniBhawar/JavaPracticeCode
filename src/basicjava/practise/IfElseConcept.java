package basicjava.practise;

public class IfElseConcept {

	public static void main(String[] args) {
		
		int a=10;
		int b=20;
		
		System.out.println(a==b);						//primitive data types can be compared using ==
		
		if(a>b) {										//To avoid dead code issue, make sure to store a value in variable and then add a condition based on variable 
			System.out.println("a is greater than b");	//If you directly add condition based on values, the values are fixed and one of the parts become dead code
		}
		else {
			System.out.println("b is greater than a");
		}
		System.out.println("-----------------------------------------------------------------");
		
		boolean flag=true;
		if(flag) {
			System.out.println("Hello");
		}
		else {
			System.out.println("Bye");
		}
		
		System.out.println("-----------------------------------------------------------------");
		int num=85;
		if(num>=90) {
			System.out.println("Grade A");
			if(num>=95) {
				System.out.println("Eligible for scholarship");
				if(num==100) {
					System.out.println("A++");
				}
			}
		}
		else {
			System.out.println("you are not eligible for scholarship");
			if(num<=80) {
				System.out.println("Grade B");
				if(num<=60) {
					System.out.println("Grade C");
					if(num<=35) {
						System.out.println("Fail");
					}
				}	
			}
			else {
				System.out.println("you are eligible for 50% scholarship");
			}
		}
		
		System.out.println("-----------------------------------------------------------------");
		
		int ch1='a';
		int ch2='b';
		
		if(ch1>ch2) {								
			System.out.println(ch1+" is greater than "+ch2);		//ASCII value will be compared, if variable is declared as int- ASCII value will be printed  
		}															//and if variable is declared as char then char is printed
		else {														
			System.out.println(ch2+" is greater than "+ch1);
		}
				
		System.out.println("-----------------------------------------------------------------");
		//if--if--if--else
		String browser1="Safari";					//Step by step all conditions will be checked in "if-if-else" statements - drawback if condition match in the start or middle still it checks all the statements and print else statement as well
		if(browser1.toLowerCase().equals("chrome")) {
			System.out.println("Launch chrome");
		}
		if(browser1.toLowerCase().equals("edge")) {
			System.out.println("Launch edge");
		}
		if(browser1.toLowerCase().equals("firefox")) {
			System.out.println("Launch firefox");
		}
		if(browser1.toLowerCase().equals("safari")) {
			System.out.println("Launch safari");
		}
		else {
			System.out.println("Enter the right browser");
		}
		
		System.out.println("-----------------------------------------------------------------");
		
		//if--else if--else if--else
		String browser2="safari";					//Step by step all conditions will be checked in "if-else if" statements until you get the right match and then it will break the condition
		if(browser2.toLowerCase().equals("chrome")) {
			System.out.println("Launch chrome");
		}
		else if(browser2.toLowerCase().equals("edge")) {
			System.out.println("Launch edge");
		}
		else if(browser2.toLowerCase().equals("firefox")) {
			System.out.println("Launch firefox");
		}
		else if(browser2.toLowerCase().equals("safari")) {
			System.out.println("Launch safari");
		}
		else {
			System.out.println("Enter the right browser");
		}
		
		/*if(true) {
			System.out.println("It's True");
		}
		else {												//The else part is a dead code, cz if block will always be true
			System.out.println("It's False");
		}
		
		if(false) {
			System.out.println("It's True");
		}
		else {												//The if part is a dead code, cz else block will always be true
			System.out.println("It's False");
		}*/
		
	}

}


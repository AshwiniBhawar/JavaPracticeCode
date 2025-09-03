package basicjava.practise;

public class SwitchCaseConcept {

	public static void main(String[] args) {
		
		//1)Duplicate cases/default are not allowed in switch case
		//2)switch case statements don't accept boolean, float, double values
		//3)case can be written after default too, but it is a good practise to write default in the last
		//4)switch case/default can have multiple switch cases/if statements /loops
		//5)switch value is a case sensitive
		//6)A switch statement directly jumps to the matching case,it doesn't evaluate conditions step by step.
		//  (The decision is made at compile time based on the value passed to switch())
		//7)If the condition is satisfied, the statements will be executed & case will break 
		//8)If the condition is not satisfied, it will execute default case
		//9)If break is not written,the program will jump to the matching case,execute its statements,and then continue to execute the remaining cases one by one.
		String browser1="chrome";
		
		switch (browser1.toLowerCase().trim()) {
		case "chrome":
			System.out.println("launch chrome");
			 break;
		case "edge":
			System.out.println("launch edge");
			break;
		case "safari":
			System.out.println("launch safari");
			break;
		case "firfox":
			System.out.println("launch firfox");
			break;
		default:
			System.out.println("enter the right browser");
			break;
		
		}

		System.out.println("------------------------------------------------------------");
		int browser2='a';						//If it is declared as int, it will check the ascii value and print the respective block, no operations like lower, trim can be performed directly on char
		
		switch(browser2) {
		case 'a':
			System.out.println("launch a"); 
			break;
		case 'b':
			System.out.println("launch b");
			break;
		case 'c':
			System.out.println("launch c");
			break;
		case 'd':
			System.out.println("launch d");
			break;
		default:
			System.out.println("enter the right browser");
			break;
		}
		
		System.out.println("------------------------------------------------------------");
		//vowels printing
		char ch='a';						//To perform lower, trim operations, convert the char into String
		
		String alpha=String.valueOf(ch);
		
		switch(alpha.toLowerCase()) {
		case "a":
			System.out.println(ch+" is a vowel"); 
			break;
		case "e":
			System.out.println(ch+" is a vowel");
			break;
		case "i":
			System.out.println(ch+" is a vowel");
			break;
		case "o":
			System.out.println(ch+" is a vowel");
			break;
		case "u":
			System.out.println(ch+" is a vowel");
			break;
		default:
			System.out.println(ch+ " is a consonant");
			break;
		}
		
		System.out.println("------------------------------------------------------------");
		char cha='a';						//To perform lower, trim operations, convert the char into String
		
		
		switch(cha) {
		case 97:
			System.out.println(cha); 
			break;
		case 98:
			System.out.println(cha); 
			break;
		case 99:
			System.out.println(cha); 
			break;
		case 100:
			System.out.println(cha); 
			break;
		
		default:
			System.out.println("Enter the right details");
			break;
		}
		
		//use cases:
		//cross browser logic
		//cross os logic: win/mac/linux
		//multi environment: QA/DEV/Stage/UAT/Prod
		//RBAC: user permissions: user, admin, seller, partner, vendor, distributor
		//payment methods: upi, paypal, cc ,debit, netbanking
		//emp dept: admin, hr, eng, IT
		//booking type: single, multiple
		//order status
	}

}

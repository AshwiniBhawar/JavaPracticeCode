package basicjava.assignments;

public class SwitchCaseAssignments {

	public static void main(String[] args) {
		//Assignment 1: Browser Launch. Write a switch case to launch a browser. Supported browsers: chrome, firefox, safari, edge, opera. Print a message for unsupported browsers.
		/*String browser="chromee";
		
		switch(browser.toLowerCase().trim()) {
		case "chrome": System.out.println("Launch chrome"); break;
		case "safari": System.out.println("Launch safari"); break;
		case "firefox": System.out.println("Launch firefox"); break;
		case "edge": System.out.println("Launch edge"); break;
		default: System.out.println("Unsupported browser"); break;
		}*/
		
		//Assignment 2: Day of the Week.Write a switch case program that prints the name of the day when a number from 1 to 7 is given.
		/*Byte week=8;
		switch (week) {
		case 1: System.out.println("Sunday"); break;
		case 2: System.out.println("Monday"); break;
		case 3: System.out.println("Tuesday"); break;
		case 4: System.out.println("Wednusday"); break;
		case 5: System.out.println("Thursday"); break;
		case 6: System.out.println("Friday"); break;
		case 7: System.out.println("Saturday"); break;
		default:System.out.println("Enter a number between 0-7");break;
		}*/
		
		//Assignment 3: Vowel or Consonant.Write a switch case program to check whether a character is a vowel (a, e, i, o, u) or a consonant.
		
		/*char vowel='Z';
		switch (vowel) {
		case 'a'|'A': System.out.println(vowel+" is a vowel"); break;
		case 'e'|'E': System.out.println(vowel+" is a vowel"); break;
		case 'i'|'I': System.out.println(vowel+" is a vowel"); break;
		case 'o'|'O': System.out.println(vowel+" is a vowel"); break;
		case 'u'|'U': System.out.println(vowel+" is a vowel"); break;
		default: System.out.println(vowel+" is a consonant"); break;
		}
		*/	
		
		//Assignment 4: User Roles. Create a switch case that prints the permissions based on user roles.
		/*String userRole="admin";
		
		switch(userRole.toLowerCase().trim()) {
		case "admin": System.out.println("Full access"); break;
		case "viewer": System.out.println("Read-Only"); break;
		case "editor": System.out.println("Edit access"); break;
		default: System.out.println("Enter a valid role"); break;
		}*/
		
		//Assignment 5: OS Selection.Write a switch case to detect the Operating System type.
		/*String OS="opera";
		
		switch(OS.toLowerCase().trim()) {
		case "windows": System.out.println("It's Windows"); break;
		case "mac": System.out.println("It's Mac"); break;
		case "linux": System.out.println("It's Linux"); break;
		default: System.out.println("Invalid OS selection"); break;
		}*/
		
		//Assignment 6: Payment Mode.Write a switch statement for payment methods.
		/*String paymentMode="UPI";
		
		switch(paymentMode.toLowerCase().trim()) {
		case "upi": System.out.println("Payment is done using UPI"); break;
		case "credit": System.out.println("Payment is done using credit"); break;
		case "debit": System.out.println("Payment is done using debit"); break;
		case "paypal": System.out.println("Payment is done using paypal"); break;
		case "netbanking": System.out.println("Payment is done using netbanking"); break;
		default: System.out.println("Invalid payment mode selection"); break;
		}*/
		
		//Assignment 7: Environment Config.Based on the environment passed, print the URL used for testing.
		/*String env="dev";
		
		switch(env.toUpperCase().trim()) {
		case "ST": System.out.println("https://st.yoursite.com"); break;
		case "SIT": System.out.println("https://sit.yoursite.com"); break;
		case "UAT": System.out.println("https://uat.yoursite.com"); break;
		case "STAGE": System.out.println("https://stage.yoursite.com"); break;
		case "PROD": System.out.println("https://prod.yoursite.com"); break;
		default: System.out.println("Enter the valid environment"); break;
		}*/
		
		//Assignment 8: Department Info.Pass an employee department name and print a message.
		String department="cs";
		
		switch(department.toUpperCase().trim()) {
		case "CS": System.out.println("Welcome to the CS department"); break;
		case "ENTC": System.out.println("Welcome to the ENTC department"); break;
		case "CHEM": System.out.println("Welcome to the CHEM department"); break;
		case "MECH": System.out.println("Welcome to the MECH department"); break;
		case "IT": System.out.println("Welcome to the IT department"); break;
		default: System.out.println("Enter the valid department"); break;
		}
	}

}

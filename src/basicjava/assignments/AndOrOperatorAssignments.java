package basicjava.assignments;

public class AndOrOperatorAssignments {

	public static boolean printMessage() {
		System.out.println("Inside printMessage()");
		return true;
	}
	
	public static void main(String[] args) {
		/*Assignment 1: Voter Eligibility. Write a program to check if a person is eligible to vote:
		- The person should be 18 or older.
		- The person must be a citizen of the country.
		Use both & and && to show the difference in behavior.*/
		/*
		int age=18;
		boolean isCitizen= true;
		if(age >= 18 && isCitizen) {
			 System.out.println("eligible for vote");
		}
		else {
			System.out.println("not eligible");
		}
		
		if(age >= 18 & isCitizen) {
			 System.out.println("eligible for vote");
		}
		else {
			System.out.println("not eligible");
		}*/
		
		/*Assignment 2: Login Check
		Assume two boolean values:
		boolean isUsernameCorrect = true;
		boolean isPasswordCorrect = false;
		Use:
		- & and && to print whether login is successful or not.
		- | and || to explore the behavior when one of the credentials is correct.*/
		
		boolean isUsernameCorrect = true;
		boolean isPasswordCorrect = true;
		
		if(isUsernameCorrect & isPasswordCorrect) {
			System.out.println("login is successful");
		}
		else {
			System.out.println("login failed");
		}
		
		if(isUsernameCorrect && isPasswordCorrect) {
			System.out.println("login is successful");
		}
		else {
			System.out.println("login failed");
		}
		
		if(isUsernameCorrect | isPasswordCorrect) {
			System.out.println("At least one of the credential is correct");
		}
		else {
			System.out.println("both credentials are correct");
		}
		
		if(isUsernameCorrect || isPasswordCorrect) {
			System.out.println("At least one of the credential is correct");
		}
		else {
			System.out.println("both credentials are correct");
		}
		
		/*Assignment 3: Discount Eligibility
		A user is eligible for a discount if:
		- Their total purchase amount is above 1000
		- OR they are a premium member
		Use || and | to check discount eligibility.*/
		/*int amount= 1000;
		boolean isPremium= true;
		
		if(amount>=1000 | isPremium) {
			System.out.println("Eligible for discount");
		}
		else {
			System.out.println("no discount");
		}
		
		if(amount>=1000 || isPremium) {
			System.out.println("Eligible for discount");
		}
		else {
			System.out.println("no discount");
		}*/
		
		/*Assignment 4: Find the Greatest of Four Numbers
		Write a program to find the greatest of four numbers using logical && and if-else.*/
		//done in seperate java program
		
		/*Assignment 5: Short-Circuit Behavior
		Create a method printMessage() that prints a message and returns true. Use this method
		in:
		if (x > 5 || printMessage())
		Then change to:
		if (x > 5 | printMessage())
		Observe the output difference.*/
		
		int x=10;
		if (x > 5 || printMessage()) {
			System.out.println("condition pass");
		}
		
		if (x > 5 | printMessage()) {
			System.out.println("condition pass");
		}
				
		
		/*Assignment 6: Access Control
		A user can access a secure area if:
		- They are an admin
		- OR (they are a user AND their access level is above 5)
		Write boolean logic using isAdmin, isUser, accessLevel.*/
		
		boolean isAdmin=true;
		boolean isUser=true;
		int accessLevel=4;
		
		if(isAdmin | (isUser && accessLevel>5)) {
			System.out.println("Access granted to secure area");
		}
		else {
			System.out.println("restricted access");
		}


	}

}

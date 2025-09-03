package basicjava.assignments;

public class IfElseStatementsTest {

	public static void main(String[] args) {
	
	/*2. Write a Java program to test a number is positive or negative.*/
	
	int num=0;
	
	while(true) {
		 if(num==0) {
		 System.out.println("The given number is neither positive nor negative");
		 break;
		 }
		 else if(num>0) {
			 System.out.println("The given number is positive");
			 break;
		 }
		 else {
			 System.out.println("The given number is negative");
			 break;
		 }
	 }
	
	 System.out.println("-------------------------------");
	
	 /* WAP to check number is odd or even using If - Else*/ 
	  int j=10;
	  if(j%2==0) {
		  System.out.println("The given number is even number");
	  }
	  else {
		  System.out.println("The given number is odd number");
	  }
	  
	  System.out.println("-------------------------------");
	  
	 /* WAP to book the specific type of car from the Uber app using Switch - Case.
	  * Car Type: Mini, Sedan, SUV, Premium. If user passes wrong car type, print please select the right car type*/
	  String carType="Mini";
	  
	  switch (carType.toLowerCase().trim()) {
	  
	  case "mini":System.out.println("Book a mini car");break;
	  
	  case "sedan":System.out.println("Book a sedan car");break;
	  
	  case "premium":System.out.println("Book a premium car");break;
	  
	  case "suv":System.out.println("Book a suv car");break;
	  
	  default:System.out.println("please select the right car type");break;
	  }
	  
	  System.out.println("-------------------------------");
	 
	  /* WAP to launch browsers using If-ElseIf--Browser: Chrome/Firefox/IE/Safari--If user passes wrong browser, print please pass the right browser name*/
	  
	  String browser="firefoxx";
	  
	  if(browser.toLowerCase().trim().equals("chrome")) {
		  System.out.println("launch chrome browser");
	  }
	  else if(browser.toLowerCase().trim().equals("edge")){
		  System.out.println("launch edge browser");
	  }
	  else if(browser.toLowerCase().trim().equals("safari")){
		  System.out.println("launch safari browser");
	  }
	  else if(browser.toLowerCase().trim().equals("firefox")){
		  System.out.println("launch firefox browser");
	  }
	  else {
		  System.out.println("please pass the right browser name");
	  }
	  
	  System.out.println("-------------------------------");
	  
	 /*WAP to define the interest rate on the basis of Loan type using Switch Case-- Loan Type: Car Loan, Housing Loan, Personal Loan, Education Loan*/
	 /* For Housing Loan, if user’s salary is less than 35000 USD - print : NOT APPLICABLE FOR Housing Loan*/
	  
	  String loanType="housing";
	  int salary=28000;
	  switch (loanType.toLowerCase().trim()) {
	  
	  case "car":System.out.println("Interest Rate for Car Loan: 7.5%");break;
	  
	  case "housing":System.out.println("Interest Rate for Housing Loan: 6.8%");
	  					if(salary<35000) {
	  						System.out.println("Not applicable for housing loan");
	  					}
	  					else {
	  						System.out.println("Applicable for housing loan");
	  					}
	  					break;
	  case "personal":System.out.println("Interest Rate for Personal Loan: 11.5%");break;
	  
	  case "education":System.out.println("Interest Rate for Education Loan: 4.5%");break;
	  
	  default:System.out.println("please select the right loan type");break;
	    
	  
	  /* public class LoanInterest {
    public static void main(String[] args) {
        String loanType = "Housing Loan";
        double salary = 30000;
        double interestRate;

        switch (loanType) {
            case "Car Loan":
                interestRate = 6.5;
                break;
            case "Housing Loan":
                if (salary < 35000) {
                    System.out.println("NOT APPLICABLE FOR Housing Loan");
                    return;
                }
                interestRate = 7.5;
                break;
            case "Personal Loan":
                interestRate = 10.0;
                break;
            case "Education Loan":
                interestRate = 8.0;
                break;
            default:
                System.out.println("Invalid loan type");
                return;
        }

        System.out.println("Interest rate for " + loanType + " is " + interestRate + "%");
    }
} 
	   * */
}
	  
	  
	  System.out.println("-------------------------------");
	  
	 
}
}

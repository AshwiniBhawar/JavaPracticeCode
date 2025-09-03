package basicjava.assignments;

public class ConstructorBank {
	
	//Create a Java class named "BankAccount" with the following instance variables:accountNumber (String),balance (double)
	private String accountNumber;
	private double balance;
	
	//Create a constructor for the BankAccount class that takes in the accountNumber and balance as parameters and initializes the instance variables.
	public ConstructorBank(String accountNumber, double balance) {
		super();
		this.accountNumber = accountNumber;
		this.balance = balance;
	}
	
	//Create a method in the BankAccount class named "deposit" that takes in a double value as a parameter and adds it to the balance instance variable.
	public double deposite(double value) {
		if(value >0){
		balance=balance+ value;
		System.out.println("Deposited amount: " +value+ "| New Balance: "+ balance);
		}
		else {
			System.out.println("Invalid amount");
		}
		return balance;
	}
	//Create a method in the BankAccount class named "withdraw" that takes in a double value as a parameter and subtracts it from the balance instance variable.

	public double withdraw(double value) {
		if(value >0 && value<=balance){
			balance=balance- value;
			System.out.println("Withdraw amount: " +value+ "| New Balance: "+ balance);
		}
		else{
			System.out.println("Invalid or insufficinet amount");
		}
		return balance;
	}
	//Create a main method that creates an instance of the BankAccount class using the constructor and performs multiple deposits and withdrawals using the deposit and withdraw methods. Print out the updated balance after each transaction.
	public static void main(String[] args) {
		ConstructorBank cb= new ConstructorBank("1234567890", 20000);
		cb.deposite(2000);
		cb.withdraw(1000);
		cb.deposite(0);
		cb.withdraw(25000);
	}
}

package basicjava.assignments;

public class EncapsulationBankAccount {

	//Create a class called "BankAccount" with the following private attributes: accountNumber (String), balance (double), and owner (String).
	private String accountNumber;
	private double balance;
	private String owner;
	
	//Create getter and setter methods for each attribute.
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	public String getOwner() {
		return owner;
	}
	public void setOwner(String owner) {
		this.owner = owner;
	}

	//Write a method called "deposit" that takes a double parameter and adds it to the balance.
	public void deposit(double value) {
		if (value > 0) {
		balance=balance + value;
		System.out.println("Deposited amount is: "+value);
		}
		else {
			System.out.println("Invalid amount");
		}
	}
	
	//Write a method called "withdraw" that takes a double parameter and subtracts it from the balance.
	public void withdraw(double value) {
			if (value > 0  && value<= balance) {
			balance=balance - value;
			System.out.println("Withdraw amount is: "+value);
			}
			else {
				System.out.println("Invalid or insufficient amount");
			}
	}
	
	//Write a method called "printStatement" that prints out the account number, owner name, and balance.
	public void printStatement() {
		
		System.out.println("************Bank Account Statement*************");
		System.out.println("Name of the owner: "+owner);
		System.out.println("Account number is: "+accountNumber);
		System.out.println("Balance is: "+balance);
		System.out.println("-----------------------------------------------");
	}
	
}

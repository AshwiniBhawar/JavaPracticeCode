package basicjava.assignments;

public class EncapsulationBankTest {

	public static void main(String[] args) {
	
	//Create an instance of the "BankAccount" class and set its attributes using the setter methods.
	EncapsulationBankAccount ba= new EncapsulationBankAccount();
	ba.setOwner("Ash");
	ba.setAccountNumber("1234567890");
	ba.setBalance(20000);
	
	//Call the "deposit" methods to modify the balance of the account.
	ba.deposit(5000);
	
	//Call the "printStatement" method to verify that the data was set correctly.
	ba.printStatement();
	
	//Call the "withdraw" methods to modify the balance of the account.
	ba.withdraw(2000);
	
	//Call the "printStatement" method to verify that the data was set correctly.
	ba.printStatement();
}
}
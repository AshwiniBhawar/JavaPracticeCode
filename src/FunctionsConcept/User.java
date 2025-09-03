package FunctionsConcept;

public class User {
	
	public int getUserBillAmount(String userName) {
		System.out.println("Getting bill amount for: "+userName);
		int amount=-1;
		if(userName.equals("Tom")) {
			//return 1000;
			amount= 1000;
		}
		else if (userName.equals("Shila")) {
			//return 1200;
			amount= 1200;
		}
		else if (userName.equals("Priya")) {
			//return 500;
			amount= 500;
		}
		else{
			System.out.println("User not found..."+userName);
			//return -1;
		}
		
		return amount;
	}

	public static void main(String[] args) {
		
		User u1= new User();
		int billAmount=u1.getUserBillAmount("Priya");
		System.out.println(billAmount);
		if(billAmount<0) {
			System.out.println("no need to generate the invoice..");
		}
		else {
			System.out.println("send the invoice..");
		}
	}

}

package BuilderPattern;

public class AmazonTest {
	
	//method chaining: actions of methods...
	
	public static void main(String[] args) {
	 Shopping shop=new Shopping();
	 shop
	 	.login("tester@automation.com","automation1234")
	 		.search("macbook")
	 			.addToCart("macbook pro")
	 				.makingPayment("xyz@icici.com")
	 					.generateOrder()
	 						.logOut();
	 
	 shop.trackOrder(shop.orderId);
	 
	 System.out.println("----------------------------");
	 
	 shop
	 	.login("tester@automation.com","automation1234")
	 		.search("samsung",20000)
	 			.addToCart("samsung galaxy")
	 						.logOut();
	 
	 System.out.println("----------------------------");
	 
	 shop
	 	.login("tester@automation.com","automation1234")
	 		.makingPayment("1234 1234 1234 1234",100)
	 			.logOut();
	 
	 System.out.println("----------------------------");
	 
	 shop
	 	.login("tester@automation.com","automation1234")
	 		.logOut();
	 
	 System.out.println("----------------------------");
	 
	 shop
	 	.login("tester@automation.com","automation1234");
	 
	 System.out.println("----------------------------");
	 shop
	 	.logOut();
	}
	
}

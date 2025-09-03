package BuilderPattern;

public class Shopping {
	int orderId;
	
	public Shopping login() {
		System.out.println("login to app");
		return this;
	}
	
	public Shopping login(String username, String pass) {
		System.out.println("login with credentials: "+ username+ ":" +pass);
		return this;		//return current class object with this keyword
	}

	public Shopping search() {
		System.out.println("default serach with deafult products..");
		return this;
	}
	
	public Shopping search(String productName) {
		System.out.println("serach with product name.."+productName);
		return this;
	}
	
	public Shopping search(String productName, int price) {
		System.out.println("serach with deafult products.."+productName+" and price.."+price);
		return this;
	}
	
	public Shopping addToCart(String productName) {
		System.out.println("adding to cart: "+productName);
		return this;
	}
	
	public Shopping makingPayment(String upi) {
		System.out.println("making payment via: "+upi);
		return this;
	}
	
	public Shopping makingPayment(String cc, int cvv) {
		System.out.println("making payment cc: "+ cc + ":" + cvv);
		return this;
	}
	
	public Shopping generateOrder() {
		orderId=12345;
		System.out.println("your order id is:"+orderId);
		return this;
	}
	
	public Shopping sendEmailNotification() {
		System.out.println("sending email...");
		return this;
	}
	
	public Shopping logOut() {
		System.out.println("logout from application");
		return this;
	}
	
	public void trackOrder(int orderId) {
		System.out.println("tracking the order:"+orderId);
	}
}

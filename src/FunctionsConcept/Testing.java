package FunctionsConcept;

public class Testing {

	int a; // instance variable/object
	static String name; // static variable/class variable

	// Method Overloading: Poly(Many)+ Morphism(forms): CompileTime (Static)
	// Polymorphism/binding
	// within same class when you have multiple methods
	// 1.with the same class name
	// 2.with the different number of parameters
	// 3.with the different sequence of the parameters(if number of parameters are
	// same)
	// 4.return type does not matter

	public void test() { 						// 0 param
		System.out.println("test method");
	}

//	public int test() { 						//0 
//		System.out.println("test method"); ---- duplicate method
//		return 100; 
//	}
	
	public void test(int a) { 					// 1 param
		System.out.println("test method: "+a);
	}
	
	public void test(String a) { 				// 1 param
		System.out.println("test method: "+a);
	}

	public void test(int a, int b) { 			// 2 param
		System.out.println("test method: "+a+b);
	}
	
	public void test(String a, int b) { 		// 2 param
		System.out.println("test method: "+a+b);
	}
	
	public void test(double a, int b, double c) { 		// 3 param
		System.out.println("test method: "+a+b+c);
	}
	
	//login:
	public void login() {
		
	}
	public void login(String uname, String password) {
		
	}
	public void login(String uname, String password, String socialMedia) {
	
	}
	
	//search:
	public void search() {
			
	}
	public void search(String name, String brand) {
			
	}
	public void search(String name, String brand,int price) {
		
	}
	
	//payment:
	public void makePayment() {
				
	}
	public void makePayment(String cc, int cvv) {
				
	}
	public void makePayment(String cc, int cvv, int otp) {
			
	}
	public void makePayment(String username, String password, int otp) {
		
	}
	
	//booking uber:
	//AC: booking feature:
	//payment:
	public void booking(String stPoint, String endPoint) {
					
	}
	public void booking(String stPoint, String endPoint, String carType) {
					
	}
	public void booking(String stPoint, String endPoint, String carType, int passenger) {
				
	}
		
	public static void main(String[] args) {

		Testing obj= new Testing();
		obj.test();
		obj.test(10);
		obj.test("Selenium");
		obj.test("Cypress", 100);
	}

}

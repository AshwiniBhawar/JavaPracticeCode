package ClassConcept;

public class Test {

	static int price;
	static String name;
	static int bill;
	static boolean flag;
	public static void main(String[] args) {
		
		// Java is not pure object oriented i.e partially object oriented
		//As we can access static variables with classname instead of acccessing it through object ref variable
		
		System.out.println(Test.price);
		System.out.println(Test.name);
		System.out.println(Test.bill);
		System.out.println(Test.flag);
		

	}

}

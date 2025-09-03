package FunctionsConcept;

public class Employee {

	//methods/function: it's a block which contains business logic
	//can not create a function/method inside a function/method
	//create method within the class
	
	//1. no input & no return:	follow camal case to write method name
	//name:test
	//no return:void
	public void test() {
		System.out.println("test method");
		return;								//return nothing
	}
	
	//2. no input & some return:	
	//return type: String
	public String getTrainerName() {
		System.out.println("getting your trainer name.....");
		String name="Naveen";
		return name;								//return type String
	}
	
	public int getStudentMarks() {
		System.out.println("Getting final marks");
		int a=10;
		int b=20;
		int c=-5;
		int finalMarks=a+b+c;
		return finalMarks;							//return type int
	}
	
	public boolean isElementExist() {
		System.out.println("checking ele exist");
		return true;								//return type boolean
	}
	
	public void clickElement(String ele) {
		System.out.println("Click on ele:"+ ele);
	}
	
	public void sendKeys(String ele,String val) {
		System.out.println("fill on ele:"+ ele+" with value:"+val);
	}
	
	//3. some input & some return:	
	//parameters:2
	//return type: int
	public int addFunction(int a, int b) {			//parameters
		System.out.println("adding 2 numbers...");
		int sum=a+b;
		return sum;
	}
	
	public static void main(String[] args) {			//caller method- a method calling another method
		System.out.println("main method");
		//create the object of this class
		Employee e1= new Employee();
		e1.test();
		String name=e1.getTrainerName();
		if(name.equals("Naveen")) {
			System.out.println("lets open NAL");
		}
		System.out.println(name);
		System.out.println(e1.getTrainerName());
		
		int marks=e1.getStudentMarks();
		System.out.println(marks);
		
		boolean value=e1.isElementExist();
		if(value) {
			System.out.println("click on it....");
		}
		else {
			System.out.println("element not found");
		}
		
		int addition1=e1.addFunction(10, 20);	//arguments/values: call by value(calling a function by passing arguments)
		System.out.println(addition1);
	
		int addition2=e1.addFunction(-90, -90);
		System.out.println(addition2);
	}
}

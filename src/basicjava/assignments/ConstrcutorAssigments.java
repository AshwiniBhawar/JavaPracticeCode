package basicjava.assignments;

public class ConstrcutorAssigments {

	public static void main(String[] args) {
		
	//Create a main method that creates two instances of the Person class using the constructor and prints out their information.
	
	ConstructorPerson cp1= new ConstructorPerson("Ash", 30, "female", 5.2);
	System.out.println(cp1.toString());
	
	ConstructorPerson cp2= new ConstructorPerson("Kiran", 32, "male", 5.6);
	System.out.println(cp2.toString());
	
	}

}

package basicjava.assignments;

public class ConstructorPerson {
	

	//Create a Java class named "Person" with the following instance variables:name (String),age (int),gender (char),height (double)
	
	private String name;
	private int age;
	private String gender;
	private double height;
	
	//Create a constructor for the Person class that takes in the name, age, gender, and height as parameters and initializes the instance variables.

	public ConstructorPerson(String name, int age, String gender, double height) {
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.height = height;
	}

	@Override
	public String toString() {
		return "ConstructorPerson [name=" + name + ", age=" + age + ", gender=" + gender + ", height=" + height + "]";
	}

	

}

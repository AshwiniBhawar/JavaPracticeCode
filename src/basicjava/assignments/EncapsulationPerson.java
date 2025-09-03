package basicjava.assignments;

public class EncapsulationPerson {
	

	//Create a class called "Person" with the following private attributes: name (String), age (int), and gender (String).
	private String name;
	private int age;
	private String  gender;
	
	//Write a method called "printInfo" that prints out the name, age, and gender of the person.
	public void printInfo(){
		
		System.out.println("Name of the person is: "+ name);
		System.out.println("Age of the person is: "+ age);
		System.out.println("Gender of the person is: "+ gender);
	}
	
	//Create getter and setter methods for each attribute.
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	

}

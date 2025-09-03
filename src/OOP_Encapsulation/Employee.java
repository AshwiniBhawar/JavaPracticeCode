package OOP_Encapsulation;

//pojo- plain old java object
public class Employee {
	 private String name;
	 private int age;
	 private double salary;
	 private boolean isActive;

	//Constructor 
	 public Employee(String name, int age, double salary, boolean isActive) {	//Constructor is helping to assign the initial values
		this.name = name;
		//this.age = age;
		if(age>=18) {
			 this.age=age;
		 }
		else {
			 System.out.println("age conanot be less than 18");
		 }
		this.salary = salary;
		this.isActive = isActive;
	}

	//public getter and setter:
	 public String getName() {
		 return name;
	 }
	 
	 public void setName(String name) {
		 this.name=name;	//G=L
	 }
	 
	 public int getAge() {
		 return age;
	 }
	 
	 public void setAge(int age) {
		 //G=L
		 if(age>=18) {
			 this.age=age;
		 }
		 else {
			 System.out.println("age conanot be less than 18");
		 }
		 }
	 
	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public static void main(String[] args) {
	
//		Employee e1= new Employee();	
//		e1.name="Ash";						//private members can be accessible within the class
//		e1.age=20;
//		e1.salary=30.33;
//		e1.isActive=true;
		
}
}
package basicjava.assignments;

public class ConstructorEmployee {
	
		//Create a Java class named "Employee" with the following instance variables:id (int),name (String),salary (double)
		private int id;
		private String name;
		private double salary;
		
		//Create a constructor for the Employee class that takes in the id, name, and salary as parameters and initializes the instance variables.
		public ConstructorEmployee(int id, String name, double salary) {
			this.id = id;
			this.name = name;
			this.salary = salary;
		}

		//Create getter methods for each of the instance variables.
		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public double getSalary() {
			return salary;
		}

		public void setSalary(double salary) {
			 this.salary=salary;
		}
		
		//Create a main method that creates an instance of the Employee class using the constructor, 
		//prints out the employee's information using the getter methods, and gives the employee a 10% raise using 
		//the setter method for the salary instance variable.
		
		public static void main(String[] args) {
			
			ConstructorEmployee emp1= new ConstructorEmployee(1,"Ash",25000);
			
			System.out.println("===================Employee1 details====================");
			System.out.println("ID : "+ emp1.getId());
			System.out.println("Name : "+ emp1.getName());
			System.out.println("Salary : "+emp1.getSalary());
			
			double newSalaryEmp1= emp1.getSalary() +emp1.getSalary() * 0.10;
			emp1.setSalary(newSalaryEmp1);
			
			System.out.println("Updated salary after 10% raise  : "+emp1.getSalary());
			
			
			ConstructorEmployee emp2= new ConstructorEmployee(2,"Kiran",100000);
			
			System.out.println("===================Employee2 details====================");
			System.out.println("ID : "+ emp2.getId());
			System.out.println("Name : "+ emp2.getName());
			System.out.println("Salary : "+emp2.getSalary());
			
			double newSalaryEmp2= emp2.getSalary() + emp2.getSalary() * 0.10;
			emp2.setSalary(newSalaryEmp2);
			
			System.out.println("Updated salary after 10% raise  : "+emp2.getSalary());
		}

		

}

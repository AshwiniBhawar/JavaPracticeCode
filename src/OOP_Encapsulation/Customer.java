package OOP_Encapsulation;

public class Customer {
	 private String name;
	 private int age;
	 private double salary;
	 private boolean isActive;
	 
	 public void setName(String name, int age, double salary, boolean isActive) {
		 this.name=name;	//G=L
		 this.salary = salary;
		 this.isActive = isActive;
		 this.age=age;
	 }
	 
	 public int getAge() {
		 return age;						
	}
	 public String getName() {
		 return name;						
	}
	 public double getSalary() {
		 return salary;						
	}
	 public boolean isActive() {
		 return isActive;						
	}
	 
}

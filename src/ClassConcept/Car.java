package ClassConcept;

public class Car {
	//non static var, instance var
	String name;
	int price;
	String licenseNumber;
	String model;
	
	//static var, class variable
	static final int wheels=4;	//Common memory allocation. object will never store any static variable
	
	public static void main(String[] args) {
		
		int i=10;	//local variable--stack memory
		//local variable can not be static
		
		Car c1= new Car();		//object creation/instantiation of class
		c1.name="BMW";
		c1.price=40;
		c1.licenseNumber="ABC123ride";
		c1.model="X3";
		//c1.wheels=4;			//This is common property.Unnecessary space is taken in the memory
		
		Car c2= new Car();
		c2.name="Audi";
		c2.price=50;
		c2.licenseNumber="FEG123ride";
		c2.model="A6";
		//c2.wheels=4;
		
		Car c3= new Car();
		c3.name="Honda";
		c3.price=40;
		c3.licenseNumber="PQR123ride";
		c3.model="Civic4";
		//c3.wheels=4;
		
		//how to access static variables?
		//1.access directly:
		System.out.println(wheels); //4
		
		//2.Using classname
		System.out.println(Car.wheels); //4
		
		//3.using the object reference name?
		System.out.println(c1.wheels); //4
		
		//Car.wheel=6;			---If the variable is not final then it will change the value in CMA
		
		System.out.println(c1.name+" "+c1.price+" "+c1.licenseNumber+" "+c1.model+" "+Car.wheels);
		System.out.println(c2.name+" "+c2.price+" "+c2.licenseNumber+" "+c2.model+" "+Car.wheels);
		System.out.println(c3.name+" "+c3.price+" "+c3.licenseNumber+" "+c3.model+" "+Car.wheels);
	}

}

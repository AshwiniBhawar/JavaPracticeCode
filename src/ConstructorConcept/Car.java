package ConstructorConcept;

public class Car {
	String name;
	int price;
	String model;
	String licensePlate;
	public static int wheels=4;
	
	//add one default const../hodeen const..
	
	//AC:
	//name
	//name, price
	//name, liceseNumber
	//name, price,licenseNumber, model
	//no car info--no need to create the object :  no default const
	
	public Car(){
		
	}
	
	public Car(String name) {
		this.name = name;
	}

	public Car(String name, int price) {
		this.name = name;
		this.price = price;
	}

	public Car(String name, String licensePlate) {
		this.name = name;
		this.licensePlate = licensePlate;
	}

	public Car(String name, int price, String licensePlate,String model) {
		super();
		this.name = name;
		this.price = price;
		this.model = model;
		this.licensePlate = licensePlate;
	}

	public static void main(String[] args) {
	
		Car c1= new Car("Audi");
		Car c2= new Car("BMW", 50);
		Car c3= new Car("Honda","4535353");
		Car c4= new Car("Audi",2,"23e213213","x1");
		
		System.out.println(c2.name+" "+c2.price+" "+c2.licensePlate+" "+c2.model);
		c2.licensePlate="123131";
		c2.model="X5";
		System.out.println(c2.name+" "+c2.price+" "+c2.licensePlate+" "+c2.model);
		
		System.out.println(c1.name+" "+c1.price+" "+c1.licensePlate+" "+c1.model);
		Car c5= new Car("Dock",10);
		System.out.println(c5.name+" "+c5.price+" "+c5.licensePlate+" "+c5.model);
		c5=c1;
		System.out.println(c5.name+" "+c5.price+" "+c5.licensePlate+" "+c5.model);
	}

}

package basicjava.assignments;

public class ConstructorCar {
	
		//Create a Java class named "Car" with the following instance variables:make (String),model (String),year (int)
		private String make;
		private String model;
		private int year;

		//Create a constructor for the Car class that takes in the make, model, and year as parameters and initializes the instance variables.
		public ConstructorCar(String make, String model, int year) {
			this.make = make;
			this.model = model;
			this.year = year;
		}		

		//Create a default constructor for the Car class that sets the make, model, and year to "Unknown".
		
		public ConstructorCar() {
			this.make = "unknown";
			this.model = "unknown";
			this.year = 0;
		}
		

		@Override
		public String toString() {
			return "Car Information : [make=" + make + ", model=" + model + ", year=" + year + "]";
		}

		//Create a main method that creates three instances of the Car class using both constructors and prints out their information.
		public static void main(String[] args) {
			
			ConstructorCar cc1= new ConstructorCar();
			System.out.println(cc1.toString());
			
			ConstructorCar cc2= new ConstructorCar("Honda","Covic Sports",2022);
			System.out.println(cc2.toString());
			
			ConstructorCar cc3= new ConstructorCar("BMW","5 Series",2015);
			System.out.println(cc3.toString());
			
		}

		

		

}

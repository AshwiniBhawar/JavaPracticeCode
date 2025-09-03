package basicjava.assignments;

public class ConstructorRectangle {
	
	//Create a Java class named "Rectangle" with the following instance variables:length (double), width (double)
	
	public double length;
	public double width;
	public double area;
	
	//Create a default constructor for the Rectangle class that sets both the length and width to 0.0.
	public ConstructorRectangle() {
		this.length = 0.0;
		this.width = 0.0;
	}
	
	//Create a constructor for the Rectangle class that takes in the length and width as parameters and initializes the instance variables.
	public ConstructorRectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}

	//Create a method in the Rectangle class named "calculateArea" that returns the area of the rectangle (length * width).
	public void calculateArea() {
		System.out.println("Length  is: "+length+" and Width  is: "+width);
		
		area=length*width;
		
		System.out.println("The area of rectangle is : "+area);
		System.out.println("=================================================");
	}
	
	//Create a main method that creates two instances of the Rectangle class using both constructors, calculates and prints out their respective areas.
	public static void main(String args[]) {
		ConstructorRectangle cr1= new ConstructorRectangle();
		cr1.calculateArea();
		
		ConstructorRectangle cr2= new ConstructorRectangle(10,20);
		cr2.calculateArea();
	}
}

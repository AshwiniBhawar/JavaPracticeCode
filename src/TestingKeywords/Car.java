package TestingKeywords;

public class Car extends Vehicle{
	int price=23000;
	int speed=100;
	
	public Car() {
		this(100,200);
		System.out.println("Car class default constructor");
	}
	
	public Car(int i) {
		//this(i,100);
		System.out.println("Car class params constructor "+i);
	}
	
	public Car(int i,int j) {
		System.out.println("Car class two params constructor "+(i+j));
	}
	
	
	
	public void start() {
		System.out.println("Car----Start");
	}
	
	public void stop() {
		System.out.println("Car----Stop");
	}
}

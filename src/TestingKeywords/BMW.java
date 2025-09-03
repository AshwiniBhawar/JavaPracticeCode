package TestingKeywords;

public class BMW extends Car{
	int speed=200;
	int price=23000;
	
	public BMW() {
		super();
		System.out.println("BMW class default constructor");
	}
	
	public BMW(int i) {
		super(i);
		System.out.println("BMW class params constructor "+i);
	}
	
	public BMW(int i,int j) {
		super(100);
		System.out.println("BMW class two params constructor "+(i+j));
	}
	
	public void getFinalSpeed() {
		int carSpeed=super.speed;
		System.out.println("Car speed:"+carSpeed);  //100
		System.out.println("BMW speed:"+speed);  //200
	}
	
	@Override
	public void start() {
//		Car c=new Car();
//		c.start();
		super.start();
		System.out.println("BMW----Start");
		System.out.println(super.price);
	}
	
	public void display() {
		System.out.println(super.speed);		//100
		System.out.println(speed);				//200
		super.start();							//car start
		stop();									//car stop
		start();								//bmw start
		System.out.println(super.speed);		//100
		super.start();							//car start
	}
}

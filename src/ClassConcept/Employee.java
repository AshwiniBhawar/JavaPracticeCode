package ClassConcept;

public class Employee {
	
	//class properties, class variables
	String name;
	String designation;
	int id;
	String dept;
	boolean isPermanent;
	
	public static void main(String[] args) {
		int emp;
		//class --blueprint, template, category for all the objects
		//Human --name,age,height
		//Laptop -- name,brand, price, color, RAM
		//Employee --name,designation,city, dept,manager
		//objects are always unique
		
		//Create the object: using new keyword
		Employee obj= new Employee();
		
		//Employee --class
		//obj -- object reference variable;type of the object: employee
		//new Employee(); --object --RHS
		
		System.out.println(obj.name);	//null
		System.out.println(obj.id);		//0
		System.out.println(obj.isPermanent);		//false
		
		System.out.println("--------------------------------");
		
		obj.name="Tom";
		obj.designation="Manager";
		obj.id=100;
		obj.dept="Admin";
		obj.isPermanent=true;		//local variable can not be accessed by obj only class level
		
		
		System.out.println(obj.name);
		System.out.println(obj.designation);
		System.out.println(obj.id);
		System.out.println(obj.dept);
		System.out.println(obj.isPermanent);
		
		System.out.println("--------------------------------");
		
		Employee obj1= new Employee();
		
		obj1.name="Tommy";
		obj1.designation="Team Lead";
		obj1.id=101;
		obj1.dept="QA";
		obj1.isPermanent=false;
		
		System.out.println(obj1.name);
		System.out.println(obj1.designation);
		System.out.println(obj1.id);
		System.out.println(obj1.dept);
		System.out.println(obj1.isPermanent);
		
		//object without reference name: bad practise
		new Employee();					//--new object will be created, but properties will be given to this non ref object.
		new Employee().name ="peter";	//--new object will be created,except name other variables will get default value 
		new Employee().id=500;			//--new object will be created,except id other variables will get default value
		
		Employee obj2= new Employee();
		
		obj2=null;
		
		obj2.name="Ashwini";			//NullPointerException--  if you are accessing anything with null, you will get NPE
		System.out.println(obj2.name);
		
		//memory for objects are typically allocated from RAM--particularly for heap section
		//grabage collector- The JVM will monitor the heap memory and give instructions to the gc to destroy objects from heap that do not have any references or
		//are no longer in use. This mechanism is call deallocation of memory
		
		System.gc();     				//calling the garbage collector programmatically. 
		//It will not gives any guarantee that it will be called(go to heap) as the gc is dependent on instructions of JVM
		//anti-pattern- wrong way of creating an entities
		//anti-patterns are poor programming practices or design choices that appear logical but lead to maintainability issues, bugs, or inefficiency
		
		Employee obj3= new Employee();
		obj3=null;								//obj3 is pointing to null as well as created object on line 83
		obj3=new Employee();					//new object will be created and obj3 will point to newly created object(breaking connection with old obj and null)
	}

}

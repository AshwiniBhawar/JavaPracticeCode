package ConstructorConcept;

public class Employee {
	
	String name;
	int age;
	double salary;
	String dob;
	boolean isActive;
	char gender;
	
	//constructor of the class..
	//will help me to create the object on the basis of the given requirement
	//will help you to initialize the instance variable using this keyword
	//const.. will be called when we create the object; depends on the passing values
	//const.. will have the same name as the classname
	//duplicate count..are not allowed in the class
	//but we can overload the const.. with different params
	//const..will never return anything..no return type..no void
	//const.. is not a function
	//const.. should not have the business logic
	//business logic will be written in the function.. and function will return something
	
	//function vs const
	//func can have any name, but const will have same name as classname
	//funct may or may not return, but const will never return anything
	//funct contains business logic, no business logic in the const
	//const can not be static, func can be static or non static
	//funct will be called using obj ref name/using classname, but const will be called when object is created 
	//func/const.. can be overloaded
	//const is preventing to create unnecessary objects, funtcion will have buss logic
	//const is used to init the instance variables using this keyword.
	
	public Employee() {		//---------Default Constructor--0 para
		System.out.println("const...0 params");
	}
	
	public Employee(int i) {		//---------Constructor with 1 para
		System.out.println("const...1 params" +i);
	}
	
	public Employee(int a, int b) {		//---------Constructor with 2 para
		System.out.println("const...2 params"+a+b);
	}
	
	public void Employee() {}	//--------method
	
	//AC:
	//no info- no employee reg-- no need to create employee with blank info
	//name,age
	//name,age,dob
	//name, age, salary
	//name, age, salary,dob,isActive,gender
	

	public Employee(String name, int age) {	
		//this.G=L
		this.name=name;
		this.age=age;
	}	
	
	public Employee(String name, int age, String dob) {	
		//this.G=L
		this.name=name;
		this.age=age;
		this.dob=dob;
	}
	
	public Employee(String name, int age, double salary, String dob, boolean isActive, char gender) {
		this.name = name;
		this.age = age;
		this.salary = salary;
		this.dob = dob;
		this.isActive = isActive;
		this.gender = gender;
	}
	
	public static void main(String[] args) {
		
//		Employee emp1= new Employee();
//		Employee emp2= new Employee(10);
//		Employee emp3= new Employee(10,20);
		System.out.println("=================================");
		//CRUD:
		
		//Create--POST
		Employee emp4= new Employee("Ash",20);	//1st time: while creating the object: name, age
		
		//Read--GET
		System.out.println(emp4.name+ " "+ emp4.age);
		
		System.out.println(emp4.name+ " "+ emp4.age+" "+emp4.dob+" "+emp4.gender+" "+emp4.salary+" "+emp4.isActive);
		
		//Update--PUT
		emp4.salary=30.22;
		emp4.isActive=true;
		emp4.dob="01-01-1990";
		emp4.gender='F';
		
		System.out.println(emp4.name+ " "+ emp4.age+" "+emp4.dob+" "+emp4.gender+" "+emp4.salary+" "+emp4.isActive);
		
		System.out.println("=================================");
		
		Employee emp6= new Employee("Ash",20, "01-01-1992");
		System.out.println(emp6.name+ " "+ emp6.age+" "+emp6.dob);
		
		System.out.println("=================================");
				
		Employee emp5= new Employee("Ash",20,30.33, "01-01-1992",true, 'F');	//POST
		System.out.println(emp5.name+ " "+ emp5.age+" "+emp5.dob+" "+emp4.gender+" "+emp5.salary+" "+emp5.isActive);	//GET
		emp5.salary=40.33;	//PUT
		System.out.println(emp5.name+ " "+ emp5.age+" "+emp5.dob+" "+emp4.gender+" "+emp5.salary+" "+emp5.isActive);
		
		
		
//		Employee e1= new Employee();	//-- restricting to create unnecessary objects
//		e1.name="Hiro";
//		e1.age=20;
//		
//		Employee e2= new Employee();
//		e2.name="Kiran";
//		e2.age=20;
//		e2.gender='M';
//		
//		Employee e3= new Employee();
//		e3.name="Ash";
//		e3.age=20;
//		e2.gender='F';
//		
//		Employee e4= new Employee();
//		e4.name="Ram";
//		e4.age=20;
	}

	

}

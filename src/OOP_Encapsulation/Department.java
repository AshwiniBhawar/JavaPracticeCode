package OOP_Encapsulation;

public class Department {

	public static void main(String[] args) {
//		Employee e1= new Employee();
//		e1.name="Ash";		--can not access private properties directly outside the class
//		e1.setName("Ash");	
//		e1.setAge(17);
//		e1.setSalary(30.33);
//		e1.setActive(true);
		
		Employee e1= new Employee("Ash", 17, 30.33, true);	//Post : Initial values
		System.out.println(e1.getName()+ " "+e1.getAge()+" "+e1.getSalary()+" "+e1.isActive());	//Get-Read
		
		//setter is helping to update a value for next time
		e1.setAge(20);			//Put/Patch: Update
		System.out.println(e1.getName()+ " "+e1.getAge()+" "+e1.getSalary()+" "+e1.isActive()); //Get-Read
		
		//Employee e2= new Employee("Ash", 20, 30.33, true); 	//If we are not creating setter then unnecessary we are creating new obj to update data(constructor can not be updated)
		//Employee e3= new Employee("Ash B", 17, 30.33, true);
		
		Customer c1= new Customer();			//giving permission to users to create an unnecessary objects
		c1.setName("Test", 20, 30.33, false);
		System.out.println(c1.getName()+ " "+c1.getAge()+" "+c1.getSalary()+" "+c1.isActive());
		c1.setName("Chiya", 0, 0, false);
		System.out.println(c1.getName()+ " "+c1.getAge()+" "+c1.getSalary()+" "+c1.isActive());	//Using method, you need to provide all values while updating the data
	}

}

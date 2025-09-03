package basicjava.assignments;

public class EncapsulationAssignments {

	public static void main(String[] args) {
		//Create an instance of the "Person" class and set its attributes using the setter methods.
		EncapsulationPerson ep= new EncapsulationPerson();
		ep.setName("ash");
		ep.setAge(20);
		ep.setGender("female");
			
		//Call the "printInfo" method to verify that the data was set correctly.
		if(ep.getName().equals("Ash") && ep.getAge()==20 && ep.getGender().equals("female")) {
			System.out.println("Data is verified successfully");
			ep.printInfo();
		}
		else {
			System.out.println("Data is not matching");
		}
		
	}

}

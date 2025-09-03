package ClassConcept;

public class UserThreeObjects {
	String name;
	int age;
	String city;
	public static void main(String[] args) {
		UserThreeObjects u1= new UserThreeObjects();
		u1.name="Abhi";
		u1.age=20;
		u1.city="Pune";
		
		UserThreeObjects u2= new UserThreeObjects();
		u2.name="Rani";
		u2.age=25;
		u2.city="Mumbai";
		
		UserThreeObjects u3= new UserThreeObjects();
		u3.name="Kiran";
		u3.age=30;
		u3.city="New york";
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//A
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//R
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println("-----------------------------");
		
		u1=u2;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//R
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println("-----------------------------");
		
		u2=u3;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//K
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println("-----------------------------");
		
		u3=u1;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//K
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//R
		System.out.println("-----------------------------");
	}

}

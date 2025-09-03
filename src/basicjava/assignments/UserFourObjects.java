package basicjava.assignments;

public class UserFourObjects {
	String name;
	int age;
	String city;
	
	public static void main(String[] args) {
		UserFourObjects u1= new UserFourObjects();
		u1.name="Abhi";
		u1.age=20;
		u1.city="Pune";
		
		UserFourObjects u2= new UserFourObjects();
		u2.name="Rani";
		u2.age=25;
		u2.city="Mumbai";
		
		UserFourObjects u3= new UserFourObjects();
		u3.name="Kiran";
		u3.age=30;
		u3.city="New york";
		
		UserFourObjects u4= new UserFourObjects();
		u4.name="Shreya";
		u4.age=30;
		u4.city="London";
		
		u1=u2=u3=u4;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//A
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//R
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println(u4.name+" "+u4.age+" "+u4.city);//S
		System.out.println("-----------------------------");
		
		u1=u2;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//R
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println(u4.name+" "+u4.age+" "+u4.city);//S
		System.out.println("-----------------------------");
		
		u2=u3;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//K
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//K
		System.out.println(u4.name+" "+u4.age+" "+u4.city);//S
		System.out.println("-----------------------------");
		
		u3=u4;
		
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//K
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//S
		System.out.println(u4.name+" "+u4.age+" "+u4.city);//S
		System.out.println("-----------------------------");
		
		u4=u1;
		System.out.println(u1.name+" "+u1.age+" "+u1.city);//R
		System.out.println(u2.name+" "+u2.age+" "+u2.city);//K
		System.out.println(u3.name+" "+u3.age+" "+u3.city);//S
		System.out.println(u4.name+" "+u4.age+" "+u4.city);//R
		System.out.println("-----------------------------");
	}

}

package basicjava.assignments;

public class ExceptionTest {
	int i;
	public void m1() {
		System.out.println("m1 method");		
		m2();
	}
	
	public void m2() {
		System.out.println("m2 method");
		m3();
	}
	
	public void m3() {
		System.out.println("m3 method");
		try {
		i=9/0;
		}
		catch(ArithmeticException e) {
		e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		ExceptionTest t= new ExceptionTest();
		t.m1();
		System.out.println(t.i);			//if exception comes , it will get the default value.
	}

}

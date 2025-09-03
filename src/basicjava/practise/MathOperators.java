package basicjava.practise;

public class MathOperators {

	public static void main(String[] args) {
		System.out.println(9 / 2); // 4
		System.out.println(9.0 / 2); // 4.5
		System.out.println(9 / 2.0); // 4.5
		System.out.println(9.0 / 2.0); // 4.5
		System.out.println(0/9); // 0
		System.out.println(0/9.0); //0.0
		System.out.println('a'/2.0);   //48.5
		System.out.println('a'/2);   //48
		System.out.println(97/'a');  //1
		System.out.println(97.0/'a');  //1.0
		
		System.out.println(9.0 / 0); // Infinity
		System.out.println(9 / 0.0); // Infinity
		System.out.println(9.0 / 0.0); // Infinity
		System.out.println(9.0f / 0); // Infinity

		System.out.println(0.0 / 0); // NaN
		System.out.println(0 / 0.0); // Nan
		System.out.println(0.0 / 0.0); // NaN
		System.out.println(0.0f / 0.0f); // NaN

		System.out.println(9 * 2); // 18
		System.out.println(9 - 2); // 7

		System.out.println(9 % 2); // 1
		System.out.println(8 % 2); // 0
		System.out.println(20 % 7); // 6

		/*
		 * System.out.println((byte)20 / 0) //AE 
		 * System.out.println(20L/0);    //AE
		 * System.out.println(0/0);      //AtithmeticException 
		 * System.out.println(9/0);      //ArithmeticException
		 */
		
		char ch1='a';
		char ch2='b';
		char ch3='c';
		int ch4=ch1+ch2+ch3;
		System.out.println(ch4);
	}

}

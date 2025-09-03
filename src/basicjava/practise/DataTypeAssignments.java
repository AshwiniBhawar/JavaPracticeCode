package basicjava.practise;

public class DataTypeAssignments {

	public static void main(String[] args) {

		System.out.println("---Write a Java program to add two strings:--");

		String s1 = "Hello";

		String s2 = "Naveen K";
		System.out.println(s1 + s2);// Hello Naveen K

		System.out.println("---Write a Java program to print the sum of two numbers--");

		int a = 74;
		int b = 36;
		System.out.println(a + b);// 110

		System.out.println("---Write a Java program to print the division of two numbers--");

		int c = 50;
		int d = 3;
		System.out.println(c / d);// 16

		System.out.println("---Write a Java program to compute the specified expressions and print the output. Go to the editor--");

		double f = ((25.5 * 3.5 - 3.5 * 3.5) / (40.5 - 4.5));
		System.out.println(f);// 2.138888888888889

		System.out.println("---Try to concat \"Hello Selenium\" with a character 't'--");

		String c1 = "Hello Selenium";
		char c2 = 't';
		System.out.println(c1 + c2);// Hello Seleniumt
		System.out.println(c1 + " " + c2);// Hello Selenium t

		System.out.println("---Create three int variables having value.Add them and concatenate and generate this output String :--");

		int p1 = 100;
		int p2 = 200;
		int p3 = 3400;
		int p4 = p1 + p2 + p3;

		System.out.println("Your Total  amount is. " + p4);// "Your Total amount is. 3700"

		System.out.println("---Print the ASCII value of the character 'h'--");
		
		char ch1 = 'h';
		System.out.println((byte) ch1);

		System.out.println("---Write a program to add 3 to the ASCII value of the character 'd' and print the equivalent character.--");

		int m = 3;
		char ch = 'd';
		int output = m + ch;
		System.out.println((char)output);// g

		System.out.println("---Write a program to find the square of the number 3.9.--");

		float num1 = 3.9f;
		float sq = num1 * num1;
		System.out.println(sq);
	}

}

package basicjava.assignments;

public class IncrementDecrementInterviewQuestions2 {

	public static void main(String[] args) {

		boolean b = true;
		// b++; //Compiler time error, you can only use inc/dec operator on numeric
		// value
		System.out.println(b);

		int p = 11;
		// int q = --(p++); //not a valid expression

		int a = 1;
		a = a++ + ++a * --a - a--; // 1+3*2-2
		System.out.println(a); // 5

		// int a = 11++; //inc/dec operator can only be applied on variable not on
		// direct number

		int ch1 = 'A';// 65
		System.out.println(ch1++);// 65

		char ch2 = 'A';
		System.out.println(++ch2); // B
		System.out.println();
		System.out.println(++ch2);
		/*
		int i=19, j=29, k; 
		int m = i-- - j-- - k--; 		//Compile time error, k is not initialized
		System.out.println("i="+i);
		System.out.println("j="+j); 
		System.out.println("k="+k);
		*/

	}

}

package basicjava.practise;

public class IncrementDecrementInterviewQuestions {

	public static void main(String[] args) {

		int i = 11;
		int j = i++ + ++i;		//11+13

		System.out.println(i);	//13
		System.out.println(j);	//24

		int a = 11;
		int b = 22;

		int c = a + b + a++ + b++ + ++a + ++b;	//11+22+11+22+13+24

		System.out.println(a);	//13
		System.out.println(b);	//24
		System.out.println(c);	//103

		int i1 = 0;
		int j1 = i1++ - --i1 + ++i1 - i1--;		//0+0+1-1
		
		
		System.out.println(i1);	//0
		System.out.println(j1);	//0

		int i2 = 1, j2 = 2, k2 = 3;	
		int m = i2-- - j2-- - k2--;

		System.out.println(i2);	//0

		System.out.println(j2);	//1

		System.out.println(k2);	//2

		System.out.println(m);	//-4

		int a1 = 1, b1 = 2;
		int c1 = --b1 - ++a1 + ++b1 - --a1;

		System.out.println(a1);		//1
		System.out.println(b1);		//2
		System.out.println(c1);		//0

		int l = 0, n = 0;

		int p = --l * --n * n-- * l--;	

		System.out.println(p);	//1
		System.out.println(l);	//-2
		System.out.println(n);	//-2
		
		
		double d = 1.5, D = 2.5;
		
		System.out.println(d++ + ++D);	//1.5+3.5=5.0
		System.out.println(d);	//2.5
		System.out.println(D);	//3.5
		
		int v1 = 10;
		int v2 = -(++v1);	//-(11)
		System.out.println(v1);	//11
		System.out.println(v2);	//-11
		
		byte b2 = 127;
		int c2 = b2++;
		
		System.out.println(c2);		//127
		System.out.println(b2);		//-128
		
		System.out.println(++b2);	//-127

	}

}

package basicjava.practise;

public class LoopConceptWhile {

	public static void main(String[] args) {
		//1.while:
		//1 to 10:
		
		int i=1;
		while(i<=10) {
			System.out.println(i);
			i++;
			//++i;
			//i=i+1;
			//i=+1;
			
		}
		
		System.out.println("------------------");
		
		while(true) {
			System.out.println("Welcome to hotel Taj!!");
			break;
			//System.out.println("Hi");		//unreachable code
		}
		
		System.out.println("Hello world");
		
		System.out.println("------------------");
		
		int t=1;
		while(t<=10) {
			System.out.println(t);
			if(t==5) {
				System.out.println("Hi");
				break;
			}
			t++;
		}
		
		System.out.println("------------------");
		
		int r=1;
		while(r<=100) {
			System.out.println(r);
			if(r%5==0) {
				System.out.println("Hello!!");
			}
			r++;
		}
		
		System.out.println("-------------------");
		
		int num=1;
		while(num<=10) {
			if(num%2==0) {
				System.out.println(num+" is a even number");
			}
			else {
				System.out.println(num+" is a odd num");
			}
			num++;
		}
		
		System.out.println("-------------------");
		
		byte total=1;
		while(total<=5) {
			System.out.println(total);
			total++;
		}
		
		System.out.println("-------------------");
		
		double index=1.1;
		while(index<=5.5) {
			System.out.println(index);
			index++;
		}
		
		System.out.println("-------------------");
		
		//a-z
		//a=97
		//z=122
		char ch='a';
		while(ch<='z') {
			System.out.println(ch+" => "+ (byte)ch);
		}
		System.out.println("-------------------");	
		
	}

}

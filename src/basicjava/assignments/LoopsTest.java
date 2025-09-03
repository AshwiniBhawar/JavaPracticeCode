package basicjava.assignments;

public class LoopsTest {

	public static void main(String[] args) {
		//1. WAP to print following output:

		for(int i=0;i<5;i++) {
			System.out.println("I am Batman");
			
		}

		System.out.println("---------------------------------");	
		//2. WAP to print following output:
		
		for(int i=1;i<10;i++) {
			
			System.out.println("I am Batman "+i);
			
		}

		System.out.println("---------------------------------");
		//3. WAP to print 10 to 1 using for, while and do-while loop

		for(int i=10;i>=1;i--) {
			
			System.out.print(i+" ");
			
		}
		System.out.println();
		
		int i=10;
		do{
			System.out.print(i+" ");
			i--;
		}while(i>=1);
		
		System.out.println();
		
		int i2=10;
		while(i2>=1) {
			System.out.print(i2+" ");
			i2--;
		}
		
		System.out.println();
		System.out.println("---------------------------------");
		//4. Write a program in Java to print "Hello World" ten times using while loop
		
		int k=1;
		while(k<=10) {
			System.out.println("Hello World");
			k++;
		}
		
		System.out.println("---------------------------------");
		//5. Write a program in Java to print all the multiplication of 5 from 1 to 100 using while /for/do-while loop
		
		int i3=1;
		while(i3<=100) {
			System.out.print(i3*5+" ");
			i3++;
		}
		System.out.println();
		
		for(int j=1;j<=100;j++) {
			
			System.out.print(j*5+" ");
		}
		
		System.out.println();
		int i4=1;
		do{
			System.out.print(i4*5+" ");
			i4++;
		}while(i4<=100);
		
		System.out.println("---------------------------------");
		
		//6. Print all odd and even numbers between 1 to 100

		for(int j=1;j<=100;j++) {
			
			if(j%2==0) {
				System.out.print(j+" ");
			}
			
		}
		System.out.println();
		for(int j=1;j<=100;j++) {
			
			if(j%2!=0) {
				System.out.print(j+" ");
			}
		}
		System.out.println("---------------------------------");
		//7. What will be the output of this program:

		/*	int i1 = 1;

			while(i1<=1){
			System.out.println("Hi Java");
			}   //Hi Java--infinite times
	*/
			
		//8. Print A-Z , a-z, 0-9 with  the respective ASCII numbers the console one using while and for loop.
		char ch='A', ch1='a', ch2='0';
		while(ch<='Z') {
			System.out.print(ch+" ");
			ch++;
		}
		System.out.println();
		while(ch1<='z') {
			System.out.print(ch1+" ");
			ch1++;
		}
		System.out.println();
		while(ch2<='9') {
			System.out.print(ch2+" ");
			ch2++;
		}
		System.out.println();
		
		System.out.println("---------------------------------");
		//9. Print the following series: 
		//1.0 2.0 3.0  ...... 10.0  

		for(double m=1.0;m<10.0;m++) {
			System.out.print(m+" ");
		}
		System.out.println();
		System.out.println("---------------------------------");
		//0 9 18 27 36 …99
		
		for(int m=1;m<100;m++) {
			System.out.print(m+" ");
		}
		System.out.println();
		System.out.println("---------------------------------");
		
		//Print only vowels (aeiou) using for and while loop. Start the loop from ‘a‘ to ‘z‘.

		for(char m='a';m<='z';m++) {
			if(m=='a'|m=='e'|m=='i'|m=='o'|m=='u') {
			System.out.print(m+" ");
			}
		}
		System.out.println();
		System.out.println("---------------------------------");
		//Print 1 to 10 and break the loop once you find the multiplication of 7 with a message "bye, see you tomorrow".
		
		for(int m=1;m<=10;m++) {
			if(m%7==0) {
				System.out.println("bye, see you tomorrow");
				break;
			}
		}
	}

}

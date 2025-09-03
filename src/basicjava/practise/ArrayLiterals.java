package basicjava.practise;

import java.util.Arrays;

public class ArrayLiterals {

	public static void main(String[] args) {
		// Array Literals: static array:
		//but number of elements are already known
		
		int num[]= {10,20,30,40,50}; //length=5 li=0 hi=4
		
		//num[5]=60;
		System.out.println(num[0]);
	//	System.out.println(num[5]);//AIOB
		
		//new keyword:
		int i[]= new int[10];		//0-4
		i[0]=10;
		i[1]=20;
		i[2]=30;
		System.out.println(Arrays.toString(i));
		i[3]=40;
		i[4]=50;
		System.out.println(Arrays.toString(i));
		
		System.out.println("----------------------------");
		
		double salary[]= {12.33,22.36,256.88};
		System.out.println(salary.length);
		
		System.out.println("----------------------------");
		
		String browser[]= {"chrome", "edge","firefox","safari"};
		System.out.println(Arrays.toString(browser));
		System.out.println(browser.length);
		browser[0]="chromium";
		//browser[0]='c'; 							//type mismatch
		System.out.println(Arrays.toString(browser));
		
		for(String e: browser) {
			System.out.println(e);
		}
		System.out.println("----------------------------");
		
		Object empData[]= {"Ash", 20, 12.33, true, 'F'};	//0-4
		System.out.println(Arrays.toString(empData));
		System.out.println(empData.length);
		
		//empData[5]="Pune";	//AIOB
		empData[3]=true;
		System.out.println(Arrays.toString(empData));
		System.out.println("----------------------------");
		
		for(Object e: empData) {
			System.out.println(e);
		}
		
		for(int x=empData.length-1;x>=0;x--) {
			System.out.println(empData[x]);
		}
		
		System.out.println("----------------------------");
		
		for(int y=0;y<empData.length;y++) {
			System.out.println(empData[y]);
		}
		
		System.out.println("----------------------------");
		int number[]= {10,20,30,40,50};
		for(int x=number.length-1;x>=0;x--) {
			System.out.println(number[x]);
		}
		System.out.println("----------------------------");
		int count=number.length-1;
		for(int e:number) {
			System.out.println(number[count]);
			count--;
		}
		
	}

}

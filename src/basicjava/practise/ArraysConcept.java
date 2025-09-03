package basicjava.practise;

import java.util.Arrays;

public class ArraysConcept {

	public static void main(String[] args) {
		//Arrays- a collection/data structure: which can hold similar type of data/values
	
		//Limitations of array:
		//1. Size is fixed: static array: to overcome this problem, we have to use dynamic array: ArrayList, Collection
		//2. It can store only similar type of family data: to overcome this problem, use static Object array, ArrayList with Generics
		
		//month: 12/days: 31
		//footer links
		//menu items:category
		
		//declaration:
		//1.using new keyword: when we is not sure about the adding value
		//int array
		int i[]= new int[5];		//0-4
		//i[-1]=400; 				//AIOB
		i[0]=10;
		i[1]=20;
		i[2]=30;
		i[3]=40;
		i[4]=50;
		//i[5]=60; 					//AIOB
		
		System.out.println("length of the array ="+ i.length);
		System.out.println("Li= "+ 0);
		System.out.println("Hi= "+ (i.length-1));
		System.out.println(i[0]);
		System.out.println(i[4]);
		//System.out.println(i[5]); 		//ArrayIndexOutOfBoundException
		//System.out.println(i[-1]); 		//AIOB
		
		System.out.println("---------------------------------------------");
		
		//to print all the values of array: for loop
		//index loop:
		for(int k=0;k<i.length;k++) {
			System.out.println(i[k]);
		}
		System.out.println("---------------------------------------------");
		
		//for each loop:
		for(int k:i) {
			System.out.println(k);
		}
		
		System.out.println("---------------------------------------------");
		
		System.out.println(i);						//[I@5674cd4d
		System.out.println(Arrays.toString(i));		//[10, 20, 30, 40, 50]
		
		System.out.println("---------------------------------------------");
		
		int p[]= new int[50];
		
		p[0]=100;
		p[3]=200;
		
		System.out.println(p[0]);		//100
		System.out.println(p[1]);		//0--default value of int
		System.out.println(p[2]);		//0
		System.out.println(p[3]);		//200
		
		System.out.println("---------------------------------------------");
		
		System.out.println(Arrays.toString(p));
		
		//byte array:
		byte b[]= new byte[2];		//0-1
		System.out.println(b.length);
		System.out.println(Arrays.toString(b));
		b[0]=5;
		b[1]=10;
		System.out.println(Arrays.toString(b));
		
		System.out.println("---------------------------------------------");
		
		//double array:
		double d[]= new double[3];		//0-2
		System.out.println(Arrays.toString(d));
		d[0]=5.22;
		d[1]=10.22;
		d[2]=103.22;
		System.out.println(Arrays.toString(d));
		
		for(double e: d) {
			System.out.println(e);
		}
		
		System.out.println("---------------------------------------------");
		
		float f[]= new float[2];		//0-1
		
		f[0]=5.22f;
		f[1]=10;
		System.out.println(Arrays.toString(f));
		System.out.println(f[0]+f[1]);
		
		System.out.println("---------------------------------------------");
		
		char ch[]= new char[4]; 		//0-3	
		ch[0]='a';
		//ch[1]='B';					//blank
		ch[2]='0';
		ch[3]='$';
		
		System.out.println(Arrays.toString(ch));
		
		for(char e:ch) {
			System.out.println(e);
		}
		
		System.out.println("---------------------------------------------");
		
		String browser[]= new String[4]; 		//0-3	
		browser[0]="chrome";
		//browser[1]="firefox";					//null
		browser[2]="edge";
		browser[3]="safari";
		
		System.out.println(Arrays.toString(browser));
		System.out.println(browser.length);
		
		for(int k=0;k<browser.length;k++) {
			System.out.println(browser[k]);
		}
		
		for(String str:browser) {
			System.out.println(str);
			if(str.toLowerCase().equals("chrome")) {
				System.out.println("Launch chrome browser");
				break;
			}
		}
	
		System.out.println("---------------------------------------------");
		
		//Object is a super class of all the classes in java by default.
		//Object array:
		//name(String), age(int), salary(double), gender(char), isPermanent(boolean)
		Object empData[]= new Object[5];			//0-4
		System.out.println(Arrays.toString(empData));			//null
		empData[0]="Sweta";
		empData[1]=20;
		empData[2]=45.44;
		empData[3]='F';
		empData[4]=true;
		System.out.println(Arrays.toString(empData));
		
		for(Object o:empData) {
			System.out.println(o);
		}
		
		System.out.println("---------------------------------------------");
	}

}

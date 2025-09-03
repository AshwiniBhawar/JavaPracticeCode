package basicjava.practise;

import java.util.ArrayList;

public class ArrayListConcept {

	public static void main(String[] args) {
		//ArrayList-- default class with methods
		//dynamic array-- maintains the order-- index based arraylist
		//Generics will not applied on primitive datatype in java and it is use for data conversion
		//Array list always maintains the order in term of insertion, if you add number on random index, it will throw IOBE
		
		ArrayList ar=new ArrayList();
		System.out.println(ar.size());
		ar.add(100);		//0
		ar.add("ashwini");	//1
		System.out.println(ar.size());	//2
		
		ar.add('A');		
		ar.add(true);
		ar.add(500);		
		ar.add(12.33);
		System.out.println(ar.size());	//6
		
		//ar.remove(5);
		
		//System.out.println(ar.size()); //5
		System.out.println(ar);
		System.out.println(ar.get(0));
		//System.out.println(ar.get(6));		//IOB
		//System.out.println(ar.get(-1));		//IndexOutOFBoundException
		
		System.out.println("-----------------------------------");
		
		//print all the value from arraylist:iterate the arraylist using for loop:
		
		for(int i=0;i<ar.size();i++) {
			System.out.println(ar.get(i));
		}
		//ArrayList with Generics:<DataType>---non primitive
		
		System.out.println("-----------------------------------");
		
		ArrayList<Integer> marklist= new ArrayList<Integer>();
		marklist.add(50);
		marklist.add(80);
		marklist.add(90);
		marklist.add(60);
		System.out.println(marklist.size());
		
		for(Integer i:marklist) {
			System.out.println(i);
		}
		
		System.out.println("-----------------------------------");
		
		ArrayList<Byte> marklistb= new ArrayList<Byte>();
		ArrayList<Short> marklists= new ArrayList<Short>();
		ArrayList<Long> marklistl= new ArrayList<Long>();
		ArrayList<Character> marklistc= new ArrayList<Character>();
		
		ArrayList<Double> marklistd= new ArrayList<Double>();
		
		marklistd.add(12.33);
		marklistd.add(15.36);
		marklistd.add(70.0);
		System.out.println(marklistd.size());
		System.out.println(marklistd);
		
		System.out.println("-----------------------------------");
		
		ArrayList<String> markliststr= new ArrayList<String>();
		markliststr.add("tom");
		markliststr.add("hop");
		markliststr.add("perter");
		
		System.out.println(markliststr.size());
		System.out.println(markliststr);
		
		for(String str:markliststr) {
			System.out.println(str);
		}
		
		System.out.println("-----------------------------------");
		
		//empdata: name, age, salary, gender, isActive
		ArrayList<Object> empDataList= new ArrayList<Object>();
		empDataList.add("ashwini");
		empDataList.add(30);
		empDataList.add(12.3);
		empDataList.add('F');
		empDataList.add(true);
		System.out.println(empDataList.size());
		System.out.println(empDataList);
		for(Object e:empDataList) {
			System.out.println(e);
		}
		
	}

}

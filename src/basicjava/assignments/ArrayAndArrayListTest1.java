package basicjava.assignments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayAndArrayListTest1 {

	public static void main(String[] args) {
		
		/*1. Write a Java program to create a new array list, add some colors (string) and print out the collection*/
		/* 3. Write a Java program to retrieve an element (at a specified index) from a given array list.*/
		/* 4. Write a Java program to update specific array element by given element.*/
		/* 5. Write a Java program to remove the third element from a array list.*/
		ArrayList<String> arr=new ArrayList<String>();
		arr.add("blue");
		arr.add("white");
		arr.add("orange");
		arr.add("purple");
		arr.add("red");
		System.out.println(arr.get(0));
		System.out.println(arr.get(3));
		
		for(String ar:arr) {
			System.out.print(ar+" ");
		}
		System.out.println();
		
		arr.set(0, "pink");
		arr.set(4, "black");
		//System.out.println(arr);
		System.out.println(arr.size());
		
		for(String ar:arr) {
			System.out.print(ar+" ");
		}
		
		System.out.println();
		arr.remove(3);
		System.out.println(arr);
		System.out.println();
		
		System.out.println("-------------------------------------");
		
		/* 6. Write a Java program to search an element in a array list.*/
		if(arr.contains("red")) {
				System.out.println("red is found");
		}
		else {
			System.out.println("red is not found");
		}
		
		/* 8. Write a Java program to extract a portion of a array list.*/
		
		for(int i=2;i<arr.size();i++) {
			System.out.print(arr.get(i)+" ");
		}
		System.out.println();
		
		List<String> list = arr.subList(2, 4) ;
		System.out.println(list);
		
		/* 10. Write a Java program to empty an array list. */

		//arr.removeAll(arr);
		//System.out.println(arr);
		
		System.out.println("-------------------------------------");
		/* 2. Write a Java program to insert an element into the array list at the first and last positions.*/
		
		ArrayList<String> arr1=new ArrayList<String>();
		arr1.add(0,"Hi");
		arr1.add(arr1.size(),"Bye");
		System.out.println(arr1.size());

		for(int i=0; i<arr1.size(); i++) {
			System.out.println(arr1.get(i));
	    }
		
		System.out.println("-------------------------------------");
		/* 7. Write a Java program to reverse elements in a array list*/
		for(int i=arr1.size()-1; i>=0; i--) {
			System.out.println(arr1.get(i));
	    }
		 Collections.reverse(arr1);
		 System.out.println(arr1);
		 
		System.out.println("-------------------------------------");
		
		/* 11. Write a Java program to trim the virtual capacity of an array list the current list size.*/
		ArrayList<Integer> arrint=new ArrayList<Integer>();
		arrint.add(5);
		arrint.add(1);
		arrint.add(2);
		arrint.add(3);
		arrint.add(4);
		arrint.trimToSize();
		System.out.println(arrint);
		
		System.out.println("-------------------------------------");
		
		/*12. Write a Java program to print all the elements of a ArrayList using the position of the element */
		for(int i=0; i<arrint.size(); i++) {
			System.out.println(arrint.get(i));
	    }
	}

}

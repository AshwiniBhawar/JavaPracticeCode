package basicjava.practise;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListTest {

	public static void main(String[] args) {
		//default capacity = vc = 10
		ArrayList<Integer> marklist= new ArrayList<Integer>();	//VC=10, PC=0;
		
		ArrayList<String> markliststr= new ArrayList<String>();	//VC=10, PC=0;
		markliststr.add("tom");
		markliststr.add("hop");
		markliststr.add("perter");
		
		System.out.println(markliststr.size());		//VC=7, PC=3(.size());
		System.out.println(markliststr);
		
		for(String str:markliststr) {
			System.out.println(str);
		}

		//When the vc=0 and pc=10 and user try to add one more element on index 10 then
		//The LF=PC/2 i.e 10/2= 5 , 5 more segments will be created 
		
		//Creating arraylist with vc= 20
		ArrayList<String> markliststr1= new ArrayList<String>(20); //VC=20,PC=0 
		//0 to 19: All filled
		//vc=20, pc=20
		//add one more element
		//LF=> PC/2=> 20/2 => 10
		
		ArrayList<Integer> markliststr2= new ArrayList<Integer>(5); //VC=5,PC=0 
		//0 to 4: All filled
		//vc=5, pc=5
		//add one more element
		//LF=> PC/2=>5/2 => 2
		System.out.println("-------------------------------------------");
		
		ArrayList<String> studentlist= new ArrayList<String>(20); //VC=20,PC=0 
		studentlist.add("tom");
		studentlist.add("hop");
		studentlist.add("sam");
		studentlist.add("ham");
		studentlist.add("cramp");
		studentlist.add("dan");
		
//		System.out.println(studentlist);
//		System.out.println(studentlist.size());//6
//		studentlist.remove(2);
//		System.out.println(studentlist);
//		System.out.println(studentlist.size());//5
//		
//		studentlist.remove("ham");
//		System.out.println(studentlist);
//		System.out.println(studentlist.size());//4
//		
//		studentlist.set(0,"pop");				//it is use for replacing the value
//		System.out.println(studentlist);
//		System.out.println(studentlist.size());//4
		
		studentlist.add(0,"cop");				//it is use to add new value
		System.out.println(studentlist);
		System.out.println(studentlist.size());//7
		
		//studentlist.removeAll(studentlist);
		//System.out.println(studentlist.size());
		
		System.out.println("-------------------------------------------");
		
		ArrayList<Integer> list= new ArrayList<Integer>();
		/*list.add(1);
		list.add(2);
		list.add(3);
		list.add(4);
		
		System.out.println(list);
		list.remove(3);					//It will remove value at index 3, pref will always be given to index
		System.out.println(list);
		list.remove((Integer)1);			//Explicitly mention the Object/Generics to remove the value
		System.out.println(list);*/
		//System.out.println(list.remove(3));			//IndexOutOfBoundException
		
		for(int i=0; i<=100;i++) {
			if(i%2==0) {
				list.add(i);
			}
		}
		System.out.println(list);
		
		System.out.println("-------------------------------------------");
		
		//ArrayList<Integer> newlist= new ArrayList<Integer>(Arrays.asList(10,20,30,40,50));
		
		List<Integer> list1=Arrays.asList(10,20,30,40,50);
		System.out.println(list1);
		System.out.println(list1.get(0));
		//list.remove(2);								//can not remove element from fixed array. java.lang.UnsupportedOperationException at runtime
		System.out.println(list1);
	}

}

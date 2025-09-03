package basicjava.assignments;

import java.util.Arrays;

public class StringAssignments {
	
	public static void main(String[] args) {
		
		//1.  Write a program to check two different strings equality.
		String str1="Ash";
		String str2="Ash";
		
		if(str1.equals(str2)) {
			System.out.println(str1+ " is equal to "+str2);
		}
		else {
			System.out.println(str1+ " is not equal to "+str2);
		}
		
		System.out.println("=====================================");
		
		//2. Remove all  spaces in a String . 

 		String str3= "       Hello    Everyone         ";
 		String str4=str3.trim().replaceAll(" ", "");
 		System.out.println(str4);

		System.out.println("=====================================");
		
 		//3. Write a program that will  print out the last character and first character of a word.
 		
 		String str5= "Learning is key to success";
 		System.out.println(str5.charAt(0));
 		System.out.println(str5.charAt(str5.length()-1));

		System.out.println("=====================================");
		
 		//4. Write a program to verify a word or a character contained in the sentence.
 		
 		if(str5.contains("key")) {
 			System.out.println("key is present in :"+str5);
 		}
 		else {
 			System.out.println("key is not present in :"+str5);
 		}

		System.out.println("=====================================");
		
 		//5.Write a function/ method to reverse your own name.
 		
 		String str6= "Ashwini";
 		String reverseStr="";
 		for(int i=str6.length()-1;i>=0;i--) {
 			reverseStr = reverseStr+str6.charAt(i);
 		}
 		System.out.println("reverse of "+str6+" is : "+reverseStr);

		System.out.println("=====================================");
		
 		//6. Write a program that gives you the last half of the string.
 		String str7= "Learning is key to success";
 		System.out.println(str7.substring(0, (str7.length())/2));
 		System.out.println(str7.substring((str7.length())/2));

		System.out.println("=====================================");
		
 		//7.Write a program to get the 3rd  “ e “ of the string .
 		System.out.println(str7.indexOf('e')+1);
 		System.out.println(str7.indexOf('e', str7.indexOf('e',str7.indexOf('e')+1)+1));

		System.out.println("=====================================");
		
 		//8. Write a method which gives an index of (-1) if string is not available. . 
 		//it should return integer. if String is present, then it should return the specific index.
 		
 		if(str7.contains("keyy")) {
 			System.out.println("keyword is present at :"+str7.indexOf("keyy"));
 		}
 		else {
 			System.out.println("keyword is not present : "+ str7.indexOf("keyy"));
 		}

		System.out.println("=====================================");
 		
 		//9. Write a program that breaks a whole string into small strings, and prints out its all values . (Hint: split, loop) .
 		  
 		String[] strArray=str7.split(" ");
 		System.out.println(Arrays.toString(strArray));
 		
 		for(String str:strArray) {
 			System.out.println(str);
 		}
 		
 		System.out.println("=====================================");
 		
 		//10. Assume that a string consists of 3 words, print out the middle one.
 		
 		String str8="Old is gold";
 		
 		String[] strArr=str8.split(" ");
 		System.out.println(strArr[1]);
 		
 		System.out.println("=====================================");
 		
 		//11. get only numeric part from this String:

 		String str = "your transaction id is: 12345 and reference id is 34567";
 		
 		String[] splitStr=str.split(" ");
 		System.out.println(Arrays.toString(splitStr));
 		for(String s: splitStr) {
 			if(s.matches("\\d+")) {
 				System.out.println("found number: "+s);
 			}
 		}
 		
 		
	}

}

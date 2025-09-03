package basicjava.assignments;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayAndArrayListTest2 {

	public static void main(String[] args) {

	/*Question 1: Write a program to print the following pattern using for loop:

		                        00 01 02 03 04 05 06 07 08 09 

		                        10 11 12 13 14 15 16 17 18 19 

		                        20 21 22 23 24 25 26 27 28 29 

		                        30 31 32 33 34 35 36 37 38 39
		
	*/
		
		for(int i=0;i<4;i++) {
			
			for(int j=0;j<10;j++) {
				System.out.print(i+""+j+" ");
			}
		System.out.println();	
		}
		
	/*Question 2: Write a program to create a static Array, having following cricket data:
	               --name, age, team name, DOB, gender, Strike Rate
					--Try to create multiple Object Arrays for different players 
					  --Try to print all the values of each player on the console*/	
		System.out.println("------------------------");
		
		 String empname[] = new String[1];
		 empname[0]="Shammi";
		 int empage[] = new int[1];
		 empage[0]=30;
		 String empteam[] = new String[1];
		 empteam[0]="CSK";
		 int empdob[] = new int[1];
		 empdob[0]=1998;
		 String empgender[] = new String[1];
		 empgender[0]="male";
		 double empstrrate[] = new double[1];
		 empstrrate[0]=25.36f;
		 
		 System.out.println("Name: "+empname[0]);
		 System.out.println("Age: "+empage[0]);
		 System.out.println("Team name: "+empteam[0]);
		 System.out.println("Birth year: "+empdob[0]);
		 System.out.println("Gender: "+empgender[0]);
		 System.out.println("Strike rate: "+empstrrate[0]);
		
		 System.out.println("---------------------");

		 Object Player1[]=new Object[6];
		 
		 Player1[0]="Sham";
		 Player1[1]=30;
		 Player1[2]="CSK";
		 Player1[3]=1956;
		 Player1[4]='M';
		 Player1[5]=13.5;
		 
		 Object Player2[]=new Object[6];
		 
		 Player2[0]="Rohit";
		 Player2[1]=40;
		 Player2[2]="SRH";
		 Player2[3]=1996;
		 Player2[4]='M';
		 Player2[5]=18.5;
		
		for(Object player:Player1) {
			System.out.println(player);
		}
		
		 System.out.println("---------------------");
		
		 for(int i=0;i<Player2.length;i++) {
				System.out.println(Player2[i]);
			}
		
		 System.out.println("---------------------");

		 /*Question 3: Try to print the following pattern on the console:
 			n = 4
 			n = 3
			n = 2
			n = 1
			n = 0*/
		 
		 int n[] = new int[5];
		 n[0] = 4;
		 n[1] = 3;
		 n[2] = 2;
		 n[3] = 1;
		 n[4] = 0;
		 
		 for(int i=n.length-1;i>=0;i--) {
			 System.out.println("n = " +n[i]);
		 }
		 
		 System.out.println("---------------------");
	}

}

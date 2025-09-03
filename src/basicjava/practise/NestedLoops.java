package basicjava.practise;

public class NestedLoops {
	
	public static void main(String[] args) {
		
		//00 01 02 03 04 05 
		//10 11 12 13 14 15 
		//20 21 22 23 24 25 
		//30 31 32 33 34 35 
		//40 41 42 43 44 45 
		//50 51 52 53 54 55 
		
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				System.out.print(i+""+j+" ");
			}
			System.out.println();
		}
		System.out.println("----------------------");
		
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				System.out.print(i+""+j+" ");
				break;
			}
			System.out.println("Hi");
			//break;
		}
		
		//use cases:
		//read data from excel sheet/csv
		//iterate 2D array
		//web table 
		
		System.out.println("----------------------");
		
		for(int i=0;i<=5;i++) {
			for(int j=0;j<=5;j++) {
				for(int k=0;k<=5;k++) {
				System.out.print(i+""+j+""+k+" ");//"00"+k=000
			}
				System.out.println();
		}
			System.out.println();
		}
		
		System.out.println("----------------------");
		
		int i=1;
		while(i<=5) {
			int j=1;
			while(j<=5) {
				System.out.print(i+""+j+" ");
				j++;
			}
			System.out.println();
			i++;	
		}
	}

	}

package basicjava.practise;

public class TwoDimArray {

	public static void main(String[] args) {
		
		String data[][]= {
				{"macbook", "macbook pro", "apple", null},		//to store blank data use null
				{"imac", "iMAC", "apple", "InStock"},
				{"samsung", "samsung monitor", "samsung", "out of stock"},
				{"canon", "DSLR camera", "canon1", "InStock"}
		};
		
		System.out.println(data.length);		//4-total no of rows
		System.out.println(data[0][0]);			//macbook
		System.out.println(data[0][3]);			//InStock
		//System.out.println(data[5][0]);			//AIOB
		//data[0][4]="out of stock";
		//System.out.println(data[0][4]);
				
		for(int i=0;i<=3;i++) {
			for(int j=0;j<=3;j++) {
				System.out.print(data[i][j]+ " ");
			}
			System.out.println();
		}
	
		int num[][]= new int[3][3];
		System.out.println(num[0][0]);
	
		//non primitive: default : null
		//premitive: respective : default
	}

}

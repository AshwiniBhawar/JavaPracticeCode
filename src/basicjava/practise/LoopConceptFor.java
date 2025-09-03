package basicjava.practise;

public class LoopConceptFor {

	public static void main(String[] args) {
		
		int i=1;
		do {
			System.out.println(i);
			i=i+1;
		}while(i<=10);
		
		System.out.println("---------------------");
		
		int j=1;
		do {
			j++;
			System.out.println(j);
			
		}while(j<=10);
		
		System.out.println("---------------------");
		
		int k=1;
		do {
			System.out.println(k);
			k++;
			if(k==5) {
				System.out.println("Hello!! Bye");
				break;
			}
		 
		}while(k<=10);
		
		System.out.println("---------------------");
	}

}

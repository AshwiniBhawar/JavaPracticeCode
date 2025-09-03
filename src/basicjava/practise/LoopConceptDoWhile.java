package basicjava.practise;

public class LoopConceptDoWhile {

	public static void main(String[] args) {
		/*for(int i=0;i<=10;i++) {
			System.out.println(i);		//1 2 3 4 5 6 7 8 9 10
		}
		
		System.out.println("------------------------");
		
		for(int i=0;i<=10;) {
			System.out.println(i);		//infinite loop
		}
		
		for(;;) {
			System.out.println("helo world!");
			break;
		}
		
		System.out.println("--------------------------");
		
		for(int m=1;m<=10;m++) {
			if(m%2==0) {
				System.out.println(m);
			}
		}
		
		System.out.println("--------------------------");
		
		for(char ch='A';ch<='Z';ch++) {
			System.out.println(ch);
		}
		
		System.out.println("---------------------------");
		for(int u=10;u>=1;u--) {
			System.out.println(u);
		}*/
		
		System.out.println("----------------------------");
		int e=10;
		while(e>=1) {
			System.out.println(e);
			e--;
		}
		
		//use cases for while loop:
		//when number of iterations are not fixed
		//infinite scrolling
		//calendar
		//webtable with pagination
		//wait for element on the page
		//wait for page loading
		
		//use cases for for loop:
		//when number of iterations are fixed
		//with array, arraylist
		//month dropdown/day drop
		//menu sub menu handling
		//footer links
		
	}

}

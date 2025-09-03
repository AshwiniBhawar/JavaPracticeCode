package basicjava.practise;

public class TimeComplexity {

	public static void main(String[] args) {
		//Big Oh: O()
		
		int i=10;	//O(1)-- Constant time
		
		System.out.println(i);			//O(1)
		int x=10,y=5;
		if(x>y) {
			System.out.println("hi");
		}
		else {
			System.out.println("bye");    //O(1)
		}
		//switch-case: O(1)
		
		int n=10;
		for(int k=1;k<=n;k++) {
			System.out.println(k);			//1+1+n+n+n==>3n+2(linear equation)==>O(n)
		}
		
		int total=1;
		while(total<=10) {
			System.out.println(total);		//1+n+n++n+1+n-->2+4n-->O(n)
			if(total==5) {
				System.out.println("hello!");
			}
			total++;
		}
		
		for(int m=1;m<=100;m++) {
			System.out.println("calculating logic");
			if(m==200) {
				System.out.println("Bye!!");
				break;
			}
			m++;
			System.out.println("value is updated");			//1+n+n+n+n+n+n==>6n+1==>O(n)
		}		
		
		
		for(int u=1;u<=10;u++) {
			System.out.println(u);
		}
		
		for(int v=1;v<=10;v++) {
			System.out.println(v);
		}
		//1+3n+1+3n==> 2+6n ==>6n ==>0(n)
		
		for(int row=1;row<=10;row++) {
			for(int col=1;col<=10;col++) {
				System.out.print(row+" "+col+" ");  //(1+n+n+n)(1+n+n+n)==>(1+3n)(1+3n)==>1+6n+9n^2(quadratic equation)==>3n(3n+2)==>9n^2==>0(n^2)
			}
			System.out.println();
		}
		
		int x1=1;
		int y1=2;
		while(x1<=10) {
			while(y1<=10) {
				System.out.print(x1+""+y1+" ");
				y1++;
			}
			System.out.println();
			x1++;
		}
		//1+1(n+n+n)(n+n+n)==>2+(3n)(3n)==>2+9n^2==>n^2
		
		for(int row=1;row<=10;row++) {
			for(int col=1;col<=10;col++) {
				for(int num=1;num<=10;num++) {
				System.out.print(row+" "+col+" "+num+" ");  
			}
			}
			System.out.println();
		}
		
		//(1+n+n+n)(1+n+n)(1+n+n+n)-->(1+3n)(1+2n)(1+3n)--> n^3+n^2+n+1(cubic equation)
		//n^3+n^2+n==> n(n^2+n+1)==>n(n^2+n)==> n^3+n^2==> n^2(n+1)==> n^3==> O(n3)
		
		//linear search: for(): O(n)
		//binary search algo:
		//k=n/2
		//log k=log(n/2)
		//log k= log n-log 2
		//log k= log n-log 2(base 2)
		//log k= log n-1 => log n ==> O(log n)
		//log n(base k): binary search: k=2
		
		//binary tree, merge sort
		
		String evenNumberList="";
		for(int c=1;c<=100;c++) {
			if(c%2==0) {
				evenNumberList=(evenNumberList +c+",");
			}	
		}
		
		System.out.println(evenNumberList);
	}
	
	

}

package basicjava.assignments;

public class MaxNumberOutOfFour {

	public static void main(String[] args) {
		
		//four varibles: with four different values
		//find out the max value
		
		int e=900;
		int f=1000;
		int g=1800;
		int h=200;
		
		if(e>f && e>g && e>h) {
			System.out.println(e+" is greater than "+f+","+g+","+h);
		}
		else if(f>g && f>h) {
			System.out.println(f+" is greater than "+e+","+g+","+h);
		}
		else if (g>h) {
			System.out.println(g+" is greater than "+e+","+f+","+h);
		}
		else {
			System.out.println(h+" is greater than "+e+","+f+","+g);
		}

	}

}

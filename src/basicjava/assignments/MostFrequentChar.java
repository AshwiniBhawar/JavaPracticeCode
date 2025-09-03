package basicjava.assignments;

public class MostFrequentChar {

	public static void main(String[] args) {
		String str="adnnasaansdajna";
		int[] freq=new int[256];
		for(int i=0;i<=freq.length;i++) {
			int max=0;
			char ch;
			for(char c:str.toCharArray()) {
				freq[i]=c;
				
				if(freq.length>max) {
					max=freq[i];
				}
			}
			
		}
		
		
		
		
	}
}

package basicjava.practise;

public class CharConcept {

	public static void main(String[] args) {

		//ASCII: characters: value: universal 
		//unicode :16000  : ASCII table:0-127==> 33 non printable and 95 printable
		
		//a-z: 97-122
		//A-Z: 65-90
		//0-9: 48-57
		
		char ch = 'a';
		char bh = 'b';
		
		System.out.println(ch+bh);//97+98=195
		
		System.out.println(ch);//a
		
		System.out.println(ch-bh);////-1
		
		System.out.println(ch/2);//48

		System.out.println('a'+'A');//162
		
		System.out.println('$'+'a');//36+97=133
		
		System.out.println(' '+1);//33
		
		System.out.println("hello"+"world"+ch+bh);//helloworldab
		System.out.println("hello"+"world"+(ch+bh));//helloworld195

		char th = ' ';
		System.out.println(th+0);//32
		
		char yh = 'a';//
		System.out.println((byte)yh);//97
//		System.out.println((short)yh);
//		System.out.println((int)yh);
//		System.out.println((long)yh);
		

		char rh = 'a';
		char ph = 'b';
		int er = 100;
		System.out.println(rh+ph+er);//295==addition as all are from numeric type
		
		System.out.println((char)97);//a
		System.out.println((char)45);//-
		System.out.println((char)16000);//㺀
		System.out.println((char)16009991);//㺀==>Chinese, Japanese, and Korean characters
		
		System.out.println((char)32);//space
		
		System.out.println((char)97 + (char)98);//195
		System.out.println((char)97 +' '+ (char)98);//97+32+98= 227
		System.out.println((char)97 +" "+ (char)98);//a b
		
		System.out.println('a'+" "+'b');//a b
		
		System.out.println((char)0);// null(nothing)
		
		
		int k = 'a';
		System.out.println(k);//97
		System.out.println((char)k);//a
		
		float f1 = 'a';//
		System.out.println(f1);//97.0
		
		
		String name = "tom";
		
		System.out.println("naveen");
		
		System.out.println("my name is " + name);
		
		System.out.println('a' + "" +'b');//ab
		
		System.out.println('a'+" "+'b' + ('a'+'b'));//a b195
		
		
		char m = 'a';
		System.out.println(m+0);//97
		System.out.println((byte)m);//97
		
		//""+anything ---> concat
		//num+num --> addtion
		//char + char --> addition
		//char +"" --> concat
		//""+"" --> concat
		
	}

}

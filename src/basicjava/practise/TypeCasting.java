package basicjava.practise;

public class TypeCasting {

	//Widening(implicit casting)-- 		byte->short->char->int->long->float->double
	//Narrowing(explicit casting)--		byte<-short<-char<-int<-long<-float<-double
	
	public static void main(String[] args) {
		//-128 to 127
		byte b1=10;
		byte b2=20;
		
		int b3= b1+b2;		//Arithmetic operation of 2 byte/short will be stored in int
		System.out.println(b3);//30
		
		float f1=100.0f;
		double d1=200.0;
		
		double d2=f1+d1;
		System.out.println(d2);	//addition of float and double will always be stored in double
				
		float f3=100.0f;
		float f9=200.0f;
		
		float f5=f1+f9;
		System.out.println(d2);	//addition of float and float can be stored in float / double
		
		System.out.println("---------------------------------------------------------");
		//-32768 to 32767
		short s1= 100;
		short s2=200;
		int s3= s1+s2;
		System.out.println(s3);//300
		
		byte t=10;
		short s=t;		//widening--implicit casting
		
		int i=t;
		
		int p=250;
		byte b4= (byte)p;		//narrowing--- explicit casting 250-256=-6(Subtract 256 until the value is within byte range)
		//-127-128= 256(including 0)

		System.out.println(b4);//-6
		
		short k=1000;
		byte b5=(byte)k;
		System.out.println(b5);//-24
		
		short h=25;
		int i1=h;
		System.out.println(i1);//25
		
		int a =128;
		byte b6=(byte) a;	//-128
		System.out.println(b6);
		
		int total=-200;
		byte bill =(byte)total;		//if value is -ve then +256 and if it is +ve the -256
		System.out.println(bill);//56
		
		System.out.println("---------------------------------------------------------");
		
		//-128 to 127
		byte price =100;
		short s4=price;
		int i4=price;
		long l4=price;
		float f4=price;
		double d4=price;
		
		System.out.println(price);//100
		System.out.println(s4);//100
		System.out.println(i4);//100
		System.out.println(l4);//100
		System.out.println(f4);//100.0
		System.out.println(d4);//100.0
		
		System.out.println("-----------------------------------------");
		
		double bmd=200.33;
		float bmf=(float)bmd;
		System.out.println(bmf);//200.33
		
		long bml=(long)bmd;
		System.out.println(bml);//200
		
		int bmi=(int)bmd;
		System.out.println(bmi);//200
		
		short bms=(short)bmd;
		System.out.println(bms);//200

		byte bmb=(byte)bmd;
		System.out.println(bmb);//-56
		
		System.out.println("-----------------------------------------");
		
		long num=1200;
		int li=(int)num;
		System.out.println(li);//1200
		
		short ls=(short)num;
		System.out.println(ls);//1200
		
		byte lb=(byte)num;
		System.out.println(lb);//-80
		
		float lf=num;
		System.out.println(lf);//1200.0
		
		double ld=num;
		System.out.println(ld);//1200.0
		
		System.out.println("-----------------------------------------");
		
		char ch ='a';
		System.out.println(ch);//a
		
		byte bi=(byte)ch;
		System.out.println(bi);//97
		
		short si=(short)ch;
		System.out.println(si);//97
		
		int ii=ch;
		System.out.println(ii);//97
		
		long li1=ch;
		System.out.println(li1);//97
		
		float fi=ch;
		System.out.println(fi);//97.0
		
		double di=ch;
		System.out.println(di);//97.0
		
		System.out.println("-----------------------------------------");
		
		char cd='A';
		byte bd=(byte)ch;
		System.out.println(bd);//65
		
		long test=98;
		char ce=(char)test;
		System.out.println(ce);//b
		
		float pr=99.3f;
		char cm=(char)pr;
		System.out.println(cm);//c
		
		System.out.println("-----------------------------------------");
		
		byte number1=065;  //octal number starts with 0, Rule--subsequent digits should be within 0-7 range
		System.out.println(number1);// (0*8^2)+(6*8^1)+(5*8^1)=0+48+5=53
		//byte number1=078;	//one of the digit is greater than 7
		
		long nm=06755236l;//octal number base 8
		//06755236 = (0 × 8⁷) + (6 × 8⁶) + (7 × 8⁵) + (5 × 8⁴) + (5 × 8³) + (2 × 8²) + (3 × 8¹) + (6 × 8⁰) = 1825438
		System.out.println(nm);//within long range
		
		long nu=-065l;
		System.out.println(nu);//-(065 = (0 × 8²) + (6 × 8¹) + (5 × 8⁰) = 53)=-53
		
		System.out.println(10);//by default int datatype
		System.out.println((byte)10);//store in byte explicitly to save space
		
		long l=9223372036854775807L;
		System.out.println(l);
		
		float f=l;
		System.out.println(f); //float can handle only approximately 6-7 significant decimal digits before it starts to lose precision, 
							   //and a number as large as 9223372036854775807 exceeds that capacity.
		
		double d=l;
		System.out.println(d);//double can handle only approximately 15-16 significant decimal digits before it starts to lose precision
							  //count starts from first digit
		System.out.println(Byte.MIN_VALUE);
		System.out.println(Byte.MAX_VALUE);
		
		
	}
	

}

package com.languagefundamentals;

public class TypeCasting {

	public static void main(String[] args) {
		//widening :Widening type casting is the automatic conversion of 
		//a smaller primitive data type into a larger primitive data type. It is performed by the 
		//JVM because there is no data loss. It is also called implicit casting.
		byte b=120;
		short s=b;
		int i=s;
		long l=i;
		float f=l;
		double d=f;
		System.out.println("========== WIDENING TYPE CASTING ==========");
	    System.out.println("Original byte value         : " + b);
	    System.out.println("After converting to short   : " + s);
	    System.out.println("After converting to int     : " + i);
	    System.out.println("After converting to long    : " + l);
	    System.out.println("After converting to float   : " + f);
	    System.out.println("After converting to double  : " + d);
	    //task2(character to ascii)-----------------
	    char a='A';
	    int asciiChar=a;
	    System.out.println("Converted to ascii "+asciiChar);
	    char ch1 = 'A';
	    char ch2 = 'a';
	    char ch3 = '1';
	    char ch4 = '@';
	    System.out.println(ch1 + " -> " + (int)ch1);
	    System.out.println(ch2 + " -> " + (int) ch2);
	    System.out.println(ch3 + " -> " + (int) ch3);
	    System.out.println(ch4 + " -> " + (int) ch4);
	    //task 3-------------Decimal Loss
	    //Interview Answer
//Why is (int) required when converting double to int?
//Because converting a double to an int may cause loss of decimal
//precision. Java does not perform narrowing conversions automatically. The programmer must 
//explicitly cast the value using (int) to acknowledge the possible data loss.
	    double d1=99.99;
	    int i2=(int) d1;
	    System.out.println(i2);
	    //task4
	    //What is happening in (byte)128?
	    //(byte)128 is an example of narrowing type casting. 
	    //Since a byte can store values only from -128 to 127, 
	    //the value 128 exceeds the byte range. Java wraps the value using 
	    //2's complement representation, resulting in -128. 
	    //This is called overflow during narrowing conversion.
	    byte b1=127;
	    byte b2=(byte) 128;
	    System.out.println("Narrowing typecasting "+b2);
	    
	}
}

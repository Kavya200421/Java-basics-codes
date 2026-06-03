package com.languagefundamentals;

public class BoxingAndUnboxing {

	public static void main(String[] args) {
		//Task 1
		int studentId=101;
		byte age=22;
		double salary=24000;
		Integer i1=Integer.valueOf(studentId);
		Byte b1=Byte.valueOf(age);
		Double d1=Double.valueOf(salary);
		System.out.println("StudentId "+i1);
		System.out.println("age is "+b1);
		System.out.println("salary is "+d1);
		//Task 2: Auto Boxing
		System.out.println("Auto Boxing------------------");
		int marks=100;
		double fees=25000;
		char grade='A';
		Integer i2=studentId;
		Byte b2=age;
		Double d2=fees;
		System.out.println("StudentId "+i2);
		System.out.println("age is "+b2);
		System.out.println("salary is "+d2);
		//task3
		//Un Boxing
		Integer i4=Integer.valueOf(100);
		int i5=i4.intValue();
		//Auto unboxing ------------------------------
		Integer rollNo=102;
		int i3=rollNo;
		System.out.println("rollNo "+i3);
		Double percentage=75.5;
		double d3=percentage;
		System.out.println("percentage is "+d3);
		Integer num = null;
		int num1=num.intValue();
		
	}
}

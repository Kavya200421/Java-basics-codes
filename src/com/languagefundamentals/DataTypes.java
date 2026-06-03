package com.languagefundamentals;

public class DataTypes {
	  byte age;
	  short year;
	  int salary;
	  float pi;
	  double price;
	public static void main(String args[]) {
			DataTypes dp=new DataTypes();
			System.out.println("Default Values---------------------");
			System.out.println("byte default value "+ dp.age);
			System.out.println("short default value "+ dp.year);
			System.out.println("int default value "+ dp.salary);
			System.out.println("float default value "+ dp.pi);
			System.out.println("price default value "+ dp.price);
			dp.age=22;
			dp.year=2004;
			dp.salary=30000;
			dp.pi=3.14f;
			dp.price=40000;
			System.out.println("after initialization-------------------------");
			System.out.println("After initialization ");
			System.out.println("byte default value "+ dp.age);
			System.out.println("short default value "+ dp.year);
			System.out.println("int default value "+ dp.salary);
			System.out.println("float default value "+ dp.pi);
			System.out.println("price default value "+ dp.price);
			
	}
}

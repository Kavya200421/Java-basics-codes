package com.languagefundamentals;

public class objectReturnType {
	static String institute="V cube software solutions";
	int rollNo;
	String name;
	public static void main(String args[]) {
		objectReturnType ka=new objectReturnType();
		ka=myDetails();
		System.out.println("My Roll No is "+ka.rollNo);
		System.out.println("My name is "+ka.name);
		System.out.println("Iam learning java full stack at "+institute);
	}
	static objectReturnType myDetails() {
		objectReturnType k=new objectReturnType();
		k.rollNo=107;
		k.name="Kavya";
		return k;
	}
}

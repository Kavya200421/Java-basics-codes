package com.practice.basics;

public class testDemo1 {
	static{
		System.out.println("Static block1 started");
	}
	static{
		System.out.println("Static block2 started");
	}
	static{
		System.out.println("Static block3 started");
	}
	public static void main(String[] args) throws ClassNotFoundException{
		// TODO Auto-generated method stub
		Class.forName("javaIntroduction.Employee");
	}

}

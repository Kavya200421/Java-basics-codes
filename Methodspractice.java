package com.practice.basics;

public class Methodspractice {
	static {
		stMethod();
	}
	void inMethod1() {
		System.out.println("instance Method1 is called");
		inMethod2();
	}
	void inMethod2() {
		System.out.println("instance Method2 is called");
	}
	static void stMethod() {
		System.out.println("static Method is called");
		Methodspractice mp=new Methodspractice();
		mp.inMethod1();
	}
	public static void main(String[] args) {
		
	}
}

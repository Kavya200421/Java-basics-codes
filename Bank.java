package com.practice.basics;
public class Bank {
	static int serialNo = 99;
	int acNo;
	String name;
	int balance;
	String mobile;
	{
		serialNo++;
		acNo = serialNo;
	}
	public static void main(String[] args) {
		Bank u1 = new Bank();
		u1.balance = 10000;
		u1.name = "indhu";
		u1.mobile = "9012345689";
		u1.display();
		System.out.println("----------------------------");
		Bank u2 = new Bank();
		u2.balance = 20000;
		u2.name = "bindhu";
		u2.mobile = "123456789";
		u2.display();
	}
	public void display() {
		System.out.println("Name " + name);
		System.out.println("acNo " + acNo);
		System.out.println("balance " + balance);
		System.out.println("mobile " + mobile);
	}
}

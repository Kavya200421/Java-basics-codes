package com.languagefundamentals;
import java.util.*;
public class Calculator {
	void add() {
		int a=10;
		int b=20;
		System.out.println("Sum of "+a+" and "+b+" is "+(a+b));
	}
	void add(int a,int b) {
		System.out.println("Sum of "+a+" and "+b+" is "+(a+b));
	}
	void add(int x,int y,int z) {
		System.out.println("Sum of "+x+" and "+y+" and "+z+" is "+(x+y+z));
	}
	void subtract() {
		int a=10;
		int b=20;
		System.out.println("difference of "+a+" and "+b+" is "+(a+b));
	}
	void subtract(int a,int b) {
		System.out.println("differece of "+a+" and "+b+" is "+(a+b));
	}
	void subtract(int x,int y,int z) {
		System.out.println("difference of "+x+" and "+y+" and "+z+" is "+(x+y+z));
	}
	void multiply() {
		int a=10;
		int b=20;
		System.out.println("Multiplication of "+a+" and "+b+" is "+(a+b));
	}
	void multiply(int a,int b) {
		System.out.println("multiplication of "+a+" and "+b+" is "+(a+b));
	}
	void multiply(int x,int y,int z) {
		System.out.println("multiplication of "+x+" and "+y+" and "+z+" is "+(x+y+z));
	}
	void division() {
		int a=10;
		int b=20;
		System.out.println("division of "+a+" and "+b+" is "+(a+b));
	}
	void division(int a,int b) {
		System.out.println("division "+a+" and "+b+" is "+(a+b));
	}
	public static void main(String args[]) {
		Calculator c=new Calculator();
		c.add();
		c.subtract();
		c.multiply();
		Scanner scr=new Scanner(System.in);
		System.out.println("Enter a value ");
		int a=scr.nextInt();
		System.out.println("Enter b value ");
		int b=scr.nextInt();
		c.add(a,b);
		c.subtract(a, b);
		c.multiply(a, b);
		System.out.println("Enter x value ");
		int x=scr.nextInt();
		System.out.println("Enter y value ");
		int y=scr.nextInt();
		System.out.println("Enter z value ");
		int z=scr.nextInt();
		c.add(x,y,z);
		c.subtract(x, y, z);
		c.multiply(x, y, z);
	}
}

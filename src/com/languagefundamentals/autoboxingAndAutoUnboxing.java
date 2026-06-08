package com.languagefundamentals;
public class autoboxingAndAutoUnboxing {
		public static void main(String args[]) {
			//Auto boxing
			int a=100;
			Integer b=a;
			System.out.println(b);
			//Auto unboxing
			Integer c=200;
			int d=c;
			System.out.println(d);
			//Integer caching
			Integer i1=120;
			Integer i2=120;
			System.out.println(i1==i2);
			Integer i3=200;
			Integer i4=200;
			System.out.println(i3==i4);
		}
}

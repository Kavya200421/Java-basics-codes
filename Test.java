package com.practice.basics;

public class Test {
 static int cnt=0;
	{ 
		cnt++;
	}
		public static void main(String args[]) {
			Test t=new Test();
			Test t1=new Test();
			System.out.println(cnt);
		}
}

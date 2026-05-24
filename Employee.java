package com.practice.basics;

public class Employee {
		int id;
		String name;
		String Designation;
		double salary;
		static String organization="Global Tech Soft";
		static int employeeCnt=100;
		public static void main(String args[]) {
			System.out.println("Total no of employees "+employeeCnt);
			Employee emp=new Employee();
			System.out.println("Employee Name "+emp.name);
			
		}
}

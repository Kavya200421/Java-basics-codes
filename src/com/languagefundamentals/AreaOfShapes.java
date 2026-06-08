package com.languagefundamentals;
import java.util.*;
public class AreaOfShapes {
	static Scanner scr=new Scanner(System.in);
	public static void main(String args[]) {
		AreaOfShapes s=new AreaOfShapes();
		System.out.println("Area of tringle is "+s.areaOfTriangle());
		System.out.println("*******************************************************");
		System.out.println("Area of circle is "+s.areaOfCircle());
		System.out.println("*******************************************************");
		System.out.println("Area of Rectangle is "+s.areaOfRectangle());
		System.out.println("*******************************************************");
		System.out.println("Area of Square is "+s.areaOfSquare());
	}
	double areaOfTriangle() {
		System.out.println("Entger base value ");
		float base=scr.nextFloat();
		System.out.println("Entger height value ");
		float height=scr.nextFloat();
		double area=0.5*base*height;
		return area;
	}
	double areaOfCircle() {
		System.out.println("Entger radius value ");
		float radius=scr.nextFloat();
		double area=Math.PI*radius*radius;
		return area;
	}
	double areaOfRectangle() {
		System.out.println("Entger breadth value ");
		float breadth=scr.nextFloat();
		System.out.println("Entger length value ");
		float length=scr.nextFloat();
		double area=length*breadth;
		return area;
	}
	double areaOfSquare() {
		System.out.println("Enter side value");
		float side=scr.nextFloat();
		double area=side*side;
		return area;
	}
}

package com.practice.basics;

public class Product {.
	static String storeName="Amazon";
	int productId;
	String productName;
	int productPrize;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Product c1=new Product();
		c1.productId=1002;
		c1.productName="Laptop";
		c1.productPrize=75000;
		c1.display();
		System.out.println("------------------------");
		Product c2=new Product();
		c1.productId=1004;
		c1.productName="Mobile";
		c1.productPrize=30000;
		c1.display();
	}
	public void display() {
		System.out.println("StoreName "+storeName);
		System.out.println("product Id "+productId);
		System.out.println("Product Name "+productName);
		System.out.println("Product Prize "+productPrize);
	}
}

package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class Flipkart {
	static void showProduct(Product p) {
		if(p!=null) {
			System.out.println("Product id: "+p.pid);
			System.out.println("Price: "+p.price);
		}
	}
	static Product createProduct() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Product id");
		int pid=scan.nextInt();
		System.out.println("Enter the price");
		double price=scan.nextDouble();
		Product p=new Product(pid, price);
		return p;
	}
}

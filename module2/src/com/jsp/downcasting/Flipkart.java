package com.jsp.downcasting;

public class Flipkart {
	static void dieliverProduct(Product p) {
		if(p!=null) {
			if(p instanceof Mobile)
				System.out.println("Diliver by 2-weeler");
			else if(p instanceof Telivision)
				System.out.println("Dilivery by Mini-Truck");
			else if(p instanceof Laptop)
				System.out.println("Diliver with Suprise");
		}
	}
}

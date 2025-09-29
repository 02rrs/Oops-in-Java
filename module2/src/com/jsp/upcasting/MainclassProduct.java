package com.jsp.upcasting;

public class MainclassProduct {
	public static void main(String[] args) {
		Mobile m=new Mobile();
		Flipkart.addToKart(m);
		System.out.println("----------------------------------");
		Laptop l=new Laptop();
		Flipkart.addToKart(l);
		System.out.println("----------------------------------");
		Telivesion t=new Telivesion();
		Flipkart.addToKart(t);
	}
}

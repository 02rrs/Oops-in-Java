package com.jsp.downcasting;

public class Mainclass5 {
	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Flipkart.dieliverProduct(m1);
		System.out.println("---------------------");
		Telivision t1=new Telivision();
		Flipkart.dieliverProduct(t1);
		System.out.println("-------------------------");
		Laptop l1=new Laptop();
		Flipkart.dieliverProduct(l1);
	}
}
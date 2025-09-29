package com.jspiders.intro;

import java.util.Scanner;

public class Hotel {
	static void dispBiriyaniDetails(Biriyani b) {
		if(b!=null) {
			System.out.println("Price for Hyderabadi biryani "+b.price);
			System.out.println("Quantity: "+b.qty);
		}
	}
	static Biriyani prepareBiriyani() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Price of Biriyani");
		double price=scan.nextDouble();
		System.out.println("Enetr the Quantity");
		int qty=scan.nextInt();
		Biriyani b=new Biriyani(qty,price);
		return b;
	}
}

package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class BiriyaniHelper {
	static void displayBiriyaniProperties(Biriyani b) { //took object as args.
		if(b!=null) {
			System.out.println("Quantity : "+b.qty);
		System.out.println("Price : "+b.price);
		}
	}
	static Biriyani createBiriyani() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Quntity");
		int qty=scan.nextInt();
		System.out.println("Enter the price");
		double price=scan.nextDouble();
		Biriyani b=new Biriyani(qty,price);
		return b;  //return object
	}
}

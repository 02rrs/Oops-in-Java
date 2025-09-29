package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class BikeShowroom {
	static void dispBike(Bike b) {
		if(b!=null) {
			System.out.println("Model: "+b.name);
			System.out.println("Milage: "+b.milage);
			System.out.println("CC: "+b.cc);
			System.out.println("Colour: "+b.colour);
		}
	}
	static Bike createBike() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Model Name");
		String name=scan.next();
		System.out.println("Enter milage");
		double milage=scan.nextDouble();
		System.out.println("Enter cc");
		int cc=scan.nextInt();
		System.out.println("Enter the colour");
		String colour=scan.next();
		Bike b=new Bike(name,milage,cc,colour);
		return b;
	}
}

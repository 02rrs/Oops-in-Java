package com.jsp.passingandresturingobjs;

public class BikeMainclass {
	public static void main(String[] args) {
		Bike b1=BikeShowroom.createBike();
		BikeShowroom.dispBike(b1);
		System.out.println("-------------------------");
		Bike b2=BikeShowroom.createBike();
		BikeShowroom.dispBike(b2);
	}
}

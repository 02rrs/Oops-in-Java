package com.jsp.pureabstraction;

public class Mainclass5 {
	public static void main(String[] args) {
		Bike b=new Bike();
		VehicleSimulator.simulator(b);
		System.out.println("--------------------------- ");
		Car c=new Car();
		VehicleSimulator.simulator(c);
	}
}

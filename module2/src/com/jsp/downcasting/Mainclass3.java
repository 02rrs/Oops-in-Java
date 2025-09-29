package com.jsp.downcasting;

public class Mainclass3 {
	public static void main(String[] args) {
		Vegetrian veg=new Vegetrian();
		Hotel.serve(veg);
		System.out.println("-------------------------");
		NonVegetrian nv=new NonVegetrian();
		Hotel.serve(nv);
	}
}

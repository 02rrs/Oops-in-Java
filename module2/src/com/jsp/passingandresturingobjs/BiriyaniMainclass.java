package com.jsp.passingandresturingobjs;

public class BiriyaniMainclass {
	public static void main(String[] args) {
		Biriyani b1=BiriyaniHelper.createBiriyani();
		BiriyaniHelper.displayBiriyaniProperties(b1);
		System.out.println("-------------------------------");
		Biriyani b2=BiriyaniHelper.createBiriyani();
		BiriyaniHelper.displayBiriyaniProperties(b2);
		System.out.println("-------------------------------");
		Biriyani b3=BiriyaniHelper.createBiriyani();
		BiriyaniHelper.displayBiriyaniProperties(b3);
		System.out.println("-------------------------------");
	}
}

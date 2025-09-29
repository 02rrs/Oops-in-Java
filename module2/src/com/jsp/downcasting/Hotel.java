package com.jsp.downcasting;

public class Hotel {
	static void serve(Person p) {
		if(p!=null) {
			if(p instanceof Vegetrian)
				System.out.println("Eat veg");
			else if(p instanceof NonVegetrian)
				System.out.println("Eat meat");
		}
	}
}

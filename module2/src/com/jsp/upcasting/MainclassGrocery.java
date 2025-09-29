package com.jsp.upcasting;

public class MainclassGrocery {
	public static void main(String[] args) {
		Spices s=new Spices();
		BigBasket.addToBasket(s);
		System.out.println("----------------------------------");
		WholeSpices w=new WholeSpices();
		BigBasket.addToBasket(w);
		System.out.println("----------------------------------");
		Veges v=new Veges();
		BigBasket.addToBasket(v);
	}
}

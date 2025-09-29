package com.jsp.polymorphism;

public class Card {
	void swipe() {
		System.out.println("Plese Wait.....");
	}
}
class DebitCard extends Card {
	@Override
	void swipe() {
		System.out.println("Balance Reduce");
	}
}
class CreditCard extends Card {
	@Override
	void swipe() {
		System.out.println("Due Incerese");
	}
}
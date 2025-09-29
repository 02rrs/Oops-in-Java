package com.jsp.polymorphism;

public class Shop {
	static void payment(Card c) {
		if(c!=null) {
			c.swipe();
		}
	}
}

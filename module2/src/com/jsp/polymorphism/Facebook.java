package com.jsp.polymorphism;

public class Facebook {
	void display() {
		System.out.println("Plese wait...");
	}
}
class FacebookWebsite extends Facebook{
	@Override
	void display() {
		System.out.println("Display in Browser");
	}
}
class FacebookMobile extends Facebook{
	@Override
	void display() {
		System.out.println("Display in Application");
	}
}
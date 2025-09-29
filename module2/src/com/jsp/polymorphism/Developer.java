package com.jsp.polymorphism;

public class Developer {
	void develop() {
		System.out.println("Take rest");
	}
}
class FrountEndDeveloper extends Developer{
	@Override
	void develop() {
		System.out.println("UI/UX Development");
	}
}
class BackEndDeveloper extends Developer{
	@Override
	void develop() {
		System.out.println("Logic, Database Development");
	}
}
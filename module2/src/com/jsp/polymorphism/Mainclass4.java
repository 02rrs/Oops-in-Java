package com.jsp.polymorphism;
class Parent{
	void marriage()
	{
		System.out.println("Normal Marriage");
	}
}
class Son extends Parent{
	void marriage()
	{
		System.out.println("Register Marriage");
	}
}
class Daughter extends Parent{
	void marriage()
	{
		System.out.println("Destination Marriage");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Parent ref;
		ref=new Son();
		ref.marriage();
		ref=new Daughter();
		ref.marriage();
	}
}

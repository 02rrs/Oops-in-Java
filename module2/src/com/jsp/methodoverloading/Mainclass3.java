package com.jsp.methodoverloading;
class Example{
	void eat(int a,String s) {
		System.out.println("Chicken Biriyani");
	}
	void eat(String s,int a) {
		System.out.println("Mutton Biriyani");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Example ex=new Example();
		ex.eat(10,"Pqrs");
		ex.eat("Abcd", 10);
	}
}
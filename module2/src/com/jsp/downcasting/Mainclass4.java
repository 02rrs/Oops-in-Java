package com.jsp.downcasting;

public class Mainclass4 {
	public static void main(String[] args) {
		Developer dev=new Developer();
		Manager.review(dev);
		System.out.println("--------------------");
		Tester qa=new Tester();
		Manager.review(qa);
	}
}

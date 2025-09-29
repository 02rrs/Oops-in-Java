package com.jsp.constructorchanning;
class Hotel{
	Hotel(){
		System.out.println("MacD");
	}
	Hotel(int a){
		this();
		System.out.println("KFC");
	}
	Hotel(double d){
		this(40);
		System.out.println("Dominos");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Hotel h=new Hotel(3.6);
	}
}

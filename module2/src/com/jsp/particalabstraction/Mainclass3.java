package com.jsp.particalabstraction;
abstract class Delta{
	void play() {
		System.out.println("Executing play()...");
	}
	void start() {
		System.out.println("Executing start()...");
	}
}
class Example extends Delta{
	 
}
public class Mainclass3 {
	public static void main(String[] args) {
		Delta ref=new Example();//Upcasting
		ref.play();
		ref.start();
	}
}

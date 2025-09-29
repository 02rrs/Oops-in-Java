package com.jsp.polymorphism;
class Launcher{
	void launch(int a) {
		System.out.println("Chrome");
	}
	void launch(double d) {
		System.out.println("UC Browser");
	}
	void launch(String s) {
		System.out.println("Brave");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Launcher obj=new Launcher();
		obj.launch(10);
		obj.launch(2.22);
		obj.launch("Fun");
	}
}

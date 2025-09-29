package com.jsp.inheritance;
class Alpha{
	void play() {
		System.out.println("Executing play()");
	}
}
class Beta extends Alpha{
	void disp() {
		System.out.println("Executing disp()");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Beta obj1=new Beta();
		obj1.disp();
		obj1.play();
		Alpha obj2=new Alpha();
		obj2.play(); 
	}
}

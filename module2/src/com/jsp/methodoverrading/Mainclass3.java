package com.jsp.methodoverrading;
class Father{
	void moterCycle() {
		System.out.println("Normal");
	}
}
class Son extends Father{
	@Override 
	void moterCycle() {
		System.out.println("Abnormal");
	}
} 
public class Mainclass3 {
	public static void main(String[] args) {
		Father ref=new Son(); //Upcating
		ref.moterCycle();
	}
}

package com.jsp.extra;
//Static concreate Method
interface Changeable{
	static void change() {
		System.out.println("Executing change()...");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Changeable.change(); 
	}
}
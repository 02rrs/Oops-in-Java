package com.jsp.downcasting;
class Alpha{
	void play() {
		System.out.println("Executing play().............");
	}
}
class Beta extends Alpha{
	void send() {
		System.out.println("Executing send()...................");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Alpha ref=new Beta();
		ref.play();
		Beta obj=(Beta)ref;
		obj.play();
		obj.send();
	}
}

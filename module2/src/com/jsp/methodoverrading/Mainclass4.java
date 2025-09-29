package com.jsp.methodoverrading;
class FacebookOld{
	void reaction() {
		System.out.println("Like");
	}
}
class FacebookNew extends FacebookOld{
	@Override
	void reaction() {
		System.out.println("Like,Love,Laygh.Wow,Haha,Angry");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		FacebookOld fb=new FacebookNew();   //Upcasting
		fb.reaction(); //although Parent can't accept child property but here output
		//will be "Like,Love,Laygh.Wow,Haha,Angry" Since child is using parent proprty
		//and just modified it
	}
}

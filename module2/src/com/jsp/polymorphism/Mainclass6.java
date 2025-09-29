package com.jsp.polymorphism;

public class Mainclass6 {
	public static void main(String[] args) {
		FacebookWebsite web=new FacebookWebsite();
		DisplayManager.manager(web);
		System.out.println("--------------------------");
		FacebookMobile app=new FacebookMobile();
		DisplayManager.manager(app);
	}
}

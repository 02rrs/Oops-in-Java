package com.jsp.particalabstraction;

public class Mainclass6 {
	public static void main(String[] args) {
		HomePage hp=new HomePage();
		hp.header();
		hp.body();
		System.out.println("------------------------");
		SearchPage sp=new SearchPage();
		sp.header();
		sp.body();
		System.out.println("------------------------");
		ProfilePage pp=new ProfilePage();
		pp.header();
		pp.body();
	}
}

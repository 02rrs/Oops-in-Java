package com.jsp.particalabstraction;

public class Mainclass4 {
	public static void main(String[] args) {
		HotstarFree free=new HotstarFree();
		ContentManager.accessContent(free);
		System.out.println("-----------------------------");
		HotstarVip vip=new HotstarVip();
		ContentManager.accessContent(vip);
		System.out.println("-----------------------------");
		HotstarPremium premium=new HotstarPremium();
		ContentManager.accessContent(premium);
	}
}

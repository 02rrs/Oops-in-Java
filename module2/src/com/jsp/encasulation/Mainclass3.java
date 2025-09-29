package com.jsp.encasulation;

public class Mainclass3 {
	public static void main(String[] args) {
		Credentials c=new Credentials();
		c.setUserName("rishav_raj");
		System.out.println(c.getUserName());
		c.setPassword("rishav");
		System.out.println(c.getPassword());
	}
}

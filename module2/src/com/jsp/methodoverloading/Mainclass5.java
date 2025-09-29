package com.jsp.methodoverloading;
class Facebook
{
	void login(String username,String pass) {
		System.out.println("Login with user name and password");
	}
	void login(long mob,String password) {
		System.out.println("Login with mobile number and password");
	}
}
public class Mainclass5 {
	public static void main(String[] args) {
		Facebook ref=new Facebook();
		ref.login(911877555677L, "abccbd");
		ref.login("rrs", "aabbcc");
	}
}

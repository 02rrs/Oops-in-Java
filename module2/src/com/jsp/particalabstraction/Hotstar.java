package com.jsp.particalabstraction;

public abstract class Hotstar {
	void login() {
		System.out.println("Login Sucessfull");
	}
	abstract void watch();
}
class HotstarFree extends Hotstar{
	@Override
	void watch() {
		System.out.println("Ad+Few Content");
	}
}
class HotstarVip extends Hotstar{
	@Override
	void watch() {
		System.out.println("Ad+All Content");
	}
}
class HotstarPremium extends Hotstar{
	@Override
	void watch() {
		System.out.println("All Contant+No Adds");
	}
} 
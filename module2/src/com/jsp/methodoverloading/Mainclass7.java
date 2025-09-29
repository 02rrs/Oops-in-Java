package com.jsp.methodoverloading;
class Laptop
{
	void unlock(String password) {
		System.out.println("Unlock with password");
	}
	void unlock(int pin) {
		System.out.println("Unlock with pin");
	}
	void unlock(FingerPrint obj) {
		System.out.println("Unlock with finger print");
	}
}
public class Mainclass7 {
	public static void main(String[] args) {
		Laptop lap=new Laptop();
		lap.unlock("rrs");
		lap.unlock(1009);
		lap.unlock(new FingerPrint());
	}
}

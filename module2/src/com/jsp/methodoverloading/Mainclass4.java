package com.jsp.methodoverloading;
class Flipkart{
	void payment() {
		System.out.println("COD");
	}
	void payment(long card) {
		System.out.println("CARD");
	}
	void payment(String upi) {
		System.out.println("UPI");
	}
	void payment(String un,String pass) {
		System.out.println("NetBanking");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Flipkart ref=new Flipkart();
		ref.payment();
		ref.payment(76689966788L);
		ref.payment("singhrishav");
		ref.payment("rishav", "sam");
	}
}

package com.jsp.polymorphism;
class Flipkart{
	void play() {
		System.out.println("COD");
	}
	void pay(long card) {
		System.out.println("CARD: Extra 10% discount");
	}
	void pay(String upi) {
		System.out.println("UPI: 5% cashback");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Flipkart ref=new Flipkart();
		ref.play();
		ref.pay(88399208849920L);
		ref.pay("rrs@ybl"); 
	}
}

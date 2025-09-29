package com.jsp.constructorchanning;
class Amazon{
	Amazon(){
		System.out.println("Shopping");
	}
	Amazon(double subscriptionCharge){
		this();
		System.out.println("Prime video");
		System.out.println("Prime music");
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		Amazon a1=new Amazon();
		System.out.println("-----------------------------------");
		Amazon a2=new Amazon(1099.0);
	}
}

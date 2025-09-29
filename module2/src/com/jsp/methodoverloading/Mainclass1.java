package com.jsp.methodoverloading;
class Demo{
	void test(int a) {
		System.out.println("Somke Testing");
	}
	void test(double d) {
		System.out.println("Ad-Hoc Testing");
	}
	void test(String s) {
		System.out.println("Regressing Testing");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Demo ref=new Demo();
		ref.test(10);
		ref.test(2.5);
		ref.test("acss");
	}
}

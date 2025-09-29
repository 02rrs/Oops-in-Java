package com.jsp.methodoverrading;
class Demo{
	void test() {
		System.out.println("Manual Testing");
	}
}
class Sample extends Demo{
	@Override 
	void test() {
		System.out.println("Automation Testing");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Demo d=new Demo();
		d.test();
		Sample s=new Sample();
		s.test();
	}
}

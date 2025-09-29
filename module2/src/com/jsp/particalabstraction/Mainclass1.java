package com.jsp.particalabstraction;
abstract class Demo{
	abstract void test();
	abstract void disp();
}
class Sample extends Demo{
	@Override
	void test() {
		System.out.println("Executing test()");
	}
	void disp() {
		System.out.println("Executing disp()");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Sample ref=new Sample();
		ref.test();
		ref.disp();
	}
}

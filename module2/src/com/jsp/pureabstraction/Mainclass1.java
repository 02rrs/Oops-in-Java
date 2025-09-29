package com.jsp.pureabstraction;
interface Demo{
	void test();//--> public abstract void test();
}
class Sample implements Demo{
	@Override
	public void test() {
		System.out.println("Executing test()....");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Demo ref=new Sample();
		ref.test(); 
	}
}

package com.jsp.inheritance;
class Demo{
	int x=10;
	void help() {
		System.out.println("Executing help()");
	}
}
class Sample extends Demo{
	void disp() {
		System.out.println("Executing disp()");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Demo obj=new Demo();
		Sample ref=new Sample();
		System.out.println(obj.x);
		obj.help();
//		obj.disp(); //Not allowed
		System.out.println(ref.x);
		ref.help();
		ref.disp();
	}
}

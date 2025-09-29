package com.jsp.upcasting;
class Alpha{
	void test() {
		System.out.println("Executing test().....");
	}
}
class Beta extends Alpha{
	void disp() {
		System.out.println("Executing disp().....");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Beta ref=new Beta();
		ref.test();
		ref.disp();
		Alpha obj=ref; //Upcasting Beta---->Alpha 
		obj.test();
	}
}

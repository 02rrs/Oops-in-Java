package com.jsp.extra;
//Default Concrete Method
interface Readable
{
	default void test() {
		System.out.println("Executing test()...");
	}
}
class Reader implements Readable{
	
}
public class Mainclass1 {
	public static void main(String[] args) {
		Readable ref=new Reader();
		ref.test();
	}
}

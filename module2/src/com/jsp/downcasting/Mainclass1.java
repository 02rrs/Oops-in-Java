package com.jsp.downcasting;
class Demo{
	
}
class Sample extends Demo{
	
}
public class Mainclass1 {
	public static void main(String[] args) {
		Demo ref=new Sample();//Doing upcasting here
		Sample obj=(Sample)ref;
		System.out.println(ref);
		System.out.println(obj);
	}
}

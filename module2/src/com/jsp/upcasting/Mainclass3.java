package com.jsp.upcasting;
class Delta{
	int x=100;
}
class Example extends Delta{
	int y=200;
}

public class Mainclass3 {
	public static void main(String[] args) {
		Delta obj=new Example();
		System.out.println(obj.x);
	}
}

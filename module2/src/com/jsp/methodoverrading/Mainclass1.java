package com.jsp.methodoverrading;
class Parent{
	void watchTv() {
		System.out.println("News/Srial");
	}
}
class Child extends Parent{
	@Override                            //Good to write
	void watchTv() {
		System.out.println("Music/sports");
	}
}
public class Mainclass1 {
	public static void main(String[] args) {
		Parent p=new Parent();
		p.watchTv();
		Child c=new Child();
		c.watchTv(); 
	}
}

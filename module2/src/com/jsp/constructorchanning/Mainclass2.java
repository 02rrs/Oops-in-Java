package com.jsp.constructorchanning;
class Iphone{
	Iphone(){
		this(10);
		System.out.println("Max");
	}
	Iphone(int a){
		this(false);
		System.out.println("Pro");
	}
	Iphone(boolean b){
		System.out.println("Iphone");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Iphone i=new Iphone();
	}
}

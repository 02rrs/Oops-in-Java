package com.jsp.methodoverloading;
class Sample{
	void love(int a) {
		System.out.println("Love Eating");
	}
	void love(int a, int b) {
		System.out.println("Love Travelling");
	}
	void love(int a,int b,int c) {
		System.out.println("Love Sleeping");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Sample obj=new Sample();
		obj.love(10);
		obj.love(10, 20);
		obj.love(10,20,30);
	}
}

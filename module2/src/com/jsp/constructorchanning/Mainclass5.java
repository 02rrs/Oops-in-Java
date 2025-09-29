package com.jsp.constructorchanning;
class Demo{
	Demo(){
		System.out.println("Demo() Const");
	}
}
class Sample extends Demo{
	Sample(){
		super();
		System.out.println("Sample() const");
	}
}
public class Mainclass5 {
	public static void main(String[] args) {
		Sample s1=new Sample();
	}
}

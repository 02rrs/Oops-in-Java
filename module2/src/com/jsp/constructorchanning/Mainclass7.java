package com.jsp.constructorchanning;
class Delta{
	Delta(){
		System.out.println("Delta() const");
	}
}
class Example extends Delta{
	Example(){
		System.out.println("Example const");//Here implicitly chainning is estd from subclass to superclass
	}
}
public class Mainclass7 {
	public static void main(String[] args) {
		Example e=new Example();
	}
}

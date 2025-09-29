package com.jsp.constructorchanning;
class Alpha{
	Alpha(){
		System.out.println("Alpha() const");
	}
	Alpha(int a){
		System.out.println("Alpha(int) const");
	}
}
class Beta extends Alpha{
	Beta(){
		super(10);
		System.out.println("Beta const");
	}
}
public class Mainclass6 {
	public static void main(String[] args) {
		Beta b=new Beta();
	}
}

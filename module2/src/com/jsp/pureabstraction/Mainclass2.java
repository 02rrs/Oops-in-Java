package com.jsp.pureabstraction;
interface Delta{
	void disp();
	void help();
}
class Example implements Delta{

	@Override
	public void disp() {
		System.out.println("Executing disp()");
	}

	@Override
	public void help() {
		System.out.println("Executing help()");
	}
	
}
public class Mainclass2 {
	public static void main(String[] args) {
		Delta ref=new Example();
		ref.disp();
		ref.help();
	}
}

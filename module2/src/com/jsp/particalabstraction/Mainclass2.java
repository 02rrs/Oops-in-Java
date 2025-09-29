package com.jsp.particalabstraction;
abstract class Alpha{
	abstract void help();
	void send() {
		System.out.println("Executing send()....");
	}
}
class Beta extends Alpha{
	@Override
	void help() {
		System.out.println("Executing help()....");
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Alpha ref=new Beta(); //Upcasting
		ref.help();
		ref.send();
	}
}

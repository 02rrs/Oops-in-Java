package com.jsp.pureabstraction;
class Helper{
	void help() {
		System.out.println("Executing help()...");
	}
}
interface Writeable{
	void write();
}
class Utility extends Helper implements Writeable{

	@Override
	public void write() {
		System.out.println("Executing write()...");
	}
	
}
public class Mainclass4 {
	public static void main(String[] args) {
		Utility ref=new Utility();
		ref.help();
		ref.write();
	}
}

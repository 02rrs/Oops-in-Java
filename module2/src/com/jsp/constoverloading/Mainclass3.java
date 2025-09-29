package com.jsp.constoverloading;
class Developer{
	Developer(int a,String s){
		System.out.println("Full Stack Developer");
	}
	Developer(String s, int a){
		System.out.println("Enterprise App Developer");
	}
}
public class Mainclass3 {

	public static void main(String[] args) {
		Developer d1= new Developer(10,"Java");
		Developer d2=new Developer("Java",10); 

	}

}

package com.jsp.particalabstraction;

public class Mainclass5 {
	public static void main(String[] args) {
		Samsung s25=new Samsung();
		SmartPhone.showProperties(s25);
		System.out.println("-----------------------------");
		Onepluse r13=new Onepluse();
		SmartPhone.showProperties(r13);
		System.out.println("-----------------------------");
		Vivo v20=new Vivo();
		SmartPhone.showProperties(v20);
	}
}

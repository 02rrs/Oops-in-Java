package com.jsp.pureabstraction;

public class Mainclass8 {
	public static void main(String[] args) {
		English e=new English();
		Kanada k=new Kanada();
		Hindi h=new Hindi();
		Google.convert(e, h);
		System.out.println("----------------");
		Google.convert(k, h);
	}
}
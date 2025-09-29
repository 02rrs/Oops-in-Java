package com.jsp.pureabstraction;

public class Mainclass7 {
	public static void main(String[] args) {
		OracleDriver od=new OracleDriver();
		DriverManager.registerDriver(od);
		System.out.println("---------------------------");
		MicrosoftDriver md=new MicrosoftDriver();
		DriverManager.registerDriver(md);
		System.out.println("---------------------------");
		IbmDriver id=new IbmDriver();
		DriverManager.registerDriver(id);
	}
}
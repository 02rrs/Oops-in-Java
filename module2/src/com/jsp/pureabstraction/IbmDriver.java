package com.jsp.pureabstraction;

public class IbmDriver implements Driver {

	@Override
	public void register() {
		System.out.println("Registered to DB2");
	}
	
}

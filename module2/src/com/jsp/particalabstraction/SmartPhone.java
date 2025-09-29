package com.jsp.particalabstraction;

public class SmartPhone {
	static void showProperties(Android a) {
		if(a!=null) {
			a.services();
			a.ui();
		}
	}
}
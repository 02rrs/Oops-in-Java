package com.jsp.polymorphism;

public class Manager {
	static void assignTask(Developer dev) {
		if(dev!=null) {
			dev.develop();
		}
	}
}

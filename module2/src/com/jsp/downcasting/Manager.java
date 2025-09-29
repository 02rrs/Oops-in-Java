package com.jsp.downcasting;

public class Manager {
	static void review(SoftwareEngineer sw) {
		if(sw!=null) {
			if(sw instanceof Developer) {
				Developer dev=(Developer)sw;
				dev.coding();
			}
			else if(sw instanceof Tester) {
				Tester qa=(Tester)sw;
				qa.testing();
			}
		}
	}
}

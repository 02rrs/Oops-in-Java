package com.jsp.downcasting;

public class SoftwareEngineer {
	void meeting() {
		System.out.println("In meeting");
	}
}
class Developer extends SoftwareEngineer{
	void coding() {
		System.out.println("Coding..........");
	}
}
class Tester extends SoftwareEngineer{
	void testing() {
		System.out.println("testing............");
	}
}
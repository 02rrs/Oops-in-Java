package com.jsp.encasulation;

public class Person {
	private int age;
	public int getAge() {
		//Authorization---Pin/otp/userid&password/SecurityQuestion
		return age;
	}
	public void setAge(int age) {
		//Authorization
		this.age=age;	
	}
}

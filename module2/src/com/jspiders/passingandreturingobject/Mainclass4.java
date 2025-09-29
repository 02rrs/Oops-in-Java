package com.jspiders.passingandreturingobject;

public class Mainclass4 {
	public static void main(String[] args) {
		Account a1=Bank.createAccount();
		Bank.displayAccountDetails(a1);
	}
}

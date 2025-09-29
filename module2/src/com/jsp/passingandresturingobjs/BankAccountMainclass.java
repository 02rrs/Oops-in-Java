package com.jsp.passingandresturingobjs;

public class BankAccountMainclass {

	public static void main(String[] args) {
		Account a1=Bank.createAccount();
		Bank.displayBankDetails(a1);
		System.out.println("-----------------------");
		Account a2=Bank.createAccount();
		Bank.displayBankDetails(a2);
	}
}
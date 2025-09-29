package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class Bank {
	static void displayBankDetails(Account a) {
		if(a!=null) {
			System.out.println("Account number: "+a.accNum);
			System.out.println("Account Balance: "+a.accBal);
		}
	}
	static Account createAccount() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Account Number");
		long accNum=scan.nextLong();
		System.out.println("Enter Account Balance");
		double accBal=scan.nextDouble();
		Account a=new Account(accNum,accBal);
		return a;
	}
}

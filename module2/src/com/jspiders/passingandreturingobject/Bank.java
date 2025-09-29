package com.jspiders.passingandreturingobject;

import java.util.Scanner;

public class Bank {
	static void displayAccountDetails(Account a) {
		if(a!=null)
		{
			System.out.println("Account Number"+a.accountNumber);
			System.out.println("Account Balance"+a.accountBalance);
		}
	}
	static Account createAccount() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enetr Account Number");
		long accountNumber=scan.nextLong();
		System.out.println("Enter Account Balance");
		double accountBalance=scan.nextDouble();
		Account a=new Account(accountNumber,accountBalance);
		return a;
	}
}

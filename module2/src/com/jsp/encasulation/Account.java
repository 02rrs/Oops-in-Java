package com.jsp.encasulation;
//Java Bean Class
//Fully encapsulated
public class Account {
	private long accountNumber;
	private double accountBalace;
	public long getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(long accountNumber) {
		this.accountNumber = accountNumber;
	}
	public double getAccountBalace() {
		return accountBalace;
	}
	public void setAccountBalace(double accountBalace) {
		this.accountBalace = accountBalace;
	}
}

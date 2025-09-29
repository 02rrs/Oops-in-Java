package com.jspiders.intro;

import java.util.Scanner;

public class Program2 {

	public static void main(String[] args) {
		System.out.println("Program Starts");
		System.out.println("Plse enter the value");
		Scanner scan=new Scanner(System.in);
		int val=scan.nextInt();
		System.out.println("Value of val is "+val);
		System.out.println("Program Ends");
		scan.close();

	}

}

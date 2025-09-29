package com.jspiders.passingandreturingobject;

import java.util.Scanner;

public class PhoneBook {
	static void displayContactInfo(Contact c) {
		if(c!=null) {
			System.out.println("Phone Number: "+c.number);
			System.err.println("Name: "+c.name);
			
			
		}
	}
	static Contact createContact() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Phone Number");
		long number=scan.nextLong();
		System.out.println("Enter the name");
		String name=scan.next();
		Contact c = new Contact(number, name);
		return c;
	}
}

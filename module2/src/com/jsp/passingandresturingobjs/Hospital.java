package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class Hospital {
	static void showPatient(Patient p) {
		if(p!=null) {
			System.out.println("Age: "+p.age);
			System.out.println("ID: "+p.id);
			System.out.println("Blood Group: "+p.bloodGrp);
		}
	}
	static Patient createPatient() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Age");
		int age=scan.nextInt();
		System.out.println("Enter ID");
		int id=scan.nextInt();
		System.out.println("Enter Blood Group");
		String bloodGrp=scan.next();
		Patient p=new Patient(age,id,bloodGrp);
		return p;
	}
}

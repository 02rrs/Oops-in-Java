package com.jspiders.passingandreturingobject;

import java.util.Scanner;

public class Hr {
	static void displayEmployeeDetails(Employee e) {
		if(e!=null) {
			System.out.println("Eid : "+e.eid);
			System.out.println("CTC : "+e.ctc);
		}
	}
	static Employee employeeCreateEmployee() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enetr EID");
		int eid=scan.nextInt();
		System.out.println("Enter CTC");
		double ctc=scan.nextDouble();
		Employee e=new Employee(eid,ctc);
		return e;
	}
}

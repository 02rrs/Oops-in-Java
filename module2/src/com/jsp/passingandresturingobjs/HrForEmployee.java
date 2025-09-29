package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class HrForEmployee {
	static void displayEmployee(Employee e) {
		if(e!=null) {
			System.out.println("EmployeeId : "+e.eid);
			System.out.println("CTC : "+e.ctc);
		}
	}
	static Employee createEmployee() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter EmployeeId");
		int eid=scan.nextInt();
		System.out.println("Enter ctc");
		double ctc=scan.nextDouble();
		Employee e=new Employee(eid, ctc);
		return e;
		
	}
}

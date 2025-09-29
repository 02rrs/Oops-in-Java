package com.jspiders.passingandreturingobject;

import java.util.Scanner;

public class StudentHelper {
	static void displayStudentDetails(Student s) {
		if(s!=null) {
			System.out.println("ID: "+s.id);
			System.out.println("CGPA: "+s.cgpa);
			System.out.println("YOP: "+s.yop);
		}
	}
	static Student createStudent() {
		Scanner scan=new Scanner(System.in);
		
		System.out.println("Enter id");
		int id=scan.nextInt();
		
		System.out.println("Enetr Cgpa");
		double cgpa=scan.nextDouble();
		
		System.out.println("Enter Yop");
		int yop=scan.nextInt();
		
		Student s=new Student(id,cgpa,yop);
		return s;
	}
}        

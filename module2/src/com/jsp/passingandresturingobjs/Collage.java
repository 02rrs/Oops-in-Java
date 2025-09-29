package com.jsp.passingandresturingobjs;

import java.util.Scanner;

public class Collage {
	static void dispStudentInfo(Student s) {
		if(s!=null) {                       //we are comparing it with null value because as a reference variable there is always a posiblity that value may be null if it is it will give NullPointer Exception
			System.out.println("YOP: "+s.yop);
			System.out.println("CGPA: "+s.cgpa);
			System.out.println("Email: "+s.email);
		}
	}
	static Student createStudent() {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter YOP");
		int yop=scan.nextInt();
		System.out.println("Enter Cgpa");
		double cgpa=scan.nextDouble();
		System.out.println("Enter email");
		String email=scan.next();
		Student s=new Student(yop,cgpa,email);
		return s;
	}
}

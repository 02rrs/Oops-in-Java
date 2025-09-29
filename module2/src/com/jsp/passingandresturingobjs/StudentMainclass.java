package com.jsp.passingandresturingobjs;

public class StudentMainclass {
	public static void main(String[] args) {
		Student s1=Collage.createStudent();
		Collage.dispStudentInfo(s1);
		System.out.println("-----------------------");
		Student s2=Collage.createStudent();
		Collage.dispStudentInfo(s2);
	}
}

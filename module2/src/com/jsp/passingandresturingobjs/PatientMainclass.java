package com.jsp.passingandresturingobjs;

public class PatientMainclass {
	public static void main(String[] args) {
		Patient p1=Hospital.createPatient();
		Hospital.showPatient(p1);
	}
}

package com.jsp.passingandresturingobjs;

public class EmployeeMainclass {

	public static void main(String[] args) {
		Employee e1=HrForEmployee.createEmployee();
		HrForEmployee.displayEmployee(e1);
		System.out.println("----------------------------");
		Employee e2=HrForEmployee.createEmployee();
		HrForEmployee.displayEmployee(e2);
	}

}

package com.jsp.constoverloading;
class Student{
	Student(){
		System.out.println("Initilize Personal details");
		System.out.println("Initilize Education details");
		System.out.println("Student Object Created");
	}
	Student(boolean b){
		System.out.println("Initilize Personal details");
		System.out.println("Initilize Education details");
		System.out.println("Initilize Experiance details");
		System.out.println("Student Object Created");

	}
}
public class Mainclass5 {
 
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1=new Student();
		Student s2=new Student(false);
	}

}

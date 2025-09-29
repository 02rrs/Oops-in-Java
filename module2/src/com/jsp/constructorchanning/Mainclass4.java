package com.jsp.constructorchanning;
class Student{
	Student(){
		System.out.println("Initilize Personal Details");
		System.out.println("Initilize academic Details");
	}
	Student(boolean b){
		this();
		System.out.println("Initilize Expericence Details");
	}
}
public class Mainclass4 {
	public static void main(String[] args) {
		Student fresher=new Student();
		System.out.println("--------------------------------");
		Student experience=new Student(true);
	}
}

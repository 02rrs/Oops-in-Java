package com.jsp.constoverloading;
class City
{
	City(int a){
		System.out.println("Londan");
	}
	City(double d){
		System.out.println("Paris");
	}
	City(String s){
		System.out.println("New York");
	}
}
public class Mainclass1 {

	public static void main(String[] args) {
		City c1=new City(10);
		City c2=new City(10.33);
		City c3=new City("Java");
	}

}

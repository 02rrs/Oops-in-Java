package com.jsp.hasarelationship;
class Engine{
	void power() {
		System.out.println("Engine Delivers Power");
	}
}
class Driver{
	void drive() {
		System.out.println("Driver is Driving");
	}
}
class Car{
	Engine eng=new Engine();//Car Has-A Engine:Composition
	Driver dr;//Car Has-A Driver: Aggregation
	Car(Driver dr){
		this.dr=dr;
	}
}
public class Mainclass2 {
	public static void main(String[] args) {
		Driver dr=new Driver();
		Car c=new Car(dr);
		c.dr.drive();
		c.eng.power();
	}
}
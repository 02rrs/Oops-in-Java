package com.jsp.pureabstraction;

public class Mainclass6 {
	public static void main(String[] args) {
		Circle c=new Circle();
		ShapeToolKit.drawShape(c);
		System.out.println("----------------------");
		Triangle t=new Triangle();
		ShapeToolKit.drawShape(t);
		System.out.println("----------------------");
		Rectangle r=new Rectangle();
		ShapeToolKit.drawShape(r);
	}
}

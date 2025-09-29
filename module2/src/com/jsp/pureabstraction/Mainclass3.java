package com.jsp.pureabstraction;
interface Alpha{
	void play();
}
interface Beta{
	void start();
}
class Gamma implements Alpha,Beta{

	@Override
	public void start() {
		System.out.println("Executing start()....");
	}

	@Override
	public void play() {
		System.out.println("Executing play()....");
	}
	
}
public class Mainclass3 {
	public static void main(String[] args) {
		Gamma g=new Gamma();
		g.start();
		g.play(); 
	}
}

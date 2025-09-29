package com.jsp.hasarelationship;
class Camera{
	void selfie() {
		System.out.println("Selfie");
	}
}
class SimCard{
	void services() {
		System.out.println("Call/Message/Data");
	}
}
class Mobile{
	Camera cam=new Camera(); //Mobile Has-A Camera:Composition
	SimCard sim;//Mobile Has-A SimCard: Aggregation
	Mobile(SimCard sim){
		this.sim=sim;
	}
}
public class Mainclass3 {
	public static void main(String[] args) {
		SimCard sim=new SimCard();
		Mobile mob=new Mobile(sim);
		mob.cam.selfie();
		mob.sim.services();
	}
}

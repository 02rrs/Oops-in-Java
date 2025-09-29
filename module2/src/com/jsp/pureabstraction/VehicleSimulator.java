package com.jsp.pureabstraction;

public class VehicleSimulator {
	static void simulator(Vehicle v) {
		if(v!=null) {
			v.start();
			v.stop();
		}
	}
}

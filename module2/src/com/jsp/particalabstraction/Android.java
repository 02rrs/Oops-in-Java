package com.jsp.particalabstraction;

public abstract class Android {
	void services() {
		System.out.println("Call/Internet/Messages");
	}
	abstract void ui();
}
class Samsung extends Android{
	@Override
	void ui() {
		System.out.println("OneUi");
	}
}
class Onepluse extends Android{
	@Override
	void ui() {
		System.out.println("OxygenOs");
	}
}
class Vivo extends Android{
	@Override
	void ui() {
		System.out.println("FuntouchOs");
	}
}
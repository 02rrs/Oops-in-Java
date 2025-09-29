package com.jsp.methodoverrading;
class Windows10{
	void startMenu() {
		System.out.println("List-View");
	}
}
class Windows11 extends Windows10{
	@Override
	void startMenu() {
		System.out.println("Grid-View");
	}
}
public class Mainclass6 {
	public static void main(String[] args) {
		Windows10 ref=new Windows10();
		ref.startMenu();
		Windows11 obj=new Windows11();
		obj.startMenu();
		Windows10 win=new Windows11();
		win.startMenu();
	}
}
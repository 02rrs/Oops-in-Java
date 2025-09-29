package com.jsp.methodoverrading;
class GmailV1{
	void compose() {
		System.out.println("Create a New Tab in Browser");
	}
}
class GmailV2 extends GmailV1{
	@Override
	void compose() {
		System.out.println("Create a Pop up Box in Same Tab");
	}
}
public class Mainclass7 {
	public static void main(String[] args) {
		GmailV1 v1=new GmailV1();
		v1.compose();
		GmailV2 v2=new GmailV2();
		v2.compose();
		GmailV1 obj=new GmailV2(); //Upcasting
		obj.compose();
	}
}

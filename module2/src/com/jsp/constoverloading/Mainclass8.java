package com.jsp.constoverloading;
class Pizza{
	String type="Regular";
	int price=150;
	boolean cheese;
	String toping1,toping2;
	Pizza(boolean c){
		cheese=c;
		if(c==true)
			price=price+80;
	}
	Pizza(String t1,boolean c){
		toping1=t1;
		cheese=c;
		price=price+30;
		if(c==true)
			price=price+80;
	}
	Pizza(String t1, String t2, boolean c){
		toping1=t1;
		toping2=t2;
		cheese=c;
		price=price+50;
		if(c==true)
			price=price+80;
	}
	void bill() {
		double gst=price+price*0.18;
		double total=price+gst;
		System.out.println("Type is "+type);
		System.out.println("Toping1 is "+toping1);
		System.out.println("Toping2 is "+toping2);
		System.out.println("Cheese "+cheese);
		System.out.println("Price of your pizza is "+price);
		System.out.println("Gst applied is "+gst);
		System.out.println("Total bill is "+total);
		
	}
	
}
public class Mainclass8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Pizza p1=new Pizza("Paneer",true);
		p1.bill();
	}

}

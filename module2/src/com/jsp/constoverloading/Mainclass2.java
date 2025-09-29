package com.jsp.constoverloading;
class Biriyani{
	Biriyani(int a){
		System.out.println("Ambur Biriyani");
	}
	Biriyani(int a, int b){
		System.out.println("Hyderibadi Biriyani");
	}
	Biriyani(int a, int b, int c){
		System.out.println("Mugalai Biriyani");
	}
}
public class Mainclass2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Biriyani b1=new Biriyani(10);
		Biriyani b2=new Biriyani(10,20);
		Biriyani b3=new Biriyani(10,20,30);
	}

}

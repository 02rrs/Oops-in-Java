package com.jsp.constoverloading;
class Amazon{
	Amazon(){
		System.out.println("Create account");
		System.out.println("Shopping");
	}
	Amazon(double subscription){
		System.out.println("Create prime Account");
		System.out.println("Watch Prime video");
		System.out.println("Enjoy Prime music");
		System.out.println("Enjoy Shopping dilivery within 2 days");
	}
}
public class Mainclass4 {

	public static void main(String[] args) { 
		// TODO Auto-generated method stub
		Amazon acc1=new Amazon();
		System.out.println("-------------------------");
		Amazon acc2=new Amazon(1299.0);
	}

}

package com.jsp.methodoverloading;
class Irctc
{
	void search(int trainNum) {
		System.out.println("Search with train number");
	}
	void search(String src,String dest) {
		System.out.println("Search with source and destation");
	}
	void search(long pnr) {
		System.out.println("Search with pnr");
	}
}
public class Mainclass6 {
	public static void main(String[] args) {
		Irctc ref=new Irctc();
		ref.search(12007);
		ref.search("Bangalore","Chennai");
		ref.search(3783878390298L);
		
	}
}

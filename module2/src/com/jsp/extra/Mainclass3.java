package com.jsp.extra;

public class Mainclass3 {
	public static void main(String[] args) {
		Day d=Day.TUESDAY;
		System.out.println(d);
		System.out.println("--------------");
		Day[] arr=Day.values();
		for(int i=0;i<arr.length;i++) {
			System.out.println(arr[i]);
		}
	}
}

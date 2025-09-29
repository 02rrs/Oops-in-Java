package com.jsp.pureabstraction;

public class Google {
	static void convert(Launguage from,Launguage to) {
		if(from!=null&&to!=null) {
			from.traslate();
			System.out.println();
			to.traslate();
		}
	}
}

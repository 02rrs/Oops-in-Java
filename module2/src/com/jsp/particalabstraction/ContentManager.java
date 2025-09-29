package com.jsp.particalabstraction;

public class ContentManager {
	static void accessContent(Hotstar hs) {
		if(hs!=null) {
			hs.login();
			hs.watch();
		}
	}
}
 
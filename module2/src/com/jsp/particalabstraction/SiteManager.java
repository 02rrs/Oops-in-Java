package com.jsp.particalabstraction;

public class SiteManager {
	static void loadPage(BasePage bp) {
		if(bp!=null) {
			bp.header();
			bp.body();
		}
	}
}

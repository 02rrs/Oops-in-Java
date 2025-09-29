package com.jsp.particalabstraction;

public abstract class BasePage {
	void header() {
		System.out.println("Header Content");
	}
	abstract void body();
}
class HomePage extends BasePage{
	@Override
	void body() {
		System.out.println("Home page body content");
	}
}
class SearchPage extends BasePage{
	@Override
	void body() {
		System.out.println("Search Page Body content");
	}
}
class ProfilePage extends BasePage{
	@Override
	void body() {
		System.out.println("Profile Page Body content");
	}
}
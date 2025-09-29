package com.jsp.methodoverloading;
class Image{
	
}
class Video{
	
}
class Audio{
	
}
class Location{
	
}
class Whatsapp
{
	void send(String msg) {
		System.out.println("Message sent");
	}
	void send(Image img) {
		System.out.println("Image sent");
	}
	void send(Video vid) {
		System.out.println("Video sent");
	}
	void send(Audio aud) {
		System.out.println("Audio sent");
	}
	void send(Location loc) {
		System.out.println("Location loc");
	}
}
public class Mainclass8 {
	public static void main(String[] args) {
		Whatsapp w=new Whatsapp();
		w.send("Hi");
		w.send(new Image());
		w.send(new Video());
		w.send(new Audio());
		w.send(new Location());
	}
}

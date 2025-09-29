package com.jsp.constoverloading;
class Room{
	Room() {
        System.out.println("Room created with default setup.");
    }
    Room(int size) {
        System.out.println("Room created with size: " + size + " sqft.");
    }
    Room(boolean isFurnished) {
        if (isFurnished)
            System.out.println("Furnished room created.");
        else 
            System.out.println("Unfurnished room created.");
    }
}
public class Mainclass6 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Room r1=new Room();
		Room r2=new Room(350);
		Room r3=new Room(true);
	}

}

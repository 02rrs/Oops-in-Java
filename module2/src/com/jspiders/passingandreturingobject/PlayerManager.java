package com.jspiders.passingandreturingobject;

import java.util.Scanner;

public class PlayerManager {
	static void displayPlayerInfo(Player p)
	{
		if(p!=null) {
			System.out.println("JersyNumber: "+p.jersyNumber);
			System.out.println("PlayerName: "+p.name);
		}
	}
	static Player createPlayer()
	{
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Jersy Number");
		int jersyNumber=scan.nextInt();
		System.out.println("Enetr Player name");
		String name=scan.next();
		Player p=new Player(jersyNumber, name);
		return p;
	}
}

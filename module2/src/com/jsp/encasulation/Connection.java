package com.jsp.encasulation;

public class Connection {
	private static Connection con=new Connection();
	public static Connection getConnection() {
		if(con!=null) {
			return con;
		}
		else {
			con=new Connection();
		}
		return con;
	}
	private Connection() {
		
	}
}
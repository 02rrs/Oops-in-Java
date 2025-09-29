package com.jsp.encasulation;

public class TableData {
	private static TableData ref=null;//Lazy Initilization
	public static TableData getTableData() {
		if(ref==null) {
			ref=new TableData();
		}
		return ref;
	}
	private TableData() {
		//private constructor
	}
}
//It is called lasy initillizatin because no object is created initially, 
//object is created when the getter method is executed for the first time.
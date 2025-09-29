package com.jsp.constoverloading;
class Piza{
	String type;
    int price;
    boolean cheese;
    boolean panBase;
    String topping1, topping2;

    Piza(String t) {
        type = t;
        cheese = false;
        panBase = false;
        topping1 = null;
        topping2 = null;
        price = getBasePrice(t);
    }

    Piza(String t, boolean pBase) {
        type = t;
        cheese = false;
        panBase = pBase;
        topping1 = null;
        topping2 = null;
        price = getBasePrice(t);
        if (pBase) {
            price += 30;
        }
    }

    Piza(String t, String top1, boolean ch, boolean pBase) {
        type = t;
        topping1 = top1;
        topping2 = null;
        cheese = ch;
        panBase = pBase;
        price = getBasePrice(t);
        price += 30;
        if (ch) {
            price += 80;
        }
        if (pBase) {
            price += 30;
        }
    }
    
    Piza(String t, String top1, String top2, boolean ch, boolean pBase) {
        type = t;
        topping1 = top1;
        topping2 = top2;
        cheese = ch;
        panBase = pBase;
        price = getBasePrice(t);
        price += 30;
        price += 20;
        if (ch) {
            price += 80;
        }
        if (pBase) {
            price += 30;
        }
    }

    int getBasePrice(String t) {
        if (t.equals("regular")) 
        	return 150;
        else if (t.equals("medium")) 
        	return 200;
        else if (t.equals("large")) 
        	return 250;
        else {
            System.out.println("Invalid type. Setting to Regular.");
            type = "Regular";
            return 150;
        }
    }
    void bill() {
        double gst = price * 0.18;
        double total = price + gst;

        System.out.println("Pizza Type: " + type);
        System.out.println("Cheese added: " + cheese);
        System.out.println("Pan Base: " + panBase);
        if (topping1 != null) 
        	System.out.println("Topping 1: " + topping1);
        if (topping2 != null) 
        	System.out.println("Topping 2: " + topping2);
        System.out.println("Base Price: " + price);
        System.out.println("GST (18%): " + gst);
        System.out.println("Total Bill: " + total);
    }
}
public class Mainclass9 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Piza p1 = new Piza("Medium", "Paneer",false,false);
        p1.bill();
	}

}

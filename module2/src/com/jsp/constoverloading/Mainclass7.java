package com.jsp.constoverloading;
class Robot{
    Robot() {
        System.out.println("Robot activated with basic settings.");
    }

    Robot(String mode) {
        System.out.println("Robot activated in " + mode + " mode.");
    }

    Robot(int hour) {
        if (hour < 12) {
            System.out.println("Good Morning, Robot is ready.");
        } else if (hour < 18) {
            System.out.println("Good Afternoon, Robot at your service.");
        } else {
            System.out.println("Good Evening, Robot on standby.");
        }
    }
    Robot(boolean isFunny) {
        if (isFunny) {
            System.out.println("Hello, I’m a funny robot. Want to hear a joke?");
        } else {
            System.out.println("Serious mode activated. No jokes today.");
        }
    }
}
public class Mainclass7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Robot r1=new Robot();
	}

}

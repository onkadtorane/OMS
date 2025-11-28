package com.jsp.oms;
import java.util.Scanner;

public class OrderDriver {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		User u1 = new User("Ashok_123", "A@123", "Ashok Patil", 9876543210l);
		System.out.println("\n\n--------WelCome to Order Management System By Onkar--------\n\n");
		System.out.print("Enter your user name :");
		String un = sc.next();
		System.out.print("Enter your password :");
		String pass = sc.next();
		u1.login(un, pass);
		u1.orderFood();
		u1.logout();
		sc.close();
	}

}

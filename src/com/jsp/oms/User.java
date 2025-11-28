package com.jsp.oms;

public class User {

	String userName;
	String password;
	String name;
	long mobNo;
	boolean login1 = false;
	
	public User() {
		// TODO Auto-generated constructor stub
		super();
	}

	public User(String userName, String password, String name, long mobNo) {
		super();
		this.userName = userName;
		this.password = password;
		this.name = name;
		this.mobNo = mobNo;
	}

	public boolean login(String userName,String password) {
		login1 = true;
		return this.userName == userName && this.password == password;
	}
	
	public String getUserName() {
		return login1 ? userName : "please login first";
	}

	public String getName() {
		return login1 ? name : "Please login first";
	}

	public long getMobNo() {
		return login1 ? mobNo : 0l;
	}

	public void setPassword(String password) {
		if(login1) {
			this.password = password;
			System.out.println();
		}
		else {
			System.out.println("Please login first to change the password");
		}
	}

	public void setMobNo(long mobNo) {
		if (login1) {
			this.mobNo = mobNo;
		}
		else {
			System.out.println("Please login first to change mobile number....");
		}
	}
	
	public void logout() {
		login1 = false;
		System.out.println("Account Logout successfully");
	}

	public boolean isLogin() {
		return login1;
	}
	
	public void orderFood() {
		if (login1) {
			Order o1 = new OrderImp();
			o1.preparedFood();
		}
		else {
			System.out.println("Login first to order the food...");
		}
	}

}

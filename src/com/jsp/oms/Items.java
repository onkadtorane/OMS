package com.jsp.oms;

public abstract class Items implements Item {

	String name;
	int noOfItem;
	double price;
	
	public Items() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public Items(String name, double price) {
		super();
		this.name = name;
		this.price = price;
	}
	
	@Override
	public String getName() {
		return name;
	}
	
	@Override
	public double getPrice() {
		return price;
	}

	@Override
	public void getQuatity(int noOfItem ) {
		// TODO Auto-generated method stub
		this.noOfItem = noOfItem;
	}

	public void displayItem() {
		System.out.println(name+"       "+noOfItem+"      "+(price*noOfItem));
	}
}

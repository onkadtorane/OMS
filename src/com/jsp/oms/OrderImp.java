package com.jsp.oms;
import java.util.Scanner;

public class OrderImp implements Order {

	Scanner sc = new Scanner(System.in);
	String[] item = new String[20];
	int[] quant = new int[20];
	int ct = 0;
	double[] bill = new double[20];
	
	public OrderImp() {
		// TODO Auto-generated constructor stub
		super();
	}
	
	
	
	@Override
	public void preparedFood() {
		order();	
	}



	private void order() {
		boolean flag = true;
		while (flag) {
			System.out.print("\nDo you want to order food :");
			char ch = sc.next().charAt(0);
			switch(ch) {
			case 'Y':
			case 'y':
				flag = orderFood();
				break;
			case 'N':
			case 'n':
				System.out.println("Thank you");
				flag = false;
				break;
			}
		}
	}
	
	private void getQuantityNum() {
		System.out.print("How many quantity :");
		quant[ct] = sc.nextInt();
	}
	
	private boolean orderFood() {
		boolean flag1 = true;
		while (flag1) {
			menuCard();
			System.out.println("5) Receipt");
			System.out.println("6) Exit");
			System.out.print("Which item you want order :");
			int ch1 = sc.nextInt();
			switch(ch1) {
			case 1:
				Items p = new Pizza("Pizza",150.0);
				getQuantityNum();
				item[ct] = p.getName();
				bill[ct] = p.getPrice();
				ct++;
				break;
			case 2:
				Items b = new Burger("Burger",90.0);
				getQuantityNum();
				item[ct] = b.getName();
				bill[ct] = b.getPrice();
				ct++;
				break;
			case 3:
				Items v = new VadaPav("Vada Pav",20.0);
				getQuantityNum();
				item[ct] = v.getName();
				bill[ct] = v.getPrice();
				ct++;
				break;
			case 4:
				Items c = new ChickenBiryani("Chicken Biryani",130.0);
				getQuantityNum();
				item[ct] = c.getName();
				bill[ct] = c.getPrice();
				ct++;
				break;
			case 5:
				flag1 = extraFood();
				break;
			case 6:
				System.out.println("Thank you ...");
				flag1 = false;
				break;
			default:
				System.out.println("Invalid input...");
				break;
			}
		}
		return false;
	}

	private boolean extraFood() {
		boolean flag2 = true;
		while (flag2) {
			System.out.println("1) Extra Cheese");
			System.out.println("2) Seasoning");
			System.out.println("3) Nothing");
			System.out.print("Do you want add :");
			int ch2 = sc.nextInt();
			switch(ch2) {
			case 1:
				Items cheese = new Cheese("Extra Cheese",30.0);	
				item[ct] = cheese.getName();
				bill[ct] = cheese.getPrice();
				ct++;
				break;
			case 2:
				Items b = new Seasoning("Seasoning",0.0);
				System.out.println("Seasoning is done");
				item[ct] = b.getName();
				bill[ct] = b.getPrice();
				ct++;
				break;
			case 3:
				System.out.print("Do you want to exit");
				char ch3 = sc.next().charAt(0);
				switch(ch3) {
				case 'Y':
				case 'y':
					receipt();
					return false;
				case 'N':
				case 'n':
					return true;
				default:
					System.out.println("Invalid input...");
				}
			}
		}
		return true;
	}
	
	private void menuCard() {
		// TODO Auto-generated method stub
		System.out.println("\n-------------Menu--------------");
		System.out.println("\n1) Pizza                  150/-");
		System.out.println("2) Burger                  90/-");
		System.out.println("3) Vadapav                 20/-");
		System.out.println("4) Chiken Biryani         130/-");
	}
	
	private void receipt() {
		System.out.println("\nItem  \t\t\t\t\t    Quantity \t Total");
		for(int i = 0;i<10;i++) {
			if(item[i] != null) {
				System.out.println(item[i]+"\t\t\t\t\t        "+quant[i]+"\t "+(bill[i]+(bill[i]*quant[i])));
			}
		}
		System.out.println("\t\t\t\t\t   Total: "+getBill());
	}

	@Override
	public double getBill() {
		// TODO Auto-generated method stub
		double total = 0;
		for (int i =0;i<10;i++) {
			total += (bill[i]+(bill[i]*quant[i]));
		}
		return total;
	}

}

package Function_Recursion;

import java.util.Scanner;

public class Fruits {
	
	String name;
	double price;
	String color;
	
	static Fruits[] fru=new Fruits[10];
	static int index=0;
	
	//constructor for initializing values to variables
	public void Fruits(String name, double price, String color) {
		this.name=name;
		this.price=price;
		this.color=color;
		
	}
	
	static void addFruit() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter name of the fruit");
		String name=sc.nextLine();
			sc.nextLine();
		System.out.println("Enter price of the fruit");
		double price=sc.nextDouble();
		System.out.println("Enter color of the fruit");
		String color=sc.next();
		
		Fruits f=new Fruits();
		fru[index++]=f;
		System.out.println("Fruit added successfully");
	}
	
	static void displayFruits() {
		for(int i=0;i<index;i++) {
			System.out.println(i+" index fruit");
			System.out.println(fru[i].name);
			System.out.println(fru[i].price);
			System.out.println(fru[i].color);
		}
	}
	
	static void checkFruit() {
		
	}
	
	public static void main(String args[]) {
		Scanner sc=new Scanner(System.in);
		boolean start=true;
		
		do {
			System.out.println(" 1.addFruit  \n2.displayFruits\n 3.checkFruits\n 4.exit");
			System.out.println("Enter choice");
			int choice=sc.nextInt();
			switch(choice) {
			case 1:addFruit();
					break;
			case 2:displayFruits();
					break;
			case 3:checkFruit();
					break;
			case 4:System.out.println("Exit successfully");
				start=false;
				break;
			default:System.out.println("Invalid Choice!");
			
			}
		}while(start);
	}

}

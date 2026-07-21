//day 23 - function recursion (or) method recursion
package Function_Recursion;

import java.util.Scanner;

public class Fruit {
	
	String name;
	double price;
	String color;
	
	static Fruit[] fru=new Fruit[10];//here fruit[] act as a datatype because in array it should store different values like string,int,double
	static int index=0;
	
	//constructor
	public Fruit(String name, double price, String color) {
		this.name=name;
		this.price=price;
		this.color=color;
	}
	
	static void addFruit() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter fruit name");
		String name=sc.nextLine();
		  sc.nextLine();
		System.out.println("Enter price");
		double price=sc.nextDouble();
		sc.nextLine();
		System.out.println("Enter color");
		String color=sc.nextLine();
		
		Fruit f=new Fruit(name,price,color);
		fru[index++]=f;
		System.out.println("Fruit added successfully");
		System.out.println();
		  
		
	}
	
	static void displayFruits() {
		for(int i=0;i<index;i++) {
			System.out.println(i+" index fruit");
			System.out.println(fru[i].name);
			System.out.println(fru[i].price);
			System.out.println(fru[i].color);
		}
	}
	
	public static void main(String args[]) {
		addFruit();
		addFruit();
		displayFruits();
	}
}

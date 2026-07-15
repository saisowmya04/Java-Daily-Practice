//Practice Question - Copy Constructor
package Constructors;

public class Laptop {
	String brand;
	String model;
	int price;
	
	public Laptop(String brand,String model,int price) {
		this.brand=brand;
		this.model=model;
		this.price=price;
	}
	
	public Laptop(Laptop l1) {
		brand=l1.brand;
		model=l1.model;
		price=l1.price;
	}
	
	public void display() {
		System.out.println("Brand  : "+brand);
		System.out.println("Model  : "+model);
		System.out.println("Price  : "+price);
		System.out.println();
		
		
	}
	
	public static void main(String args[]) {
		Laptop l1=new Laptop("Dell","Inspiron 15",62000);
		Laptop l2=new Laptop(l1);
		
		
		l1.display();
		l2.display();
		
	}
}

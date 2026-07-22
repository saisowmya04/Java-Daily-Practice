//practice question - polymorphism(constructor overloading) - Online Shopping Product
package Polymorphism;

public class Shopping {
	String name;
	double price;
	String category;
	
	//constructor-1
	public Shopping(String name) {
		this.name=name;
	}
	
	//constructor-2
	public Shopping(String name,double price) {
		this.name=name;
		this.price=price;
	}
	
	//constructor-3
	public Shopping(String name,double price,String category) {
		this.name=name;
		this.price=price;
		this.category=category;
	}
	
	//constructor-4
	public void display() {
		System.out.println("Product Name: "+name);
		System.out.println("Product Price: "+price);
		System.out.println("Category of Product: "+category);
	}

}

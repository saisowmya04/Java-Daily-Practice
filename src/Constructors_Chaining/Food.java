//Day 21: Constructor chaining and this keyword- Practice Problem
package Constructors_Chaining;

public class Food {
	int id;
	String name;
	String item;
	String address;
	
	public Food(int id) {
		this.id=id;
	}
	
	public Food(int id,String name) {
		this.id=id;
		this.name=name;
		System.out.println("Food Order Started");
		System.out.println("Order ID: "+id);
		System.out.println("Restaurant: "+name);
	}
	
	public Food(int id,String name,String item) {
		this(id,name);
		this.item=item;
		System.out.println("Food Item: "+item);
	}
	
	public Food(int id, String name,String item,String address) {
		this(id,name,item);
		this.address=address;
		System.out.println("Delivery Address: "+address);
	}
	
	
	
	
	public static void main(String[] args) {
		Food f=new Food(1001,"Paradise","Chicken Biryani","Hyderabad");
	}

}

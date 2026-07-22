//practice question - polymorphism(constructor overloading + method overloading) - Hotel Room Booking system
package Polymorphism;

public class RoomBooking {
	
	String name;
	String type;
	int days;
	
	
	//constructor-1
	public RoomBooking(String name) {
		this.name=name;
	}
	
	//constructor-2
	public RoomBooking(String name,String type) {
		this.name=name;
		this.type=type;
	}
	
	//constructor-3
	public RoomBooking(String name,String type, int days) {
		this.name=name;
		this.type=type;
		this.days=days;
	}
	
	//method-1
	public int calculateBill(int days) {
		System.out.println("Total bill of number of days you want to stay");
		return days*100;
	}
	
	//method-2
	public int calculateBill(int days,int rate) {
		System.out.println("Total bill of number of days you want to stay based on room");
		return days*rate;
	}
	
	//method-3
	public double calculateBill(int days,int rate,double discount) {
		System.out.println("Total bill after discount");
		return (days*rate)-((days*rate*discount)/100);
	}
	
	//constructor-4
	public void display() {
		System.out.println("Name: "+name);
		System.out.println("Type of Room: "+type);
		System.out.println("Number of days you want to stay: "+days);
	}

}

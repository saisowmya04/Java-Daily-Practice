//practice question - polymorphism(constructor overloading + method overloading) - Hotel Room Booking system
package Polymorphism;

public class RoomBookingMain {

	public static void main(String[] args) {
		
		//creating objects for constructors and calling
		RoomBooking rb1=new RoomBooking("Sai");
		RoomBooking rb2=new RoomBooking("Sowmya","2BHK");
		RoomBooking rb3=new RoomBooking("Charan","3BHK",5);
		
		rb1.display();
		System.out.println();
		rb2.display();
		System.out.println();
		rb3.display();
		System.out.println();
		
		//methods calling
		RoomBooking rb4=new RoomBooking("Kavitha","5BHK",10);
		System.out.println(rb4.calculateBill(10));
		System.out.println(rb4.calculateBill(10, 500));
		System.out.println(rb4.calculateBill(10, 1000, 9));
		
		
	}

}

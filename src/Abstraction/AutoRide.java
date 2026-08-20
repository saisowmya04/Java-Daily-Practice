//ride booking system - abstraction
package Abstraction;

public class AutoRide extends Ride {
	
	@Override
	void dname() {
		System.out.println("The user chose auto ride");

		System.out.println("Name of the driver: Raju");
	}
	
	@Override
	void vnumber() {
		System.out.println("Vehicle Number: AP07AW8990");
	}
	
	@Override
	void pickup_location() {
		System.out.println("Pickup Location: Gachhibowli");
	}
	
	@Override
	void drop_location() {
		System.out.println("Drop Location: Secunderabad");
	}
	
	@Override
	int price() {
		int price=100;
		return price;
	}
	
	@Override
	int distance() {
		int distance=10;
		return distance;
	}
	
	@Override
	void fare_cal(int price, int distance) {
		int total=price*distance;
		System.out.println("The total cost: "+total);
	}

}

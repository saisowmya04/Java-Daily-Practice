//ride booking system - abstraction
package Abstraction;

public class BikeRide extends Ride {
	
	@Override
	void dname() {
		System.out.println("The user chose bike ride");

		System.out.println("Name of the driver: Raju");
	}
	
	@Override
	void vnumber() {
		System.out.println("Vehicle Number: AP07AW8990");
	}
	
	
	@Override
	void pickup_location() {
		System.out.println("Pickup Location: Kukatpally");
	}
	
	@Override
	void drop_location() {
		System.out.println("Drop Location: Gachibowli");
	}
	
	@Override
	int price() {
		int price=50;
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

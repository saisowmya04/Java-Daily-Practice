package Abstraction;

public class BikeRide extends Ride {
	void dname() {
		System.out.println("The user chose bike ride");

		System.out.println("Name of the driver: Raju");
	}
	
	void vnumber() {
		System.out.println("Vehicle Number: AP07AW8990");
	}
	
	void pickup_location() {
		System.out.println("Pickup Location: Kukatpally");
	}
	
	void drop_location() {
		System.out.println("Drop Location: Gachibowli");
	}
	
	int price() {
		int price=50;
		return price;
	}
	
	int distance() {
		int distance=10;
		return distance;
	}
	void fare_cal(int price, int distance) {
		int total=price*distance;
		System.out.println("The total cost: "+total);
	}

}

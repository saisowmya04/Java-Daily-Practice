package Abstraction;

public class AutoRide extends Ride {
	void dname() {
		System.out.println("The user chose auto ride");

		System.out.println("Name of the driver: Raju");
	}
	
	void vnumber() {
		System.out.println("Vehicle Number: AP07AW8990");
	}
	
	void pickup_location() {
		System.out.println("Pickup Location: Gachhibowli");
	}
	
	void drop_location() {
		System.out.println("Drop Location: Secunderabad");
	}
	
	int price() {
		int price=100;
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

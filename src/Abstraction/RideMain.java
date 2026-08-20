//ride booking system- abstraction
package Abstraction;

public class RideMain {

	public static void main(String[] args) {
		//for bike ride class object - if the user want bikeride we create object for bikeride class
		/*
		 * Ride r=new BikeRide(); r.dname(); r.vnumber(); r.pickup_location();
		 * r.drop_location(); int p=r.price();
		 * System.out.println("The cost per km: "+p); int d=r.distance();
		 * System.out.println("The total distance: "+d); r.fare_cal(p,d);
		 */
		
		//for car ride class object - if the user want car ride we create object for carride class
		/*
		 * Ride r=new CarRide(); r.dname(); r.vnumber(); r.pickup_location();
		 * r.drop_location(); int p=r.price();
		 * System.out.println("the cost per km: "+p); int d=r.distance();
		 * System.out.println("The total distance: "+d); r.fare_cal(p, d);
		 */
		
		//for auto ride class object - if the user want auto ride we create object for  autoride class
		Ride r=new AutoRide();
		r.dname();
		r.vnumber();
		r.pickup_location();
		r.drop_location();
		int p=r.price();
		System.out.println("The cost per km: "+p);
		int d=r.distance();
		System.out.println("The total distance: "+d);
		r.fare_cal(p, d);
	}

}

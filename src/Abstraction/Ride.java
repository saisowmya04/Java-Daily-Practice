//Ride booking platform using abstraction
package Abstraction;

public abstract class Ride {
	abstract void dname();
	abstract void vnumber();
	abstract void pickup_location();
	abstract void drop_location();
	abstract int price();
	abstract int distance();
	abstract void fare_cal(int price, int distance);
}

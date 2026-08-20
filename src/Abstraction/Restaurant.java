//Online food delivery system -abstraction
package Abstraction;

public abstract class Restaurant {
	abstract void rname();
	abstract void order();
	abstract int price();
	abstract int quantity();
	abstract void total_price(int price, int quantity);
	
}

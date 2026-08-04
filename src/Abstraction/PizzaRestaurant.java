//Online Food Delivery System  - abstraction
package Abstraction;

public class PizzaRestaurant extends Restaurant {
	void rname() {
		System.out.println("Pizza Hut");
	}
	
	void order() {
		System.out.println("Veg Pizza");
	}
	
	int price() {
		int price=120;
		
		return price;
	}
	
	int quantity() {
		int quantity=3;
		
		return quantity;
	}
	
	void total_price(int price, int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total Bill: "+total_bill);
		
	}

	

	
}

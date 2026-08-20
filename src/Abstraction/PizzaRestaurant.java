//Online Food Delivery System  - abstraction
package Abstraction;

public class PizzaRestaurant extends Restaurant {
	
	@Override
	void rname() {
		System.out.println("Pizza Hut");
	}
	
	@Override
	void order() {
		System.out.println("Veg Pizza");
	}
	
	@Override
	int price() {
		int price=120;
		
		return price;
	}
	
	@Override
	int quantity() {
		int quantity=3;
		
		return quantity;
	}
	
	@Override
	void total_price(int price, int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total Bill: "+total_bill);
		
	}

	

	
}

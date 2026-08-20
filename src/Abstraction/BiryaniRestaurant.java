//Online food delivery system - abstraction
package Abstraction;

public class BiryaniRestaurant extends Restaurant {
	
	@Override
	void rname() {
		System.out.println("Name of the Biryani Restaurant: Pista House");
	}
	
	@Override
	void order() {
		System.out.println("Name of the Item: Chicken Dum Biryani");
	}
	
	@Override
	int price() {
		
		int price=250;
		return price;
		
	}

	@Override
	int quantity() {
		int quantity=2;
		return quantity;
	}
	
	@Override
	void total_price(int price,int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total Bill: "+total_bill);
	}
}

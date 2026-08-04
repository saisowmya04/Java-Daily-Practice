package Abstraction;

public class BiryaniRestaurant extends Restaurant {
	
	void rname() {
		System.out.println("Name of the Biryani Restaurant: Pista House");
	}
	
	void order() {
		System.out.println("Name of the Item: Chicken Dum Biryani");
	}
	
	int price() {
		
		int price=250;
		return price;
		
	}

	
	int quantity() {
		int quantity=2;
		return quantity;
	}
	
	void total_price(int price,int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total Bill: "+total_bill);
	}
}

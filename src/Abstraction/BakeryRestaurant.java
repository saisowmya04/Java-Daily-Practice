package Abstraction;

public class BakeryRestaurant extends Restaurant {
	@Override
	void rname(){
		System.out.println("Name of the Bakery: Siri");
	}
	
	void order() {
		System.out.println("Name of the Item: Cake");
	}
	
	int price() {
		int price=400;
		return price;
	}
	
	int quantity() {
		int quantity=1;
		return quantity;
	}
	
	void total_price(int price,int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total_Bill: "+total_bill);
	}

}

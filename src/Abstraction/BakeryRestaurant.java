//online food delivery system - abstraction
package Abstraction;

public class BakeryRestaurant extends Restaurant {
	@Override
	void rname(){
		System.out.println("Name of the Bakery: Siri");
	}
	
	@Override
	void order() {
		System.out.println("Name of the Item: Cake");
	}
	
	@Override
	int price() {
		int price=400;
		return price;
	}
	
	@Override
	int quantity() {
		int quantity=1;
		return quantity;
	}
	
	@Override
	void total_price(int price,int quantity) {
		int total_bill=price*quantity;
		System.out.println("Total_Bill: "+total_bill);
	}

}

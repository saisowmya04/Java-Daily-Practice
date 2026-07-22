//day 26 - movie ticket system - practice question(Polymorphism -  method overloaded);
package Polymorphism;

public class Movie {
	
	//method-1
	int price=200;
	public int bookTicket(int tickets) {
		int total=tickets*price;
		return total;
	}
	
	//method-2
	public int bookTicket(int tickets, boolean premium) {
		int price1=350;
		if(premium==true) {
			int total=tickets*price1;
			return total;
		}
		else {
			int total=tickets*price;
			return total;
		}
	}
	
	//method-3
	public double bookTicket(int tickets, boolean premium, double discount) {
		if(premium==true) {
			int total1=350*tickets;
			double total2=(total1*(discount/100));
			System.out.println("Final amount after discount");
			return total1-total2;
		}
		else {
			int total1=200*tickets;
			double total2=(total1*(discount/100));
			System.out.println("Final amount after discout");
			return total1-total2;
		}
	}
	

}

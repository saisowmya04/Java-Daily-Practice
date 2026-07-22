//day 26 - movie ticket system - practice question(Polymorphism - method overloaded);
package Polymorphism;

public class MovieMain {

	public static void main(String[] args) {
		Movie m=new Movie();
		System.out.println(m.bookTicket(5));
		System.out.println(m.bookTicket(4, true));
		System.out.println(m.bookTicket(3,true,10));
	}

}

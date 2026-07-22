//practice question - polymorphism(method overloaded) - Electricity bill calculator
package Polymorphism;

public class BillMain {

	public static void main(String[] args) {
		Bill b=new Bill();
		System.out.println("Electricity Bill: "+b.calculateBill(5));
		System.out.println("Electricity bill after adding service charge: "+b.calculateBill(5, 10));
		System.out.println("Electricity Bill after adding service charge and tax: "+b.calculateBill(5, 10, 10));
	
	
	
	}

}

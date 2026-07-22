//practice question - polymorphism(method overloaded) - Electricity bill calculator
package Polymorphism;

public class Bill {
	
	//method-1
	public int calculateBill(int units) {
		return units*8;
	}
	
	//method-2
	public double calculateBill(int units, double serviceCharge) {
		return ((units*8)+serviceCharge);
	}
	
	//method-3
	public double calculateBill(int units, double serviceCharge, double tax) {
		return (((units*8)+serviceCharge)*tax)/100;
	}

}

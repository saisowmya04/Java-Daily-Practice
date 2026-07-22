//practice question - polymorphism(constructor ovverloading) - Bank account creation 
package Polymorphism;

public class BankMain {

	public static void main(String[] args) {
		Bank b1=new Bank("Sai");
		Bank b2=new Bank("Charan","Savings");
		Bank b3=new Bank("Sowmya","Savings",100000);
		
		b1.display();
		System.out.println();
		b2.display();
		System.out.println();
		b3.display();
		
	}

}

//practice question - polymorphism(constructor ovverloading) - Bank account creation 
package Polymorphism;

public class Bank {
	
	String name;
	String type;
	double deposit;
	
	
	//constructor-1
	public Bank(String name) {
		this.name=name;
	}
	
	//constructor-2
	public Bank(String name, String type) {
		this.name=name;
		this.type=type;
	}
	
	//constructor-3
	public Bank(String name, String type, double deposit) {
		this.name=name;
		this.type=type;
		this.deposit=deposit;
	}
	
	//constructor-4
	public void display() {
		System.out.println("Name of the account holder: "+name);
		System.out.println("Type of the account: "+type);
		System.out.println("Initial Deposit: "+deposit);
	}

}

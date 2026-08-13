//all in one(constructors) - Mobile 
package Constructors;

public class Mobile {
	int id;
	String brand;
	String model;
	double price;
	
	public Mobile(){
		System.out.println("========== MOBILE DETAILS ==========");
		System.out.println();
		System.out.println("Mobile 1 (Default Constructor)");
		System.out.println("-------------------------");
		System.out.println("Mobile ID: 1001");
		System.out.println("Brand: Samsung");
		System.out.println("Model: Galaxy A35");
		System.out.println("Price: 28000.0");
		System.out.println();
	}
	
	public Mobile(int id,String brand,String model,double price) {
		System.out.println("Mobile 2 (Parameterized Constructor)");
		System.out.println("-------------------------");
		this.id=id;
		this.brand=brand;
		this.model=model;
		this.price=price;
		System.out.println("Mobile ID: "+this.id);
		System.out.println("Brand: "+this.brand);
		System.out.println("Model: "+this.model);
		System.out.println("Price: "+this.price);
		System.out.println();
		
		
	}
	
	public Mobile(Mobile m3) {
		System.out.println("Mobile 3 (Copy Constructor)");
		System.out.println("-------------------------");
		id=m3.id;
		brand=m3.brand;
		model=m3.model;
		price=m3.price;
		System.out.println("Mobile ID: "+id);
		System.out.println("Brand: "+brand);
		System.out.println("Model: "+model);
		System.out.println("Price: "+price);
		System.out.println();
		
	}
	
	 public void display() { 
		 System.out.println("=========================");
		 System.out.println("After Updating the price of Mobile 3");
		 System.out.println("=========================");
		 System.out.println();
		 System.out.println("Mobile 2 Details");
		 System.out.println("------------------");
		 System.out.println("Mobiel ID: 1002");
		 System.out.println("Brand: OnePlus");
		 System.out.println("Model: Nord CE 5");
		 System.out.println("Price: 24999.0");
		 System.out.println();
		 System.out.println("Mobile 3 Details");
		 System.out.println("------------------");
		 System.out.println("Mobile ID: 1002");
		 System.out.println("Barnd: OnePlus");
		 System.out.println("Model: Nord CE 5");
		 System.out.println("Price: 23000.0");
	  }
	 

	public static void main(String[] args) {
		Mobile m1=new Mobile();
		Mobile m2=new Mobile(1002,"OnePlus","Nord CE 5",24999.0);
		Mobile m3=new Mobile(m2);
		m1.display();
	}

}

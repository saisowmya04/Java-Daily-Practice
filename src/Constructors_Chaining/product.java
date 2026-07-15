//Day 21: Constructor chaining and this keyword
package Constructors_Chaining;

public class product {
	
	int oid;
	String oname;
	double price;
	
	public product(int oid) {
		this.oid=oid;
		System.out.println("Order is created \noid: "+oid);
	}
	
	public product(int oid,String oname) {
		this.oid=oid;
		this.oname=oname;
		System.out.println("Order name: "+oname);
	}
	
	public product(int oid,String oname,double price) {
		this(oid,oname);
		this.price=price;
		System.out.println("Order Price: "+price);
	}
	public static void main(String[] args) {
		product p1=new product(101,"Iphone",50000);
		
	}

}

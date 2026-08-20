package CRUDOperations;

public class Product {
	int productid;
	String productname;
	double price;
	
	public Product(int productid, String productname, double price) {
		this.productid=productid;
		this.productname=productname;
		this.price=price;
	}
	
	public String toString() {
		return "[ProductId: "+productid+" Product Nmae: "+productname+" price: "+price+"]";
	}
}

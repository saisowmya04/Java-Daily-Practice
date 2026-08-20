//implementation of crud operations in list

package CRUDOperations;

import java.util.ArrayList;
import java.util.List;

public class ProductMain {

	public static void main(String[] args) {
		List<Product> p=new ArrayList<>();
		
		p.add(new Product(101,"Laptop",45000.0));
		p.add(new Product(102,"Mobile",20000.0));
		System.out.println(p);
	}

}

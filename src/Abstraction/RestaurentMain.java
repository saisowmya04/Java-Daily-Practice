//Online food delivery system -  abstraction
package Abstraction;

public class RestaurentMain {

	public static void main(String[] args) {
		//for pizza restaurant class object - if the user want pizza we create object for pizza class
		
		/*
		 * Restaurant r=new PizzaRestaurant();//dynamic method displatch r.rname();
		 * r.order(); int n=r.price(); System.out.println("Price of Pizza: "+n); int
		 * q=r.quantity(); System.out.println("Number of Pizza: "+q);
		 * r.total_price(n,q);
		 */
		 
		
		/*
		 * //for biryani restaurant class object - if the user want biryani we create
		 * object for biryani class Restaurant r=new BiryaniRestaurant();//dynamic
		 * method displatch r.rname(); r.order(); int n=r.price();
		 * System.out.println("Price of Chicken Dum Biryani: "+n); int q=r.quantity();
		 * System.out.println("Number of Chicken Dum Biryani: "+q); r.total_price(n, q);
		 */
		  
		
		  //for bakery restaurant class object - if the user want bakery we create object for bakery class
		  Restaurant r=new BakeryRestaurant();
		  r.rname();
		  r.order();
		  int n=r.price();
		  System.out.println("Price of cake: "+n);
		  int q=r.quantity();
		  System.out.println("Number of Cakes: "+q);
		  r.total_price(n,q);
				  
	}

}

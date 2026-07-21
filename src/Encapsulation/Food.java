//day-25 Food delivery app(user to customer) using encapsulation
package Encapsulation;

public class Food {

	public static void main(String[] args) {
		Customer c=new Customer();
		c.setOid(10045);
		c.setCname("Charan");
		c.setAmount(-1000);
		c.setStatus("Pending");
		System.out.println("Order Id: "+c.getOid());
		System.out.println("Customer Name: "+c.getCname());
		System.out.println("Bill Amount: "+c.getAmount());
		System.out.println("Current Status of Order: "+c.getStatus());
	}

}

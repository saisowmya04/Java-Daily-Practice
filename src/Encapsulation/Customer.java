//day-25 Food delivery app(user to customer) using encapsulation
package Encapsulation;

public class Customer {

	private int oid;
	private String cname;
	private int amount;
	private String status;
	
	//getters to access private variables
	public int getOid() {
		return oid;
	}
	
	//getters to access private variables
	public String getCname() {
		return cname;
	}
	
	//getters to access private variables
	public int getAmount() {
		return amount;
	}
	
	//getters to access private variables
	public String getStatus() {
		return status;
	}
	
	//setters to update data
	public void setOid(int oid) {
		this.oid=oid;
	}
	
	//setters to update data
	public void setCname(String cname) {
		this.cname=cname;
	}
	
	//setters to update data
	public void setAmount(int amount) {
		if(amount>0) {
			this.amount=amount;
		}
		else {
			System.out.println("Enter Valid Amount");
		}
	}
	
	//setters to update data
	public void setStatus(String status) {
		if(status=="Pending" || status=="Preparing" || status=="Delivered" || status=="Cancelled") {
			this.status=status;
		}
		
	}

}

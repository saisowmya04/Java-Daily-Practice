//day 25 prcatice problem - mobile recharge system(encapsulation)
package Encapsulation;

public class User1 {
	private long mno;
	private String name;
	private int amount;
	
	//getters to access the private variables
	public int getRecharge() {
		return amount;
	}
	
	//getters to access the private variables
	public String getName() {
		return name;
	}
	
	//getters to access the private variables
	public long getMno() {
		return mno;
	}
	
	//setters to update values
	public void setRecharge(int amount) {
		if(amount>10) {
			this.amount=amount;
			System.out.println("Recharge Successfull");
		}
		else {
			System.out.println("Insufficient Amount");
		}
	}
	
	//setters to update values
	public void setMno(long mno) {
		this.mno=mno;
	}
	
	//setters to update values
	public void setName(String name) {
		this.name=name;
	}

}

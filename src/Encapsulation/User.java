//day-25 user withdraws and deposit money in bank.(encapsulation)
package Encapsulation;

public class User {

	private int balance;
	private String uname;
	private long accno;
	private int amount;
	private int dbalance;
	private int wbalance;
	
	
	//getters to access private variables
	public int getbalance() {
		return balance;
	}
	
	//getters to access private variables
	public String getuname() {
		return uname;
	}
	
	//getters to access private variables
	public long getaccno() {
		return accno;
	}
	
	//getters to access private variables
	public int getDeposit() {
		return dbalance;
	}
	
	//getters to access private variables
	public int getWithdraw() {
		return wbalance;
	}
	
	
	//setters to update values 
	public void setBalance(int balance) {
		this.balance=balance;
		
	}
	
	//setters to update values
	public void setUname(String uname) {
		this.uname=uname;
	}
	
	//setters to update values
	public void setaccno(long accno) {
		this.accno=accno;
	}
	
	
	//to deposit amount
	public void setDeposit(int amount) {
		dbalance=balance+amount;
		this.dbalance=dbalance;
		
		
	}
	
	//to withdraw amount
	public void setWithdraw(int amt) {
		if(amt<=dbalance) {
			wbalance=dbalance-amt;
			this.wbalance=wbalance;
		}
		else {
			System.out.println("Insufficient Balance");
		}
	}
	
	
	
		
	

}

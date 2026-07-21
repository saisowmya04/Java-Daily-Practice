//day-25 user withdraws and deposit money in bank.(encapsulation)
package Encapsulation;

public class Bank {
	
	
	public static void main(String[] args) {
		User u1=new User();
		u1.setBalance(10000);
		u1.setUname("Sai");
		u1.setaccno(1234567892342l);
		u1.setDeposit(1000);
		u1.setWithdraw(2000);
		System.out.println("Balance: "+u1.getbalance());
		System.out.println("User Name: "+u1.getuname());
		System.out.println("Account Number: "+u1.getaccno());
		System.out.println("After Deposit: "+u1.getDeposit());
		System.out.println("After withdraw: "+u1.getWithdraw());
		
		
		
	}

}

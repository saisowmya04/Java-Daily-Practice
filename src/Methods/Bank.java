//practice question - methods
package Methods;

public class Bank {
	
	static double balance=20000;
	
	public void checkBalance() {
		System.out.println("Available Balance: "+balance);
	}
	
	public void deposit(double amount) {
		balance=balance+amount;
		System.out.println("After depositing: "+balance);
		
		
	}
	
	public void withdraw(double amount) {
		if(amount<balance) {
			balance=balance-amount;
			
		}
		else {
			System.out.println("Insufficient balance");
		}
	}
	
	public void displayMenu() {
		
		System.out.println("After withdrawal of amount: "+balance);
		
	}
	
	
	public static void main(String[] args) {
		Bank b=new Bank();
		b.checkBalance();
		b.deposit(10000);
		b.withdraw(200000);
		b.displayMenu();
	}

}

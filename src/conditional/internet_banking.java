package conditional;
import java.util.*;
public class internet_banking {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean acc_status;
		float transfer_amount;
		int balance=999;
		Scanner sc=new Scanner(System.in);
		acc_status=sc.nextBoolean();
		transfer_amount=sc.nextFloat();
		if(acc_status==true) {
			if(transfer_amount>balance) {
				System.out.println("Transaction Successful");
			}
			else {
				System.out.println("Insufficient Balance");
			}
		}
		else {
			System.out.println("Account Blocked");
		}
		
	}

}

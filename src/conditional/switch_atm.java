package conditional;
import java.util.*;
public class switch_atm {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		switch(n) {
		case 1: System.out.println("Your balance is 25000");
				break;
		case 2: System.out.println("Enter amount to deposit");
				break;
		case 3: System.out.println("Enter amount to withdraw");
				break;
		case 4: System.out.println("Displaying mini statement");
				break;
		case 5: System.out.println("Thank you for using our ATM");
				break;
		default: System.out.println("Invalid Choice");
		}
		

	}

}

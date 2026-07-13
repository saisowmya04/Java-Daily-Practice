package conditional;
import java.util.*;
public class atm {
	public static void main(String args[]) {
		int pin;
		int correct_pin;
		float balance;
		float amount;
		Scanner sc= new Scanner(System.in);
		pin=sc.nextInt();
		correct_pin=sc.nextInt();
		balance=sc.nextFloat();
		amount=sc.nextFloat();
		if(pin==correct_pin) {
			if(amount<=balance) {
				System.out.println("Collect Your Cash");
			}
			else {
				System.out.println("Balance is not sufficient for withdrawal");
			}
		}
		else {
			System.out.println("Incorrect pin");
		}
	}

}

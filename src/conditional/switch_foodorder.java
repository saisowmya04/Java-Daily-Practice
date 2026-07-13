package conditional;
import java.util.*;
public class switch_foodorder {

	public static void main(String[] args) {
		int n;
		
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		
		switch(n) {
		case 1: System.out.println("Pizza");
				System.out.println("Price = 200");
				break;
		case 2: System.out.println("Burger");
				System.out.println("Price = 120");
				break;
		case 3: System.out.println("Sandwich");
				System.out.println("Price = 250");
				break;
		case 4: System.out.println("Biryani");
				System.out.println("Price = 300");
				break;
		case 5: System.out.println("Coffee");
				System.out.println("Price = 30");
				break;
		default: System.out.println("Invalid Choice");
		}

	}

}

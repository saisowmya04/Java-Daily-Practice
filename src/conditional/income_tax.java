package conditional;
import java.util.*;
public class income_tax {

	public static void main(String[] args) {
		int income;
		Scanner sc=new Scanner(System.in);
		income=sc.nextInt();
		if(income<=400000) {
			System.out.println("No Tax");
		}
		else if(income>=400001 && income<=800000) {
			System.out.println("5%");
		}
		else if(income>=8000001 && income<=1200000) {
			System.out.println("10%");
		}
		else if(income>=1200001 && income<=2000000) {
			System.out.println("20%");
		}
		else if(income>2000000) {
			System.out.println("30%");
		}

	}

}

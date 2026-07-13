package loops_practice_problems;
import java.util.*;
public class largest_digit {

	public static void main(String[] args) {
		int n;
		int largest=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			
			int r=n%10;
			if(r>largest) {
				largest=r;
			}
			n/=10;
		}
		System.out.println(largest);
	}

}

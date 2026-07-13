package loops_practice_problems;
import java.util.*;
public class smallest_digit {

	public static void main(String[] args) {
		int n;
		int smallest=9;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			if(smallest>r) {
				smallest=r;
			}
			n/=10;
		}
		System.out.println(smallest);
	}

}

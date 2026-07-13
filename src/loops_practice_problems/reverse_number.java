package loops_practice_problems;
import java.util.*;
public class reverse_number {

	public static void main(String[] args) {
		int n;
		int rev=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			rev=(rev*10)+r;
			n=n/10;
		}
		System.out.println(rev);

	}

}

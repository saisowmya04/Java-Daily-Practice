package loops_practice_problems;
import java.util.*;
public class palindrome {

	public static void main(String[] args) {
		int n;
		int rev=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int tmp=n;
		while(n>0) {
			int r=n%10;
			rev=(rev*10)+r;
			n=n/10;
		}
		if(tmp==rev) {
			System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
	}

}

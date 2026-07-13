package loops_practice_problems;
import java.util.*;
public class prime_number {

	public static void main(String[] args) {
		int n;
		int count=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		for(int i=1;i<=n;i++) {
			if(n%i==0) {
				count++;
			}
		}
		if(count==2) {
			System.out.println("Prime Number");
		}
		else {
			System.out.println("Not a prime number");
		}
	}

}

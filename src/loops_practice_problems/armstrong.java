package loops_practice_problems;
import java.util.*;
public class armstrong {

	public static void main(String[] args) {
		int n;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int temp=n;
		while(n>0) {
			int r=n%10;
			sum=sum+(r*r*r);
			n/=10;
		}
		if(sum==temp) {
			System.out.println("Armstrong Number");
		}
		else {
			System.out.println("Not Armstrong Number");
		}
	}

}

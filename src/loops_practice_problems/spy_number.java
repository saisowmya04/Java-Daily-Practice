package loops_practice_problems;
import java.util.*;
public class spy_number {

	public static void main(String[] args) {
		int n;
		int sum=0;
		int prod=1;
		//int temp=n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			sum=sum+r;
			prod=prod*r;
			n/=10;
		}
		if(sum==prod) {
			System.out.println("Yes it is a spy number");
		}
		else {
			System.out.println("No is not a spy number");
		}
		
	}

}

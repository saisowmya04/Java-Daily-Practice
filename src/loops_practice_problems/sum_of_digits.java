package loops_practice_problems;

import java.util.Scanner;

public class sum_of_digits {

	public static void main(String[] args) {
		int n;
		int sum=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			sum=sum+r;
			n/=10;
		}
		System.out.println(sum);

	}

}

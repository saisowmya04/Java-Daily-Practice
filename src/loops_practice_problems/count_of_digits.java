package loops_practice_problems;
import java.util.*;
public class count_of_digits {

	public static void main(String[] args) {
		int n;
		int count=0;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			count+=1;
			n/=10;
		}
		System.out.println(count);
	}

}

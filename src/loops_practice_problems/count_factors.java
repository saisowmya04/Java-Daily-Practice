package loops_practice_problems;
import java.util.*;
public class count_factors {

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
		System.out.println(count);
		
	}

}

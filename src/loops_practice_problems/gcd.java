package loops_practice_problems;
import java.util.*;
public class gcd {

	public static void main(String[] args) {
		int n1,n2;
		int gcd=1;
		Scanner sc=new Scanner(System.in);
		n1=sc.nextInt();
		n2=sc.nextInt();
		for(int i=1;i<=n1 && i<=n2;i++) {
			if(n1%i==0 && n2%i==0) {
				gcd=i;
			}
		}
		System.out.println(gcd);
	}

}

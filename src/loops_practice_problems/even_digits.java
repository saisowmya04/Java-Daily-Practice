package loops_practice_problems;
import java.util.*;
public class even_digits {

	public static void main(String[] args) {
		int n;
		String res=" ";
		Scanner sc= new Scanner(System.in);
		n=sc.nextInt();
		while(n>0) {
			int r=n%10;
			if(r%2==0) {
				res=r+","+res;
			}
			n/=10;
		}
		System.out.print(res);
	}

}

package loops_practice_problems;
import java.util.*;
public class multiplication_table {

	public static void main(String[] args) {
		int n;
		Scanner sc= new Scanner(System.in);
		n=sc.nextInt();
		for(int i=1;i<=10;i++) {
			System.out.println(n+" * "+i+" = "+ (n*i));
		}

	}

}

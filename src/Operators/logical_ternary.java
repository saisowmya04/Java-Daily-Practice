package Operators;
import java.util.*;
public class logical_ternary {

	public static void main(String[] args) {
		int age;
		Scanner sc=new Scanner(System.in);
		age=sc.nextInt();
		String res=(age>18)?"Eligible":"Not Eligible";
		System.out.println(res);
        
	}

}

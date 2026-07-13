package conditional;

import java.util.*;

public class negative_number {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			n=sc.nextInt();
			if(n<0) {
				break;
			}
			System.out.println(n);
		}
		System.out.println("Program Ended");

	}

}

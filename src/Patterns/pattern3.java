package Patterns;

import java.util.Scanner;

public class pattern3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int star=1;
		int space=n-star;
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=space;j++) {
				System.out.print(" ");
			}
			
			//to print star
			for(int k=1;k<=star;k++) {
				System.out.print("*");
			}
			star++;
			space--;
			System.out.println();
		}
	}

}

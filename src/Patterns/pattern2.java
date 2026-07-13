package Patterns;
import java.util.*;
public class pattern2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		
		int star=n;
		int space=0;
		for(int i=1;i<=n;i++) {
			// to print stars
			for(int j=1;j<=star;j++) {
				System.out.print("*");
			}
			
			//to print spaces
			for(int k=1;k<=space;k++) {
				System.out.print(" ");
			}
			star--;
			space++;
			System.out.println();
		}

	}

}

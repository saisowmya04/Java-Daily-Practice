package array_problems;
import java.util.*;
public class Second_Max {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		//to read array elements
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
			
		}
		
		//to print second max
		int max=arr[0];
		int smax=arr[1];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				smax=max;
				max=arr[i];
			}
			else if(arr[i]>smax && max>arr[i]) {
				smax=arr[i];
			}
		}
		System.out.println(smax);
		
	}

}

package array_problems;
import java.util.*;
public class Second_min {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		
		//to read elements in array
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		//to print smin
		int min=arr[0];
		int smin=arr[1];
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<min) {
				smin=min;
				min=arr[i];
			}
			else if(arr[i]<smin && min<arr[i]) {
				smin=arr[i];
			}
		}
		System.out.println(smin);
	}

}

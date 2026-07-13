package array_problems;
import java.util.*;
public class Sorting {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		
		//to read elements
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		//to sort elements
		for(int i=0;i<arr.length;i++) {
			for(int j=i+1;j<arr.length;j++) {
				if(arr[i]>arr[j]) {
					int temp=arr[i];
					arr[i]=arr[j];
					arr[j]=temp;
				}
			}
		}
		
		//to print elements
		/*
		 * for(int i=0;i<arr.length;i++) { System.out.print(arr[i]+" "); }
		 */
		
		//to print all array elements
		for(int i:arr) {
			System.out.print(i+" ");
		}
		
	}

}

//wap to print repeating elements in an array

package array_problems;
import java.util.*;
public class Repeating_elements {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		
		//to read elements in an array
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		//to print elements in an array
		for(int i=0;i<arr.length;i++) {
			boolean repeating=false;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j] && i!=j) {
					repeating=true;
					break;
				}
			}
			if(repeating==true) {
				System.out.print(arr[i]+" ");
			}
			
		}
	}

}

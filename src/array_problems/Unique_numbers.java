//wap to print unique element in array

package array_problems;
import java.util.*;
public class Unique_numbers {

	public static void main(String[] args) {
		int n;
		Scanner sc=new Scanner(System.in);
		n=sc.nextInt();
		int arr[]=new int[n];
		
		//to read elements in array
		for(int i=0;i<arr.length;i++) {
			arr[i]=sc.nextInt();
		}
		
		// to print unique elements
		for(int i=0;i<arr.length;i++) {
			int count=1;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j] && i!=j) {
					count++;
				}
			}
			if(count==1) {
				System.out.print(arr[i]+" ");
			}
			
		}
	}

}


//2nd method

/*
 * for(int i=0;i<arr.length;i++) { boolean nrepeating=true; for(int
 * j=0;j<arr.length;j++) { if(arr[i]==arr[j] && i!=j) { nrepeating=false; break;}
 * 
 * } if(nrepeating==true) { System.out.println(nrepeating); } }
 */
package Arrays;
import java.util.*;
public class Jagged_array {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter number of rows");
		int n=sc.nextInt();
		int arr[][]=new int[n][];
		
		//to read values
		for(int i=0;i<n;i++) {
			System.out.println("Enter "+i+"cols: ");
			int col=sc.nextInt();
			arr[i]=new int[col];
			for(int j=0;j<arr[i].length;j++) {
				System.out.println("Enter value"+i+""+j);
				arr[i][j]=sc.nextInt();
			}
		}
		
		//to print values
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[i].length;j++) {
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
	}

}

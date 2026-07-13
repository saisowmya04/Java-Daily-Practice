package Patterns;

public class pattern6 {

	public static void main(String[] args) {
		int n=5;
		int star=1;
		
		
		for(int i=1;i<=n;i++) {
			
			for(int k=1;k<i;k++) {
				System.out.print(" ");
			}
			
			//to print star
			for(int j=1;j<=(2*(n-i)+1);j++) {
				System.out.print("*");
			}
			
			
			star++;
			
			System.out.println();
		}
	}

}

//reverse pattern of pattern5

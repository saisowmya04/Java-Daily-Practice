package Patterns;

public class pattern8 {

	public static void main(String[] args) {
		int n=5;
		int star=1;
		
		//first triangle
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=star;j++) {
				System.out.print("*");
			}
			
			star++;
			System.out.println();
			
		}
		
		//reverse triangle
		for(int i=1;i<=n;i++) {
			// to print stars
			for(int k=2;k<=star-1;k++) {
				System.out.print("*");
			}
			star--;
			System.out.println();
		}
		
	}

}

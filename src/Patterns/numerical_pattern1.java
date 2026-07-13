package Patterns;

public class numerical_pattern1 {

	public static void main(String[] args) {
		int n=5;
		int val=1;
		
		//for row iteration
		for(int i=1;i<=n;i++) {
			for(int j=1;j<=val;j++) {
				System.out.print(j);
			}
			System.out.println();
			val++;
		}
	}

}

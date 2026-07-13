package loops_practice_problems;

public class perfect_number {

	public static void main(String[] args) {
		int n=8;
		int sum=0;
		
		int i=1;
		while(i<n) {
			if(n%i==0) {
				sum=sum+i;
			}
			i++;
		}
		if(sum==n) {
			System.out.println("Yes, "+n+" is a perfect number");
		}
		else {
			System.out.println("No, "+n+" is not a perfect number");
		}
			
		
	}

}

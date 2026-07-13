package loops_practice_problems;

public class strong_number {

	public static void main(String[] args) {
		int n=132;
		int sum=0;
		int temp=n;
		
		while(n>0) {
			int r=n%10;
			int fact=1;
			for(int i=1;i<=r;i++) {
				fact=fact*i;
						
			}
			sum=sum+fact;
			n/=10;
			
		}
		if(sum==temp) {
			System.out.println("Yes, "+temp+" is a strong number");
		}
		else {
			System.out.println("No, "+temp+" is not a strong number");
		}
	}

}

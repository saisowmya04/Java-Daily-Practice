package loops_practice_problems;

public class neon_number {

	public static void main(String[] args) {
		int n=1000;
		int sum=0;
		int res=n*n;
		while(res>0) {
			int r=res%10;
			sum=sum+r;
			res/=10;
		}
		if(sum==n) {
			System.out.println("Yes, "+n+" is a neon number");
		}
		else {
			System.out.println("No, "+n+" is not a neon number");
		}
	}

}

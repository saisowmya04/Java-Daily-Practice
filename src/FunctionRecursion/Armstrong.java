//Day-24 Function Recursion or Method Recursion

package FunctionRecursion;

public class Armstrong {

	static int armstrong(int n) {
		
		if(n==0) {
			return 0;
		}
		return (((n%10)*(n%10)*(n%10))+armstrong(n/10));
	}
	public static void main(String[] args) {
		int n=159;
		int res=armstrong(n);
		System.out.println(res);
		
		
		int temp=n;
		if(temp==res) {
			System.out.println("Armstrong Number");
		}
		else {
			System.out.println("Not Armstrong number");
		}
		
	}

}

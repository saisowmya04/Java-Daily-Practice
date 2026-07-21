//Day-24 Function Recursion or Method Recursion
package FunctionRecursion;

public class Reverse {
	
	static int reverse(int n,int rev) {
		if(n==0) {
			return rev;
		}
		return reverse(n/10,rev*10+(n%10));
	}

	public static void main(String[] args) {
		int res=reverse(123,0);
		System.out.println(res);
	}

}

//Day-24 Function Recursion or Method Recursion
package FunctionRecursion;

public class Sum {

	static int sum(int n) {
		
		if(n==0) {
			return 0;
		}
		return n%10+sum(n/10);
	}
	public static void main(String[] args) {
		int res=sum(678);
		System.out.println(res);
	}

}

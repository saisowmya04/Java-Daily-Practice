//Day-24 Function Recursion or Method Recursion
package FunctionRecursion;

public class Factorial {

	
	
	/*
	 * int fact(int n) { //in methods access modifier is not necessary. its ur wish
	 * if(n==0 || n==1) { return 1; } return n*fact(n-1); } public static void
	 * main(String[] args) { Factorial f=new Factorial(); int res=f.fact(5);
	 * System.out.println(res); }
	 */

	static int fact(int n) {
		if(n==0 || n==1) {
			return 1;
		}
		return n*fact(n-1);
	}
	public static void main(String args[]) {
		int res=fact(6);
		System.out.println(res);
	}
}

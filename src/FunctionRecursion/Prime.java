package FunctionRecursion;

public class Prime {

	static boolean prime(int n,int divn) {
		if(n==divn) {
			return true;
		}
		if(n%divn==0) {
			return false;
		}
		return prime(n,divn+1);
		
	}
	public static void main(String[] args) {
		boolean res=prime(997,2);
		if(res==true) {
			System.out.println("Prime Number");
		}
		else {
			System.out.println("Not Prime Number");
		}
		
	}

}

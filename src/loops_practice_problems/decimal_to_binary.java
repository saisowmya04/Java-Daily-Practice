package loops_practice_problems;

public class decimal_to_binary {

	public static void main(String[] args) {
		int n=14;
		String res="";
		while(n!=0) {
			int r=n%2;
			res=r+res;
			n/=2;
		}
		System.out.println(res);
	}

}

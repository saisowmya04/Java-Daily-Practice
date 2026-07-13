package loops_practice_problems;

public class odd_digits {

	public static void main(String[] args) {
		int n=124679;
		String res=" ";
		while(n>0) {
			int r=n%10;
			if(r%2!=0) {
				res=r+","+res;
			}
			n/=10;
		}
		System.out.println(res);
	}

}

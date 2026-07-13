package loops_practice_problems;

public class fibonacci_series {

	public static void main(String[] args) {
		int n=7;
		int first=0;
		int second=1;
		int third;
		while(n>0) {
			third=first+second;
			second=first;
			third=second;
		}

	}

}

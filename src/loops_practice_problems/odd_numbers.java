package loops_practice_problems;

public class odd_numbers {

	public static void main(String[] args) {
		/*
		 * for(int i=1;i<=50;i++) { if(i%2!=0) { System.out.println(i); } i++; }
		 */
		int i=1;
		while(i<=50) {
			if(i%2!=0) {
				System.out.println(i);
			}
			i++;
		}
	}

}

package loops_practice_problems;

public class even_numbers {

	public static void main(String[] args) {
		int i=1;
		
		/*
		 * for(int i=1;i<=50;i++) { if(i%2==0) { System.out.println(i); } }
		 */
		while(i<=50) {
			if(i%2==0) {
				System.out.println(i);
			}
			i++;
		}

	}

}

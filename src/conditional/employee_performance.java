package conditional;
import java.util.*;
public class employee_performance {

	
	public static void main(String[] args) {
		int score;
		Scanner sc= new Scanner(System.in);
		score=sc.nextInt();
		if(score>=90 && score<=100) {
			System.out.println("Outstanding");
		}
		else if(score>=80 && score<=89) {
			System.out.println("Excellent");
		}
		else if(score>=70 && score<=79) {
			System.out.println("Good");
		}
		else if(score>=60 && score<=69) {
			System.out.println("Average");
		}
		else {
			System.out.println("Needs Improvement");
		}

	}

}

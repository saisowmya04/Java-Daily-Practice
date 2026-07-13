package conditional;
import java.util.*;
public class college {

	public static void main(String[] args) {
		int rank;
		float percentage;
		int age;
		Scanner sc=new Scanner(System.in);
		rank=sc.nextInt();
		percentage=sc.nextInt();
		age=sc.nextInt();
		if(rank<=1000 && percentage>=75) {
			if(age>=17) {
				System.out.println("Admission Confirmed");
			}
			else {
				System.out.println("age is not sufficient for admission");
			}
		}
		else {
			System.out.println("No Admission");
		}

	}

}

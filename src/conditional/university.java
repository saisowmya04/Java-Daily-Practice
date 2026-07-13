package conditional;
import java.util.*;
public class university {

	public static void main(String[] args) {
		float cgpa;
		int attendence;
		float income;
		Scanner sc=new Scanner(System.in);
		cgpa=sc.nextFloat();
		attendence=sc.nextInt();
		income=sc.nextFloat();
		if(cgpa>=8.5 && attendence>=85 && income<300000) {
			System.out.println("Eligible for Scholarship");
		}
		else {
			System.out.println("Not eligible for scholarship");
		}

	}

}

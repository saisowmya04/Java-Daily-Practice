package conditional;
import java.util.*;
public class campus {

	public static void main(String[] args) {
		float cgpa;
		int backlogs;
		int cscore;
		int ascore;
		Scanner sc=new Scanner(System.in);
		cgpa=sc.nextFloat();
		backlogs=sc.nextInt();
		cscore=sc.nextInt();
		ascore=sc.nextInt();
		if(backlogs>0) {
			System.out.println("Not Eligible");
		}
		else if(backlogs==0 && cgpa>60 && cscore>75 && ascore>75) {
			System.out.println("Eligible for placement");
		}
		else {
			System.out.println("Eligible for Written Test Only");
		}

	}

}


//not correct execution

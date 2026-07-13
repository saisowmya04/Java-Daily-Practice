package conditional;
import java.util.*;
public class switch_grade {

	public static void main(String[] args) {
		String s;
		Scanner sc= new Scanner(System.in);
		s=sc.nextLine();
		switch(s) {
		case "A": System.out.println("Excellent");
				  break;
		case "B": System.out.println("Very Good");
				  break;
		case "C": System.out.println("Good");
				  break;
		case "D": System.out.println("Needs Improvement");
				  break;
		case "F": System.out.println("Failed");
				  break;
		default: System.out.println("Invalid Grade");
		}

	}

}

package conditional;
import java.util.*;

public class hospital {

	public static void main(String[] args) {
		int age;
		int temp;
		int oxygen;
		Scanner sc=new Scanner(System.in);
		age=sc.nextInt();
		temp=sc.nextInt();
		oxygen=sc.nextInt();
		if(oxygen<90) {
			System.out.println("Emergency");
		}
		else if(temp>102 && age>60) {
			System.out.println("High Priority");
		}
		else {
			System.out.println("Normal Priority");
		}

	}

}

package Random_Class;
import java.util.Random;
public class Random1 {

	public static void main(String[] args) {
		Random rm=new Random();
		int val=rm.nextInt();
		boolean val1=rm.nextBoolean();
		double val2=rm.nextDouble();
		float val3=rm.nextFloat();
		System.out.println(val);
		System.out.println(val1);
		System.out.println(val2);
		System.out.println(val3);
	}

}

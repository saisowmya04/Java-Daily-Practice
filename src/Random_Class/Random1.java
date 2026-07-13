package Random_Class;
import java.util.Random;
public class Random1 {

	public static void main(String[] args) {
		Random rm=new Random();
		int val=rm.nextInt(100);
		System.out.println(val);
	}

}

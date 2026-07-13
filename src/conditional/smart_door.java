package conditional;
import java.util.*;
public class smart_door {

	public static void main(String[] args) {
		boolean fingerprint;
		boolean face_recog;
		int pin;
		Scanner sc=new Scanner(System.in);
		fingerprint=sc.nextBoolean();
		face_recog=sc.nextBoolean();
		pin=sc.nextInt();
		if(fingerprint==true && face_recog==true) {
			System.out.println("Open the door");
		}
		else {
			System.out.println("Incorrect Credentials");
		}

	}

}

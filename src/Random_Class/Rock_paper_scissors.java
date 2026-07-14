package Random_Class;
import java.util.*;
import java.util.Random;
public class Rock_paper_scissors {

	public static void main(String[] args) {
		String arr[]= {"Rock","Paper","Scissors"};
		int uscore=0;
		int cscore=0;
		int uch;
		Scanner sc=new Scanner(System.in);
		uch=sc.nextInt();
		System.out.println("Enter user choice: "+uch);
		Random rm=new Random();
		int cch=rm.nextInt(3);
		
		System.out.println("Enter computer choice: "+cch);
		if((uch<0 || uch>2) || (cch<0 || cch>2)) {
			System.out.println("Invalid Choice");
			
		}
		else if((uch==0 && cch==0) || (uch==1 && cch==1) || (uch==2 && cch==2)) {
			System.out.println("Tie");
		
		}
	
		else if((uch==0 && cch==2) || (uch==1 && cch==0) || (uch==2 && cch==1)) {
			System.out.println("You Win!");
			uscore++;
		}
		else if((uch==2 && cch==0) || (uch==0 && cch==1) || (uch==1 && cch==2)) {
			System.out.println("Computer Won!");
			cscore++;
			
		}
		System.out.println("\n========SCORE========");
		System.out.println("Player Wins: "+uscore);
		System.out.println("Computer Wins: "+cscore);
		
		
		
	}
	

}

package Operators;
import java.util.*;
public class student {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int marks;
		int attendence;
		Scanner sc=new Scanner(System.in);
		marks=sc.nextInt();
		attendence=sc.nextInt();
		String res=(marks>=35 && attendence>75)?"Pass":"Fail";
		System.out.println(res);
	}

}

//replacing substrings
package Strings;

import java.util.Scanner;

public class Replacing {

	String s;
	public void replacing(String s) {
		System.out.println("The old string is: "+s);
		String res=s.replaceAll("java", "core java");
		System.out.println("The new string is: "+res);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Replacing r=new Replacing();
		r.replacing(s);
		
	}

}

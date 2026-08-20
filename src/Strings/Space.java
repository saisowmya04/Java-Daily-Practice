//removing spaces between strings
package Strings;

import java.util.Scanner;

public class Space {

	String s;
	String res="";
	public void space(String s) {
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch!=' ') {
				res=res+ch;
			}
		}
		System.out.println(res);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Space s1=new Space();
		s1.space(s);
	}

}

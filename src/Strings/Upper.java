//remove capital letters
package Strings;
import java.util.Scanner;
public class Upper {

	String s;
	String res="";
	public void upper(String s) {
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!(ch>='A' && ch<='Z')) {
				res=res+ch;
			}
		}
		System.out.println(res);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Upper u=new Upper();
		u.upper(s);
		
	}

}

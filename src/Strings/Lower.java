//remove lower case letters
package Strings;
import java.util.Scanner;
public class Lower {
	
	String s;
	String res="";
	public void lower(String s) {
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(!(ch>='a' && ch<='z')) {
				res=res+ch;
			}
		}
		System.out.println(res);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Lower l=new Lower();
		l.lower(s);
	}

}

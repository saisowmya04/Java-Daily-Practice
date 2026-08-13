//printing unique characters in given strings
package Strings;
import java.util.*;
public class UniqueCharacters {
	
	String s;
	String res="";
	public void unique(String s) {
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(res.indexOf(ch)==-1) {
				res=res+ch;
			}
		}
		System.out.println(res);
	}

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		UniqueCharacters uc=new UniqueCharacters();
		String s=sc.nextLine();
		uc.unique(s);
		
	}

}

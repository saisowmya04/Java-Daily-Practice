//counting words in string
package Strings;
import java.util.*;
public class CountWords {

	
	public void count(String s) {
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch==' ') {
				count++;
			}
		}
		System.out.println(count+1);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		CountWords cw=new CountWords();
		cw.count(s);
	}

}

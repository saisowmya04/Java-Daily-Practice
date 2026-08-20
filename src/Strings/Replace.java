//replace characters in string
package Strings;
import java.util.Scanner;
public class Replace {
	
	String s;
	public void replace1(String s) {
		String res=s.replace('e', 'a');
		System.out.println(res);
		
	}
	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		String s=sc.nextLine();
		Replace r1=new Replace();
		r1.replace1(s);
		
	}

}

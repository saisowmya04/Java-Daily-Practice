package conditional;
import java.util.*;
public class continue_vowels {
	public static void main(String args[]) {
		String s;
		int index=0;
		Scanner sc=new Scanner(System.in);
		s=sc.next();
		while(index<s.length()) {
			char ch=s.charAt(index);
			if(ch!='a' && ch!='A' &&
			   ch!='e' && ch!='E' &&
			   ch!='i' && ch!='I' &&
			   ch!='o' && ch!='O' &&
			   ch!='u' && ch!='U') {
				System.out.print(ch);
			}
			index++;
			
		}
		System.out.println();
	}
}

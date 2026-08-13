//palindrome or not
package Strings;

public class Palindrome {
	
	String s1="";
	
	public void palindrome(String s) {
		String tmp=s.toLowerCase();
		for(int i=tmp.length()-1;i>=0;i--) {
			char ch=tmp.charAt(i);
			s1=s1+ch;
			
		}
		if(tmp.equals(s1)) {
			System.out.println(s+" is a Palindrome");
		}
		else {
			System.out.println(s+" is not a Palidrome");
		}
	}

	public static void main(String[] args) {
		Palindrome p=new Palindrome();
		//p.palindrome("Dad");
		//p.palindrome("Mom");
		//p.palindrome("Madam");
		p.palindrome("Brother");
		
	}

}

//reverse string
package Strings;

public class ReverseProgram {
	
	
	String s1="";
	public void rProgram(String s) {
		for(int i=s.length()-1;i>=0;i--) {
			char ch=s.charAt(i);
			s1=s1+ch;
			
		}
		System.out.println(s1);
	}

	public static void main(String[] args) {
		ReverseProgram rp=new ReverseProgram();
		rp.rProgram("javadev");
		
	}

}

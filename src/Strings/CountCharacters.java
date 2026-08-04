//counting characters
package Strings;

public class CountCharacters {
	
	String s;
	public void countch(String s) {
		int count=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='e' || ch=='E') {
				count++;
			}
		}
		System.out.println(count);
	}

	public static void main(String[] args) {
		CountCharacters cc=new CountCharacters();
		cc.countch("javaEEdeve");
		
	}

}

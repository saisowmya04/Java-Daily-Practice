package Strings;

public class Even{
	public static void main(String args[]) {
		String s="Java is a object oriented programming language";
		
		String[] words=s.split(" ");
		for(int i=0;i<words.length;i++) {
			if((i+1)%2==0) {
				System.out.print(words[i]+" ");
			}
		}
	}
}
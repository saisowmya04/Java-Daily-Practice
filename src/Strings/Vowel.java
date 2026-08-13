//finding vowel in a string
package Strings;

public class Vowel {
	
	String s;
	
	//method 
	
	public static void countVowel(String s) {
		int count=0;
		s=s.toLowerCase();
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u') {
				count++;
			}
		}
		System.out.println(count);
	}

	public static void main(String[] args) {
		Vowel.countVowel("MangamuriSaisowmya");// we need not create object for static method(countVowel) in static method(main method), directly we can call through class name.
	}

}

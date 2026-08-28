//count of characters in a given string
package Maps;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class CountCharacter {

	String s;
	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		String s=sc.next();
		
		Map<Character,Integer> hmap=new LinkedHashMap<>();
		
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(hmap.containsKey(ch)) {
				hmap.put(ch, hmap.get(ch)+1); //to get each character value we use get() method 
				
			}
			else {
				hmap.put(ch, 1);
			}
		}
		System.out.println(hmap);
		
		//print duplicate keys
		System.out.println();
		System.out.println("Duplicate keys");
		for(Character key:hmap.keySet()) {
			if(hmap.get(key)>1) {
				
				System.out.println(key+" : "+hmap.get(key));
				
			}
		}
		
		//to print non duplicate keys
		System.out.println();
		System.out.println("Non duplicate keys");
		for(Character key:hmap.keySet()) {
			if(hmap.get(key)==1) {
				
				System.out.println(key+" : "+hmap.get(key));
			}
		}
	}

}

//insert 5 student names and their marks, retrieve marks of a specific student
package Maps;

import java.util.LinkedHashMap;
import java.util.Map;

public class AddRetrieve {

	public static void main(String[] args) {
		
		Map<String,Integer> hmap=new LinkedHashMap<>();
		
		hmap.put("Rani", 92);
		hmap.put("Ramesh", 77);
		hmap.put("Ganesh", 88);
		hmap.put("Pooja", 80);
		hmap.put("Somu", 67);
		
		System.out.println("The stored data in hashmap is");
		System.out.println(hmap);
		
		//to retrieve marks of a specific student
		System.out.println();
		System.out.println("The marks obtained: "+hmap.get("Pooja"));
		System.out.println("The marks obtained: "+hmap.get("Roja"));
	}

}

//checks if a given key exists in the map, check if a certain value exists
package Maps;

import java.util.HashMap;
import java.util.Map;

public class KeyValue {

	public static void main(String[] args) {
		
		Map<Integer,String> hmap=new HashMap<>();
		
		hmap.put(101, "Somesh");
		hmap.put(102, "Rajesh");
		hmap.put(103, "Yashwanthi");
		hmap.put(104, "Lilly");
		hmap.put(105, "Sweety");
		
		System.out.println("The data in hashmap");
		System.out.println(hmap);
		System.out.println();
		System.out.println(hmap.containsKey(102));
		System.out.println(hmap.containsKey(110));
		System.out.println(hmap.containsValue("Sweety"));
		System.out.println(hmap.containsValue("Rupa"));
	}

}

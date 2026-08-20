//to count each word
package Maps;

import java.util.HashMap;
import java.util.Map;

public class CountWord {

	public static void main(String[] args) {
		String s="hello world hello java world";
		String arr[]=s.split(" ");
		
		Map<String,Integer> hmap=new HashMap<>();
		
		for(int i=0;i<arr.length;i++) {
			if(hmap.containsKey(arr[i])) {
				hmap.put(arr[i], hmap.get(arr[i])+1);
			}
			else {
				hmap.put(arr[i],1);
			}
		}
		System.out.println(hmap);
		
	}

}

//anagram pairs
package Maps;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramPair {

	public static void main(String[] args) {
		
		Map<String,List<String>> map=new HashMap<>();
		String arr[]= {"eat","ate","tea","tan","nat","bat"};
		for(int i=0;i<arr.length;i++) {
			String str=arr[i];
			char ch[]=str.toCharArray();
			Arrays.sort(ch);
			String s1=new String(ch);
			if(map.containsKey(s1)) {
				map.get(s1).add(str);
			}else {
				ArrayList al=new ArrayList();
				al.add(str);
				map.put(s1,al);
			}
		}
		System.out.println(map);
	}

}

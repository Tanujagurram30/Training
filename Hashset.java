package set;

import java.util.*;
import java.util.Set;

public class Hashset {

	public static void main(String[] args) {
		Set<Integer> set = new HashSet<>();
		Arrays.asList(101,204,320,450,875);
		System.out.println(set.contains(875));

		// Instantiate an object of HashSet
        HashSet<Integer> hs = new HashSet<>();

      	// Adding elements 
        hs.add(1);
        hs.add(2);
        hs.add(1);

        System.out.println("HashSet Size: " + hs.size());
        System.out.println("Elements in HashSet: " + hs);
        
        List<Integer> list = new ArrayList<>();
        list.add(12);
        list.add(19);
        list.add(45);
        list.add(86);
        System.out.println("List Size: " + list.size());
        System.out.println("Elements in List: " + list);
        int[]  nums = {1,2,1,3,2,1};
        Map<Integer,Integer> map = new HashMap<>();
        for(int num:nums) {
        	if(map.containsKey(num)) {
        		map.put(num, map.get(num) + 1);
        	}else {
        		map.put(num ,  1);
        	}
        }
        System.out.println(map);
        	}
	

}

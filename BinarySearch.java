package com.searching;

public class BinarySearch {

	    public static void main(String[] args) {
			//binary search(only for sorted array)
			int[] arr1 = {2,3,5,8,12,15,17};
			int target1 = 15;
		int low = 0, high = arr1.length - 1;
			
			
			while(low <= high) {
				int mid = low + (high - low) / 2;
				if(arr[mid] == target1) {
					index = mid;
					break;
			}
				else if (arr[mid] <target)
					low = mid +1;
				else 
					high = mid -1;
			}
			
			System.out.println(index != -1? " Found at index " + index : "not found");
	    }
}

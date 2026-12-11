package com.Array;

import java.util.Arrays;

public class ArrayOperations {

	public static void main(String[] args) {
	
		//insertion
		int[] arr1 = {10,20,30,40,50};
		int position = 2;
		int value = 25;
		
		int[] newarr1 = new int[arr1.length + 1];
		
		for(int i = 0;i<position;i++) {
			newarr1[i] = arr1[i];
		}
		newarr1[position] = value;
		 for(int i = position;i<arr1.length;i++) {
			 newarr1[i + 1] = arr1[i];
			
		 }
		 System.out.println(Arrays.toString(newarr1));
		 
	//deletion	 
		 int[] arr2 = {10,23,45,12};
		 int pos = 2;
		 int[] newarr2 = new int[arr2.length - 1];
		 
		 for(int i = 0;i<pos;i++) {
				newarr2[i] = arr2[i];
			}
		 for(int i = pos;i<arr2.length-1;i++) {
			 newarr2[i  ] = arr1[i +1 ];
			
		 }
		 System.out.println(Arrays.toString(newarr2));
		 
		 //left rotation
		 int[] arr3 = {12,23,34,45,56};
		 int first = arr3[0];
		 
		 for(int i = 0 ;i<arr3.length-1;i++) {
			 arr3[i] = arr3[i + 1];
		 }
		 arr3[arr3.length - 1] = first;
		 System.out.println(Arrays.toString(arr3));
		 
		 //right rotation
		 int[] arr4 = {10,24,64,17,78};
		 int last = arr4[arr4.length - 1];
		 for(int i = arr4.length - 1;i > 0;i--) {
			 arr4[i ] = arr4[i - 1];
		 }
		 arr4[0] = last;
		 System.out.println(Arrays.toString(arr4)); 
		 
		 //zeros to end 
		  
		 int[] arr5 = {0,10,0,20,30 };
		 int index = 0;    
		 //index helps to traverse in an array
		 for(int i = 0; i< arr5.length;i++) {
		 if( arr5[i] != 0) {  //index is for storing and i for pointing 
			 arr5[index] = arr5[i];
			 index++;
	         }
		}
		 while (index < arr5.length) { 
			 arr5[index] = 0;
			index++; 
		 }
		 System.out.println(Arrays.toString(arr5)); 
		//zeros to the front
		 int[] arr6 = {0,40,0,20,30 };
		 int ind = arr6.length-1;    
		 //index helps to traverse in an array
		 for(int i = arr6.length-1; i >0 ;i--) {
			 
		 if( arr6[i] != 0) {  //index is for storing and i for pointing 
			 arr6[ind] = arr6[i];
			 ind--;
	         }
		}
		 while (ind > 0) { 
			 arr6[ind] = 0;
			ind--; 
		 }
		 System.out.println(Arrays.toString(arr6)); 
	
	//missing value
		 int[] arr7 = {22,23,25,26};
		 
		 int n = 26;
		 int m = 21;
		 int sum = 0;
		 int sum1 = m*(m+1) / 2;
		 int total = n*(n+1) / 2;
		 
		
		 
		  
		 for(int i = 0; i< arr7.length; i++) {
			 sum = sum + arr7[i];
			 
		 }
	
	int missing = total - sum - sum1;
	System.out.println(missing); 

	//missing number using arthmatic progression
	int[] arr8 = {23,24,26,27};
	
	int x = arr8[0];
	int y = arr8[arr8.length - 1];
	int miss = (x + y) / 2;
	System.out.println(miss);
	
	//missing number using another method
	int[] arr9 = {12,13,15,16};
    int sum3 = 0;
    int bill =0;
    int kill = 0;
	for(int i = 0; i < arr9.length;i++) {
		sum3 = sum3 + arr9[i];
	}
	
	for(int j = 12; j < 17; j++) {
		bill = bill + j;
	}
	
	 kill = bill - sum3 ;
	 System.out.println(kill);
	
	
	
	//pair sum
	int[] arr10 = {2,3,4,5,6};
	int target = 11;
	
	for(int i=0;i<arr10.length;i++) { 
		
		for(int j = i+1;j<arr10.length;j++) {
			if(arr10[i] + arr10[j] == target) {
			System.out.println(arr10[i] +"  "+ arr10[j]);
		}
			
	}
	
	}
	//merge arrays 
	int[] arr1a = {1,2,3};
	int[] arr1b = {4,5,6};
	
	int[] merged = new int[arr1a.length + arr1b.length];
	
	for(int i = 0;i<arr1a.length;i++) {
		merged[i] = arr1a[i];
	}
	for(int i = 0; i < arr1b.length;i++) {
		merged[arr1a.length + i] = arr1b[i];
	}
	
	System.out.println(Arrays.toString(merged));
	
	//remove duplicates from sorted array
	int[] arr2a = {1,1,2,2,3 };
	int UniqueIndex = 1;
	
	for(int i = 1;i< arr2a.length;i++) {
		if(arr2a[i] != arr2a[i-1]) {
		arr2a[UniqueIndex] = arr2a[i];
		UniqueIndex++;
	}
	}
	System.out.print("Removing duplicates: ");
	for(int i = 0;i<UniqueIndex;i++) {
		System.out.print(arr2a[i] + " ");
	}
	System.out.println();
	}
}
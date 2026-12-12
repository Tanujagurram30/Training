public class LinearSearch {

	    public static void main(String[] args) {
	        int[] arr = {23, 24, 35, 75, 87, 90};
	        int target = 87;
	        int index = -1;

	        for (int i = 0; i < arr.length; i++) {
	            if (arr[i] == target) {
	                index = i;
	                break;
	            }
	        }

	        System.out.println(index != -1 ?
	            "found at index " + index : "not found");
	  }
}

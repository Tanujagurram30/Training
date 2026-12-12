package rotations;
import java.util.Arrays;

public class Rotations {

	public static void main(String[] args) {
	 //2 positions right 
int[] arr4 = {11, 24, 64, 17, 78};
		 int last1 = arr4[arr4.length - 1];
		 int last2 = arr4[arr4.length - 2];

		 for(int i = arr4.length - 1; i >= 2; i--) {
		     arr4[i] = arr4[i - 2];
		 }

		 arr4[0] = last2;
		 arr4[1] = last1;

		 System.out.println(Arrays.toString(arr4));
  }
 } 

package qSpiders;
import java.util.*;
//Reversing an Array with O(1) Space Complexity
public class ReverseArray {
	public static int[] Reverse(int[] arr){
		int i = 0;
		int j = arr.length-1;
		while(i<j){
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
		return arr;
	}
	
	public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};
		System.out.println(Arrays.toString(Reverse(arr)));
	}

}

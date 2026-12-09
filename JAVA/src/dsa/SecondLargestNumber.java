package dsa;

public class SecondLargestNumber {
	public static int secondLargestNumber(int[] nums) {
		int largest = nums[0];
		int slargest = 0;
		for(int i = 1; i < nums.length ; i++) {
			if(nums[i] > largest ) {
				slargest = largest;
				largest = nums[i];
				
			}
			else if(nums[i] < largest && nums[i] > slargest) {
				slargest = nums[i];
			}
			
		}
		return slargest;
	}
	
	public static void main(String[] args) {
		int[] arr = { 1 , 7, 7, 7, 7 ,7};
		System.out.println(secondLargestNumber(arr));
	}

}

package qSpiders;
//Returns the count untill a number becomes Palindrome.
public class ConvertPalindrome {
	public static int countSteps(int num) {
		int count = 0;
		while(!isPalindrome(num)){
				num = num + reverse(num);
				count++;
		}
		return count;
	}
	
	public static int reverse(int num) {
		int rev = 0;
		while(num != 0) {
			int dig = num % 10;
			rev = rev * 10 + dig;
			num /= 10;
		}
		return rev;
	}
	
	public static boolean isPalindrome(int num) {
		return num == reverse(num);
	}
	
	public static void main(String[] args) {
		System.out.println(countSteps(87));
	}

}

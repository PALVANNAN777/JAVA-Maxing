package qSpiders;

public class Armstrong {
	public static boolean isArmstrong(int num) {
		int org = num;
		int sum = 0; 
		while(num != 0) {
			int dig = num % 10;
			int cube = dig * dig * dig;
			sum += cube;
			num /= 10;
		}
		return sum == org;
	}
	
	public static void main(String[] args) {
		System.out.println(isArmstrong(371));
	}
}

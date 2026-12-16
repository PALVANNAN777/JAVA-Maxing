package qSpiders;

public class SmithNumber {
	
	public static void isSmith(int num) {
		int sum = sumOfDigits(num);
		int sumPrime = 0;
		int i = 2;
		while(num > 1) {
			while(num % i == 0) {
				sumPrime += sumOfDigits(i);
				num /= i;
			}
			i++;
		}
		if(sum == sumPrime) System.out.println("It is Smith Number");
		else System.out.println("Not a Smith Number");
		
	}
	
	public static int sumOfDigits(int num) {
		int sum = 0;
		while(num !=0 ) {
			sum += num%10;
			num /= 10;
		}
		return sum;
	}
	
	
	public static void main(String[] args) {
		isSmith(999);
	}

}

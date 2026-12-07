package qSpiders;
//Circular Prime Program - Test case: I/P(197) - O/P(true)
public class CircularPrime {
	public static boolean circularPrime(int num) {
		int count = countDigit(num);
		int k = count;
		while(k > 0) {
			System.out.println(num);
			if(isPrime(num)) {
				k--;
				int id = num % 10;
				num /= 10;
				num = (int)Math.pow(10 , count-1 ) * id + num;
			}
			else return false;
			
		}
		return true;
	}
	
	public static int countDigit(int n) {
		int c = 0;
		while(n != 0) {
			c++;
			n /= 10;
		}
		return c;
	}
	
	public static boolean isPrime(int num) {
		if(num <= 1) return false;
		for(int i = 2 ; i <= Math.sqrt(num); i++) {
			if(num % i == 0)return false;
		}
		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(circularPrime(197));
	}
	
}

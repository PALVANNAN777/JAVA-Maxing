package qSpiders;
//Finding Nth Prime Number
public class NthPrime {
	public static int Prime(int num) {
		int count = 0;
		int start = 2;
		while(true) { //While with true condition so, no return is required
			if(isPrime(start)) count++;
			if(count == num) return start;
			start++;
		}
	}
	
	public static boolean isPrime(int num) {
		if(num<=1) return false;
		for(int i=2;i<=Math.sqrt(num);i++) {
			if(num%i==0) return false;
		}
		return true;
	}
	
	public static void main(String[] args) {
		System.out.println(Prime(3));
	}

}

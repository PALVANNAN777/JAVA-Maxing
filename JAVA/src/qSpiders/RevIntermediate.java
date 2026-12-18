package qSpiders;
// Reversing 1234 into 2143
public class RevIntermediate {
	
	public static int Swap(int num) {
	int rev =  Reverse(num);
	int n = 0;
	int count = Count(num);
	for(int i = 0;i < count/2 ; i++) {
		int dig = rev % 100;
		n = n * 100 + dig;
		rev /= 100;
	}
	return n;
	}
	
	public static int Count(int num){
		int i = 0;
		while(num != 0){
			i++;
			num /= 10;
		}
	return i;
	}
	
	public static int Reverse(int num) {
		int rev = 0;
		while(num != 0) {
			int dig = num % 10;
			rev = rev * 10 + dig;
			num/=10;
		}
		return rev;
	}
	
	public static void main(String args[]){
		int n = 123456;
		System.out.println(Swap(n));
		
	}

}

package qSpiders;
/*Disarium Num is a number where the sum of its digit , each 
raised to the power of its position equals the number itself.*/
public class Disarium {
	
	public static boolean isDisarium(int num) {
		int temp = num;
		int sum = 0;
		int position = Digit(temp);
		while(num != 0) {
			int digit = num % 10;
			int pow = power(digit , position--);
			//int pow = (int) Math.pow(digit , position--);  #pow returns in double , So we are type casting it to int.
			sum += pow;
			num /= 10;
		}
		return sum==temp;
	}
	
	
	public static int power(int digit, int pos) {
		int mul = 1;
		for(int i=0;i<pos;i++) {
			mul *= digit; 
		}
		return mul;
	}
	
	public static int Digit(int num) {
		int i = 0;
		while(num!=0) {
			num/=10;
			i++;
		}
		return i;
	}
	
	
	public static void main(String[] args) {
		System.out.println(isDisarium(89));
	}
	


}

package qSpiders;

public class Xylem {
	public static boolean isXylem(int num) {
		int edgeSum = num%10;
		num /= 10;
		int midSum = 0;
		while(num > 9) {
			midSum += (num%10);
			num /= 10;
		}
		edgeSum += num;
		
		return edgeSum == midSum;
	}
	
	public static void main(String[] args) {
		System.out.println(isXylem(31356));
	}
	
}

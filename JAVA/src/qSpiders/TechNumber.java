package qSpiders;

public class TechNumber {
	public static boolean techNumber(int num) {
		int org = num;
		
		int count = CountDig(num);
		if(count % 2 != 0) return false;
		
		int h = count / 2;
		long div = 1;
		while(h != 0) {
			div *= 10;
			h--;
		}
		
		long f = num / div;
		long s = num % div;
		
		int res = (int) (f+s);
		
		int resSq = res * res;
		return resSq == org;
	}
	
	public static int CountDig(int n) {
		int dig = 0;
		while(n != 0) {
			dig++;
			n/=10;
		}
		return dig;
	}
	
	public static void main(String[] args) {
		System.out.println(techNumber(2025));
	}

}

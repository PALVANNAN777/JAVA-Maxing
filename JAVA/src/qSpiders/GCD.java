package qSpiders;

//GCD(HCF)
public class GCD {
	public static int HighestFactor(int n1 , int n2) {
		int greatest = 0;
		for(int i = 1; i <= n1 ; i++) {
			if(n1 % i == 0 && n2 % i == 0) {
				if(i > greatest) greatest = i;
			}
		}
		return greatest;
	}
	
	public static void main(String[] args) {
		int a = 9 , b = 12;
		System.out.println(HighestFactor(a,b));
	}

}

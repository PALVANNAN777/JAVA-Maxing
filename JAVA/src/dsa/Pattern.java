package dsa;


public class Pattern {
	//Pyramid Pattern
	public static void pyramid(int n) {
		for(int i = 1; i <= n ; i++) {
			for(int j = 1; j <= n - i ; j++) {
				System.out.print(" ");
			}
			
			for(int j = 1; j <= 2*i - 1; j++) {
				System.out.print("*");
			}
			
			for(int j = 1; j <= n - i; j++) {
				System.out.print(" ");
			}
			System.out.println();
		
		}
	}
	//Reversed Pyramid
	public static void revPyramid(int n) {
		for(int i = 1; i <= n ; i++) {
			for(int j = 1; j <= i - 1 ; j++) {
				System.out.print(" ");
			}
			
			for(int j = 1; j <= 2*n - (2*i - 1); j++) {
				System.out.print("*");
			}
			
			for(int j = 1; j <= i - 1; j++) {
				System.out.print(" ");
			}
			System.out.println();
		
		}
	}
	
	public static void main(String[] args) {
		revPyramid(4);
	}

}

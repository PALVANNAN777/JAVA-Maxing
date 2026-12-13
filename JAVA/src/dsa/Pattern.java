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
	//Void Triangle
    public static void voidRevTriangle(int n){
        //int space = 2*n - 1;
        for(int i = 1; i <= n ; i++){
            for(int j = 1 ; j <= i; j++){
                System.out.print(j);
            }
            for(int j = 1 ; j <= 2*(n -i)  ; j++){
            System.out.print(" ");
            }
            for(int j = i ; j >= 1; j--){
                System.out.print(j);
            }
            System.out.println();
        }  
    }
	
	public static void main(String[] args) {
		//pyramid(4);
		//revPyramid(4);
		voidRevTriangle(4);
	}

}

package qSpiders;

public class StrCapitalise {
	public static String swapFirstChar(String str) {
		String[] arr = str.split(" ");
		for(int i = 0; i < arr.length ; i++) {
			String word = arr[i];
			char ch = word.charAt(0);
			if(ch>=97 && ch <= 122) {
				ch -= 32;
			}
			String res = ch + word.substring(1);
			arr[i] = res;  
		}
		String ans = String.join(" ", arr); 
		return ans;
	}
	
	public static void main(String[] args) {
		 String str = "hello This is titan";
		 System.out.println(swapFirstChar(str));
		
	}

}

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
			String res = ch + str.substring(1);
			arr[i] = word;  //Error
		}
		String and = String.join(" ", arr); //Error
		return and;
	}
	
	public static void main(String[] args) {
		 String str = "hello This is class";
		 System.out.println(swapFirstChar(str));
		
	}

}

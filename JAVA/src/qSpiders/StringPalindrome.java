package qSpiders;

public class StringPalindrome {
	//You can use two pointer approch for this question
/*	public static boolean stringIsPalindrome(String str) {
		int i = 0;
		int j = str.length() - 1;
		while( i < j) {
			char ch1 = str.charAt(i);
			char ch2 = str.charAt(j);
			if(ch1 != ch2) return false;
			i++;
			j--;
		}
		return true;
		
	}  */
	
	public static int stringIsPalindrome(String str) {
		int max = 0;
		for(int i = 0; i < str.length() ; i++) {
			String sub = "";
			for(int j = i ; j < str.length() ; j++) {
				char ch2 = str.charAt(j);
				sub += ch2;
				if(sub.length() > 1 && isPalindrome(sub)) {
					System.out.println(sub);
					int len = sub.length();
					if (len > max) max = len;
				}
			}
		}
		return max;
	}
	
	public static boolean isPalindrome(String str) {
		int i = 0;
		int j = str.length() - 1;
		
		while( i < j) {
			char ch1  = str.charAt(i);
			char ch2  = str.charAt(j);
			if(ch1 != ch2) return false;
			i++;
			j--;
		}
		return true;
	}
	
	public static void main(String[] args) {
		String str = "abcbefdfefg";
		System.out.println(stringIsPalindrome(str));
	}

}

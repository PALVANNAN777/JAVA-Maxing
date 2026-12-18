package qSpiders;
//Checking Palindrome for Strings

public class Palindrome {
	public static void isPalindrome(String str) {
		StringBuffer sb = new StringBuffer(str);
		
		String str1 = sb.reverse().toString();
		if(str.compareTo(str1)==0) // or use str.equals(str2) 
		{
			System.out.println(str);
			System.out.println("palindrome");
		}
		else {
			System.out.println(str);
			System.out.println("Not a Palindrome");
		
		}
	}
	
	public static void main(String[] args) {
		String str = "madam";
		isPalindrome(str);
		String str1 = "maDM";
		isPalindrome(str1);
	}

}

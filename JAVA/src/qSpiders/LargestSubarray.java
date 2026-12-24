package qSpiders;
//Largest SubString
public class LargestSubarray {
	public static void largestSubarray(String str) {
		int max = 0;
		for(int i = 0; i < str.length() ; i++) {
			String sub = ""+ str.charAt(i);
		for(int j = i+1 ; j < str.length() ; j++) {
		if(sub.indexOf(str.charAt(j)) == -1) {
			sub = sub + str.charAt(j);
		}
		else break;
		}
		if(sub.length() > max) {
			max = sub.length();
		}
	}
	System.out.println("The maximum subarray length is "+ max);
	}
	public static void main(String[] args) {
		//String str = "abcbdc";
		String str = "abcbefdfefg";
		largestSubarray(str);
	}
}

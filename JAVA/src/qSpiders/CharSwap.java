package qSpiders;
import java.util.*;


public class CharSwap {
	// USING STRING BUILDER Method
	public static String characterSwap(String str) {
		StringBuilder sb = new StringBuilder();
		for(int i = 0 ; i < str.length(); i++ ) {
			char ch = str.charAt(i);
			if(ch >= 65 && ch <= 90) {
				ch+=32;
				sb.append(ch);
			}
			else if(ch >= 97 && ch <= 122) {
				ch-=32;
				sb.append(ch);
			}
			else {
				sb.append(ch);
			}
		}
		return sb.toString();	
	}
	
	public static void main(String[] args) {
		String str = "hElLo WorlD";
		//String str = "ap(p)le";
		System.out.println(characterSwap(str));
	}
	
}

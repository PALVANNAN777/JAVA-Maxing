package dsa;
//Basic Hashing
import java.util.*;
public class Hash {
	public static void main(String[] args) {
		String str = "aabcdddffg";
		int[] arr = new int[26];
		for(int i = 0; i < str.length() ; i++) {
			arr[str.charAt(i) - 'a']++;
		}
		for(int i = 0; i < 26 ; i++) {
			char ch = (char) ('a' + i); 
			if(arr[i] > 0) System.out.println(ch +" "+arr[i]);
		}
		
	}

}
